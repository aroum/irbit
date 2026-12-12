**Language / Язык:** [English](guide.md) | [Русский](../ru/guide.md)

---

# User guide

irbit runs on Android 12 and later and follows Android's language setting. On first launch, it offers to become your default Home app. You can open that prompt again in **Settings → Home screen**.

## Home screen

You can hide the clock, date, weather, calendar, and note individually. Home screen settings control the time and date formats. Enable “Date and time in one cell” to put the date below the clock when both are visible. Tap the clock to open your clock app, or tap the date or a calendar entry to open the calendar. irbit reads the selected calendars with Android's permission and shows today's ongoing and upcoming events, with all-day events first.

Enter a city name or coordinates such as `55.7558, 37.6173` (latitude first). Separate the values with a comma, space, or semicolon. With decimal commas, use a semicolon, for example `55,7558; 37,6173`. A coordinate pair is saved directly. Pick °C or °F, decide whether to show the condition description, and set a refresh interval of 30–180 minutes. Older saved reports are marked as cached. Tap the weather to open the selected provider’s forecast for that city. [Weather sources and terms](weather-sources.md)

Choose **°C · Nerd Font icon** or **°F · Nerd Font icon** to replace the condition text with an icon. If the active font lacks that glyph, irbit shows the condition in words. [Icon table](weather-sources.md#nerd-font-weather-icons)

Pin up to 24 apps and arrange them in one to four columns. Long-press a pinned app to open its menu.

## Gestures and app drawer

By default, swipe up for the app drawer, swipe right for the note editor, and long-press an empty area for Settings. Swiping down opens the notification shade once you enable the accessibility service. You can reassign these gestures.

Under **Settings → Gestures → Swipe up** or **Swipe down**, choose **Notification panel** to open notifications on either side. Choose **Notifications / Quick Settings** to open notifications when you start on the left half of Home and quick settings when you start on the right. Both actions require irbit’s accessibility service. Start inside the Home screen so Android does not handle the swipe as a system gesture.

Search runs locally against original names and app aliases. Sort alphabetically or by launch frequency in irbit. Long-press an app to pin, rename, hide or group it, or open Android's uninstall prompt. Restore hidden apps from **Settings → Apps → Hidden apps**. The drawer shows apps from the primary profile.

## Markdown note

irbit keeps one local note and saves edits automatically. Switch between editing and preview to see headings, emphasis, lists, quotes, links and code. Tap a task checkbox on Home or in the preview to switch between `[ ]` and `[x]`.

## Data and permissions

App launch counts stay on your device. Internet access is used only for weather and city search. See [Privacy](privacy.md) for details on local data and permissions.
