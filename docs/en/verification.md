**Language / Язык:** [English](verification.md) | [Русский](../ru/verification.md)

---

# Verification and releases

The Android workflow runs JVM tests and Android Lint and builds unsigned release and debug APKs for pull requests and manual runs. The Release workflow runs its own checks once for pushes to `main` and release tags, then signs and publishes the APK. The manually triggered Android compatibility workflow checks the Home role, calendar events, font restore and icon queue recovery on Android 12 and 16. Check gestures, IME, TalkBack and scenarios with real apps on a physical device.

The Release workflow publishes a signed `nightly` prerelease after a push to `main` or a manual run from `main`. Tags matching `v*` or `YY.MM.DD` publish a stable release with generated notes. It matches the APK signing certificate against the configured key and attaches the APK, SHA-256 checksum, MIT license, NOTICE and third-party license archive. The archive lists the artifacts in `releaseRuntimeClasspath` and preserves notices found in their AAR and JAR files. R8 may remove individual classes after dependency resolution.

Configure `RELEASE_KEYSTORE_BASE64`, `RELEASE_STORE_PASSWORD`, `RELEASE_KEY_ALIAS` and `RELEASE_KEY_PASSWORD` in GitHub Actions. Keep the key outside the repository and use the same key for updates.

## Performance

Record the device, Android and APK versions, compilation mode, app count and signed APK size. The Measure launcher UI workflow compares two builds on the same emulator using 500 launchable components. It reports the median and p95 across 30 measured runs after five warmups. Use a physical device for performance measurements representative of daily use. Check cold start, time to Home and keyboard display, memory, and dropped frames with and without network constraints.

## Local debugging

Enable **Settings → About → Debugging**. Reproduce single-result auto-launch and return to Home. Then use **Export performance report** to save a TXT file. The latest 100 timings are kept in memory until the process exits. The report measures the search-to-launch delay, the Android launch call, handoff, Home view creation, and Home frame submission. It contains no search terms or app names and does not measure drawing in the launched app.
