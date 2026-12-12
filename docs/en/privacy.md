**Language / Язык:** [English](privacy.md) | [Русский](../ru/privacy.md)

---

# Privacy

**irbit does not transmit usage statistics, analytics, telemetry, or crash reports.** The launcher requires no account.

## Internet access

irbit itself makes network requests only to fetch weather and search for a weather city. City search sends the text you entered and your language code to Open-Meteo. Forecast requests send the selected or entered coordinates to the weather provider. For cities, Open-Meteo also receives the city’s time zone. Manually entered coordinates skip city search. Providers can see the connection's IP address. irbit does not request device location permission. [Providers and terms](weather-sources.md)

The rest of the launcher works offline. When you tap an external link, Android opens it in the app you choose, such as a browser.

## Data on your device

- App launch counts are stored locally for sorting. You can reset them under **Settings → Apps**.
- Your note, settings, app aliases, groups, imported themes and fonts are stored on your device. irbit reads calendar data with your permission. Calendar events and the app list are never sent anywhere.
- The last crash report is stored locally. You can view or copy it manually under **Settings → About**.
- The optional accessibility service opens the notification shade or quick settings when you use the configured gesture. It does not read screen or notification contents.
- [Backups](backup.md) are exported on request to a destination you choose. The ZIP is unencrypted and can contain your note, settings and launch counts.
