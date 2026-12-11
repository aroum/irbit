"""Build a generated fixture and measure the same UI paths in both releases."""

import argparse
import math
import re
import statistics
import subprocess
from pathlib import Path

SCRIPT_DIR = Path(__file__).resolve().parent
PACKAGE = "io.github.aroum.launcher"
FIXTURE = f"{PACKAGE}.benchmarkfixture"
SAMPLES = 30


def make_manifest(path: Path) -> None:
    aliases = [
        f'''        <activity-alias android:name=".Component{index:03}"
            android:targetActivity="android.app.Activity" android:exported="true"
            android:label="Benchmark component {index:03}">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity-alias>'''
        for index in range(500)
    ]
    path.write_text(
        '<manifest xmlns:android="http://schemas.android.com/apk/res/android" '
        f'package="{FIXTURE}">\n'
        '    <application android:hasCode="false" android:label="Launcher benchmark fixture">\n'
        '        <activity android:name="android.app.Activity" android:exported="false" />\n'
        + "\n".join(aliases)
        + "\n    </application>\n</manifest>\n",
        encoding="utf-8",
    )


def replace_once(source: str, old: str, new: str) -> str:
    if source.count(old) != 1:
        raise ValueError(f"Expected one benchmark insertion point: {old}")
    return source.replace(old, new, 1)


def instrument(checkout: Path) -> None:
    path = checkout / "app/src/main/java/io/github/aroum/launcher/MainActivity.kt"
    source = path.read_text(encoding="utf-8")
    source = replace_once(
        source,
        "        super.onNewIntent(intent)\n",
        """        super.onNewIntent(intent)
        if (intent.getBooleanExtra("measureLauncherUi", false)) {
            measureLauncherUi()
            return
        }
""",
    )
    start = source.index("    private fun drawer() {")
    end = source.index("    private enum class Section", start)
    drawer = source[start:end]
    drawer = replace_once(
        drawer, "        list.adapter = adapter",
        '        list.tag = "benchmark-list"\n        search.tag = "benchmark-search"\n        list.adapter = adapter',
    )
    drawer = replace_once(
        drawer,
        "            if (page == Page.APPS && search.isAttachedToWindow) {",
        '            if (search.tag != "benchmark-search" && page == Page.APPS && search.isAttachedToWindow) {',
    )
    # The two revisions use different entry points for the same search operation.
    callback = re.compile(
        r"(            override fun onTextChanged\([^\n]+\) \{\n)"
        r"                (refreshResults\?\.invoke\(\)|filterResults\(\))\n"
    )
    drawer, count = callback.subn(
        r"\g<1>                val startNs = android.os.SystemClock.elapsedRealtimeNanos()\n"
        r"                \g<2>\n"
        r"                benchmarkSearchNs = android.os.SystemClock.elapsedRealtimeNanos() - startNs\n",
        drawer,
    )
    if count != 1:
        raise ValueError("Expected one drawer search callback")
    template = (SCRIPT_DIR / "launcher-benchmark.kt").read_text(encoding="utf-8")
    path.write_text(source[:start] + template + "\n" + drawer + source[end:], encoding="utf-8")


def measure(output: Path) -> None:
    def adb(*args: str) -> str:
        return subprocess.check_output(["adb", *args], text=True, timeout=30)

    adb("logcat", "-c")
    adb("shell", "am", "start", "-W", "-n", f"{PACKAGE}/.MainActivity")
    adb("shell", "am", "start", "-W", "-n", f"{PACKAGE}/.MainActivity",
        "--ez", "measureLauncherUi", "true")
    command = ["adb", "logcat", "-v", "brief", "-s", "LauncherBenchmark:I", "*:S"]
    # One stream for the run, closed as soon as the device emits its terminal record.
    with subprocess.Popen(["timeout", "120", *command], stdout=subprocess.PIPE, text=True) as log:
        with output.open("w", encoding="utf-8") as file:
            for line in log.stdout:
                file.write(line)
                file.flush()
                if ": DONE" in line or ": ERROR " in line:
                    break
        if log.poll() is None:
            log.terminate()
    parse_samples(output)


def parse_samples(log: Path) -> list[tuple[int, int]]:
    text = log.read_text(encoding="utf-8")
    if ": ERROR " in text or text.count(": INDEX 500\n") != 1 or text.count(": DONE\n") != 1:
        raise ValueError(f"Incomplete benchmark: {log}")
    rows = re.findall(r": SAMPLE (\d+) (\d+) (\d+)$", text, re.MULTILINE)
    if [int(index) for index, _, _ in rows] != list(range(1, SAMPLES + 1)):
        raise ValueError(f"Expected {SAMPLES} sequential samples in {log}")
    return [(int(drawer), int(search)) for _, drawer, search in rows]


def summarize(directory: Path) -> None:
    print("### Drawer and search, 500 launcher components")
    print()
    print("30 measured iterations per APK after 5 warmups. Nearest-rank p95.")
    print()
    print("| Release | Drawer median | Drawer p95 | Search median | Search p95 |")
    print("| --- | ---: | ---: | ---: | ---: |")
    for variant in ("before", "after"):
        pairs = parse_samples(directory / f"{variant}.ui.txt")
        results = []
        for samples in zip(*pairs):
            ordered = sorted(samples)
            results.extend((statistics.median(ordered), ordered[math.ceil(0.95 * len(ordered)) - 1]))
        print(f"| {variant} | " + " | ".join(f"{ns / 1_000_000:.2f} ms" for ns in results) + " |")


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("action", choices=("fixture", "instrument", "measure", "summarize"))
    parser.add_argument("path", type=Path)
    args = parser.parse_args()
    {"fixture": make_manifest, "instrument": instrument,
     "measure": measure, "summarize": summarize}[args.action](args.path)
