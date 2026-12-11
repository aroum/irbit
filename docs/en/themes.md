**Language / Язык:** [English](themes.md) | [Русский](../ru/themes.md)

---

# Themes

Import a single light or dark theme, a day/night pair, or a JSON array of themes. Importing a pair adds both variants, assigns them as the day and night themes and selects automatic mode.

A single theme requires `schemaVersion: 1`, a lowercase `id` matching `^[a-z0-9][a-z0-9_-]{0,63}$`, a display `name` of 1–80 characters, and a `variant` of `light` or `dark`. A day/night pair uses `light` and `dark` objects in place of the single variant. See the [schema](../theme.schema.json), [single-theme example](../theme-example.json), and [day/night example](../theme-day-night-example.json).

Each palette requires these `#RRGGBB` colors:

- `background` for screen backgrounds
- `surface` for cards, panels and bars
- `text` for primary text
- `secondaryText` for secondary text, hints and past calendar events
- `accent` for icons, switches and emphasis
- `error` for errors
- `selection` for selected items
- `divider` for separators
- `link` for links in notes
- `checkbox` for note checkboxes

## Nerd Fonts

Import a Nerd Font as TTF or OTF (up to 6 MiB per file) in Appearance and select it as the active typeface. Copy a character from the font's glyph table into an app alias or your note to use it as a text icon.
