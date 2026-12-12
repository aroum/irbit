**Language / Язык:** [English](backup.md) | [Русский](../ru/backup.md)

---

# Backups

Version 1 backups are ZIP archives containing `manifest.json` (`{"version":1}`), settings in `settings.json`, and app data in `apps.json`. Custom themes are stored at `themes/custom.json` and automatic themes at `themes/auto-light.json` and `themes/auto-dark.json`. Imported fonts live under `fonts/user/` with `fonts/manifest.json`. The importer also accepts the older `fonts/custom.ttf` and `fonts/custom.otf` paths. The note is stored in `note.md` (UTF-8, up to 128 KiB).

Archives capture group names and order, app aliases, and hidden and pinned apps. App records refer to launcher components. On another device, only available components from the primary profile appear. ZIP archives are unencrypted.

Restoring replaces local settings after validation and confirmation. Archives with unknown paths, duplicate entries, unsupported versions or exceeded size limits are rejected.

Weather settings include the selected city or manually entered coordinates, provider, display format and refresh interval. The weather cache is separate. Calendar selections are matched by calendar name, account type and account name. Calendar events, permissions and wallpaper are outside the archive.
