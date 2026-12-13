**Language / Язык:** [English](verification.md) | [Русский](../ru/verification.md)

---

# Verification and releases

Build Release creates a release-signed `irbit.apk` on branch pushes and manual runs. Build Debug is manual and produces `irbit-debug.apk`. Both use the artifact name `irbit`. Tests runs JVM tests, lint, and the Android compatibility job. That job checks the Home role, calendar events, font restore, and icon queue recovery on Android 12 and 16. Check gestures, IME, TalkBack, and real-app scenarios on a physical device.

Release runs Tests on version tags matching `v*` or `YY.MM.DD`, then publishes a signed APK and generated notes. It matches the APK signing certificate against the configured key and attaches the APK, SHA-256 checksum, MIT license, NOTICE and third-party license archive. The archive lists the artifacts in `releaseRuntimeClasspath` and preserves notices found in their AAR and JAR files. R8 may remove individual classes after dependency resolution.

Configure `RELEASE_KEYSTORE_BASE64`, `RELEASE_STORE_PASSWORD`, `RELEASE_KEY_ALIAS` and `RELEASE_KEY_PASSWORD` in GitHub Actions. Keep the key outside the repository and use the same key for updates.

## Performance

Record the device, Android and APK versions, compilation mode, app count and signed APK size. The Profile workflow compares two builds on the same emulator using 500 launchable components. It reports the median and p95 across 30 measured runs after five warmups. Use a physical device for performance measurements representative of daily use. Check cold start, time to Home and keyboard display, memory, and dropped frames with and without network constraints.

## Local debugging

Enable **Settings → About → Debugging**. Reproduce single-result auto-launch and return to Home. Then use **Export performance report** to save a TXT file. The latest 100 timings are kept in memory until the process exits. The report measures the search-to-launch delay, the Android launch call, handoff, Home view creation, and Home frame submission. It contains no search terms or app names and does not measure drawing in the launched app.
