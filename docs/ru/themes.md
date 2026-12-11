**Language / Язык:** [English](../en/themes.md) | [Русский](themes.md)

---

# Создание тем для irbit

Темы задаются в формате JSON. В одном файле можно описать либо **одну тему** (дневную или ночную), либо **пару тем (день + ночь) сразу**.

## Поля темы

- `schemaVersion`: всегда `1`
- `id`: строковый идентификатор в нижнем регистре (`^[a-z0-9][a-z0-9_-]{0,63}$`)
- `name`: отображаемое имя темы (от 1 до 80 символов)
- `variant`: `"light"` (день) или `"dark"` (ночь)
- `colors`: объект из 10 обязательных цветов в формате `#RRGGBB`:
  - `background` — основной фон экранов
  - `surface` — фон карточек, панелей и баров
  - `text` — основной цвет текста
  - `secondaryText` — второстепенный текст, подсказки и прошедшие события календаря
  - `accent` — акцентный цвет (иконки, переключатели, выделения)
  - `error` — цвет ошибок
  - `selection` — фон активного выбора (например, выбранной папки)
  - `divider` — цвет разделителей
  - `link` — цвет ссылок в заметках
  - `checkbox` — цвет чекбоксов в заметках

## Формат 1: одна тема

См. готовый пример [theme-example.json](../theme-example.json) (схема: [theme.schema.json](../theme.schema.json)).

```json
{
  "schemaVersion": 1,
  "id": "example-dark",
  "name": "Example Dark",
  "variant": "dark",
  "colors": {
    "background": "#282828",
    "surface": "#3c3836",
    "text": "#ebdbb2",
    "secondaryText": "#a89984",
    "accent": "#83a598",
    "error": "#fb4934",
    "selection": "#504945",
    "divider": "#504945",
    "link": "#83a598",
    "checkbox": "#b8bb26"
  }
}
```

## Формат 2: день и ночь в одном файле

При импорте такого файла обе темы добавляются в список, и автоматически назначаются в **Тема для дня** и **Тема для ночи** с режимом **Авто**. См. пример [theme-day-night-example.json](../theme-day-night-example.json).

```json
{
  "schemaVersion": 1,
  "id": "gruvbox-custom",
  "name": "My Gruvbox",
  "light": {
    "background": "#fbf1c7",
    "surface": "#ebdbb2",
    "text": "#3c3836",
    "secondaryText": "#7c6f64",
    "accent": "#076678",
    "error": "#9d0006",
    "selection": "#d5c4a1",
    "divider": "#d5c4a1",
    "link": "#076678",
    "checkbox": "#79740e"
  },
  "dark": {
    "background": "#282828",
    "surface": "#3c3836",
    "text": "#ebdbb2",
    "secondaryText": "#a89984",
    "accent": "#83a598",
    "error": "#fb4934",
    "selection": "#504945",
    "divider": "#504945",
    "link": "#83a598",
    "checkbox": "#b8bb26"
  }
}
```

Также поддерживается JSON-массив из нескольких тем `[{...}, {...}]`.

## Nerd Fonts

Импортируйте Nerd Font в формате TTF или OTF (до 6 МиБ на файл) в настройках оформления и выберите его. Скопируйте символ из таблицы шрифта в название приложения или в заметку, чтобы использовать его как текстовую иконку.
