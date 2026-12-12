**Language / Язык:** [English](../en/weather-sources.md) | [Русский](weather-sources.md)

---

# Источники погоды и поиска городов

Приложение запрашивает погоду по координатам выбранного города или введённой вручную точки. При поиске введённое название отправляется в API геокодирования Open-Meteo. Приложение округляет температуру, при необходимости переводит её в °F и преобразует коды погоды в локализованные описания. MIT распространяется на собственный код irbit.

- **Open-Meteo** — [погодные данные](https://open-meteo.com/) по [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Доступ к бесплатному размещённому API предназначен для некоммерческого использования. Для коммерческого доступа действуют [отдельные условия](https://open-meteo.com/en/terms).
- **MET Norway (Norwegian Meteorological Institute)** — [Locationforecast](https://api.met.no/weatherapi/locationforecast/2.0/documentation) по [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Действуют [условия API](https://api.met.no/doc/TermsOfService), включая идентификацию клиента и разумную частоту запросов.
- **GeoNames** — [данные о городах](https://www.geonames.org/) по [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), предоставляемые через [геокодирование Open-Meteo](https://open-meteo.com/en/docs/geocoding-api).

## wttr.in

Публичный [интерфейс wttr.in](https://wttr.in/:help) документирует [ответы JSON](https://github.com/chubin/wttr.in#json-output). [Apache 2.0 в репозитории](https://github.com/chubin/wttr.in/blob/master/LICENSE) относится к серверному коду. В опубликованной документации не удалось подтвердить отдельную открытую лицензию на ответы размещённого сервиса, разрешение на коммерческое использование или гарантированную квоту. У публичного сервиса бывают [ограничения ёмкости](https://github.com/chubin/wttr.in/issues/522). Перед коммерческим использованием или повторным распространением ответов условия нужно уточнить у оператора сервиса. В приложении wttr.in остаётся выбираемым источником с указанием сервиса.

## Иконки погоды Nerd Fonts

Краткая таблица показывает, какие иконки irbit использует после преобразования кодов провайдера. Ниже приведён полный справочник.

| Состояние | Иконка | Глиф Nerd Fonts | Код погоды |
| --- | --- | --- | --- |
| Ясно | <img src="../assets/weather/day-sunny.png" width="28" height="28" alt=""> | `nf-weather-day_sunny` · `U+E30D` | 0, 1 |
| Переменная облачность | <img src="../assets/weather/day-cloudy.png" width="28" height="28" alt=""> | `nf-weather-day_cloudy` · `U+E302` | 2 |
| Облачно | <img src="../assets/weather/cloudy.png" width="28" height="28" alt=""> | `nf-weather-cloudy` · `U+E312` | 3 |
| Туман | <img src="../assets/weather/fog.png" width="28" height="28" alt=""> | `nf-weather-fog` · `U+E313` | 45, 48 |
| Морось | <img src="../assets/weather/sprinkle.png" width="28" height="28" alt=""> | `nf-weather-sprinkle` · `U+E31B` | 51, 53, 55 |
| Ледяная морось | <img src="../assets/weather/rain-mix.png" width="28" height="28" alt=""> | `nf-weather-rain_mix` · `U+E316` | 56, 57 |
| Дождь | <img src="../assets/weather/rain.png" width="28" height="28" alt=""> | `nf-weather-rain` · `U+E318` | 61, 63, 65 |
| Ледяной дождь | <img src="../assets/weather/rain-mix.png" width="28" height="28" alt=""> | `nf-weather-rain_mix` · `U+E316` | 66, 67 |
| Снег | <img src="../assets/weather/snow.png" width="28" height="28" alt=""> | `nf-weather-snow` · `U+E31A` | 71, 73, 75, 77, 85, 86 |
| Ливень | <img src="../assets/weather/showers.png" width="28" height="28" alt=""> | `nf-weather-showers` · `U+E319` | 80, 81, 82 |
| Гроза | <img src="../assets/weather/thunderstorm.png" width="28" height="28" alt=""> | `nf-weather-thunderstorm` · `U+E31D` | 95, 97 |
| Гроза с градом | <img src="../assets/weather/storm-showers.png" width="28" height="28" alt=""> | `nf-weather-storm_showers` · `U+E31C` | 96, 99 |
| Мокрый снег | <img src="../assets/weather/sleet.png" width="28" height="28" alt=""> | `nf-weather-sleet` · `U+E3AD` | 100 |
| Мокрый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="28" height="28" alt=""> | `nf-weather-thunderstorm` · `U+E31D` | 101 |
| Гроза со снегом | <img src="../assets/weather/thunderstorm.png" width="28" height="28" alt=""> | `nf-weather-thunderstorm` · `U+E31D` | 109 |
| Ледяная крупа | <img src="../assets/weather/hail.png" width="28" height="28" alt=""> | `nf-weather-hail` · `U+E314` | 102 |
| Дымка | <img src="../assets/weather/day-haze.png" width="28" height="28" alt=""> | `nf-weather-day_haze` · `U+E3AE` | 103 |
| Пыль | <img src="../assets/weather/dust.png" width="28" height="28" alt=""> | `nf-weather-dust` · `U+E35D` | 104 |
| Песчаная буря | <img src="../assets/weather/sandstorm.png" width="28" height="28" alt=""> | `nf-weather-sandstorm` · `U+E37A` | 105 |
| Дым | <img src="../assets/weather/smoke.png" width="28" height="28" alt=""> | `nf-weather-smoke` · `U+E35C` | 106 |
| Смог | <img src="../assets/weather/smog.png" width="28" height="28" alt=""> | `nf-weather-smog` · `U+E36D` | 107 |
| Снежная позёмка | <img src="../assets/weather/snow-wind.png" width="28" height="28" alt=""> | `nf-weather-snow_wind` · `U+E35E` | 108 |
| Условия неизвестны | — | — | Остальные коды |
| Данные о погоде недоступны | — | — | Нет данных |
| Из кэша | Иконка состояния | — | Прежнее состояние |

Предпросмотры растеризованы из Weather Icons 2.0.12 (SIL OFL 1.1). [Weather Icons](https://github.com/erikflowers/weather-icons/tree/2.0.12) · [Nerd Fonts Cheat Sheet](https://www.nerdfonts.com/cheat-sheet)

## Дневные и ночные иконки

irbit выбирает дневные и ночные варианты, когда Open-Meteo или MET Norway сообщает фазу суток. Для wttr.in и неизвестной фазы используется общая иконка. Если глифа нет в шрифте, irbit пробует варианты в порядке таблицы, затем общую иконку, затем показывает текст.

| Состояние | День | Ночь |
| --- | --- | --- |
| Ясно | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> `nf-weather-day_sunny` · `U+E30D` | <img src="../assets/weather/night-clear.png" width="18" height="18" alt=""> `nf-weather-night_clear` · `U+E32B` |
| Переменная облачность | <img src="../assets/weather/day-cloudy.png" width="18" height="18" alt=""> `nf-weather-day_cloudy` · `U+E302` | <img src="../assets/weather/night-alt-partly-cloudy.png" width="18" height="18" alt=""> `nf-weather-night_alt_partly_cloudy` · `U+E379`<br><img src="../assets/weather/night-partly-cloudy.png" width="18" height="18" alt=""> `nf-weather-night_partly_cloudy` · `U+E37B` |
| Туман | <img src="../assets/weather/day-fog.png" width="18" height="18" alt=""> `nf-weather-day_fog` · `U+E303` | <img src="../assets/weather/night-fog.png" width="18" height="18" alt=""> `nf-weather-night_fog` · `U+E346` |
| Морось | <img src="../assets/weather/day-sprinkle.png" width="18" height="18" alt=""> `nf-weather-day_sprinkle` · `U+E30B` | <img src="../assets/weather/night-alt-sprinkle.png" width="18" height="18" alt=""> `nf-weather-night_alt_sprinkle` · `U+E328`<br><img src="../assets/weather/night-sprinkle.png" width="18" height="18" alt=""> `nf-weather-night_sprinkle` · `U+E336` |
| Ледяная морось | <img src="../assets/weather/day-rain-mix.png" width="18" height="18" alt=""> `nf-weather-day_rain_mix` · `U+E306` | <img src="../assets/weather/night-alt-rain-mix.png" width="18" height="18" alt=""> `nf-weather-night_alt_rain_mix` · `U+E323`<br><img src="../assets/weather/night-rain-mix.png" width="18" height="18" alt=""> `nf-weather-night_rain_mix` · `U+E331` |
| Дождь | <img src="../assets/weather/day-rain.png" width="18" height="18" alt=""> `nf-weather-day_rain` · `U+E308` | <img src="../assets/weather/night-alt-rain.png" width="18" height="18" alt=""> `nf-weather-night_alt_rain` · `U+E325`<br><img src="../assets/weather/night-rain.png" width="18" height="18" alt=""> `nf-weather-night_rain` · `U+E333` |
| Ледяной дождь | <img src="../assets/weather/day-rain-mix.png" width="18" height="18" alt=""> `nf-weather-day_rain_mix` · `U+E306` | <img src="../assets/weather/night-alt-rain-mix.png" width="18" height="18" alt=""> `nf-weather-night_alt_rain_mix` · `U+E323`<br><img src="../assets/weather/night-rain-mix.png" width="18" height="18" alt=""> `nf-weather-night_rain_mix` · `U+E331` |
| Снег | <img src="../assets/weather/day-snow.png" width="18" height="18" alt=""> `nf-weather-day_snow` · `U+E30A` | <img src="../assets/weather/night-alt-snow.png" width="18" height="18" alt=""> `nf-weather-night_alt_snow` · `U+E327`<br><img src="../assets/weather/night-snow.png" width="18" height="18" alt=""> `nf-weather-night_snow` · `U+E335` |
| Ливень | <img src="../assets/weather/day-showers.png" width="18" height="18" alt=""> `nf-weather-day_showers` · `U+E309` | <img src="../assets/weather/night-alt-showers.png" width="18" height="18" alt=""> `nf-weather-night_alt_showers` · `U+E326`<br><img src="../assets/weather/night-showers.png" width="18" height="18" alt=""> `nf-weather-night_showers` · `U+E334` |
| Гроза | <img src="../assets/weather/day-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-day_thunderstorm` · `U+E30F` | <img src="../assets/weather/night-alt-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-night_alt_thunderstorm` · `U+E32A`<br><img src="../assets/weather/night-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-night_thunderstorm` · `U+E338` |
| Гроза с градом | <img src="../assets/weather/day-storm-showers.png" width="18" height="18" alt=""> `nf-weather-day_storm_showers` · `U+E30E` | <img src="../assets/weather/night-alt-storm-showers.png" width="18" height="18" alt=""> `nf-weather-night_alt_storm_showers` · `U+E329`<br><img src="../assets/weather/night-storm-showers.png" width="18" height="18" alt=""> `nf-weather-night_storm_showers` · `U+E337` |
| Мокрый снег | <img src="../assets/weather/day-sleet.png" width="18" height="18" alt=""> `nf-weather-day_sleet` · `U+E3AA` | <img src="../assets/weather/night-alt-sleet.png" width="18" height="18" alt=""> `nf-weather-night_alt_sleet` · `U+E3AC`<br><img src="../assets/weather/night-sleet.png" width="18" height="18" alt=""> `nf-weather-night_sleet` · `U+E3AB` |
| Мокрый снег с грозой | <img src="../assets/weather/day-sleet-storm.png" width="18" height="18" alt=""> `nf-weather-day_sleet_storm` · `U+E362` | <img src="../assets/weather/night-alt-sleet-storm.png" width="18" height="18" alt=""> `nf-weather-night_alt_sleet_storm` · `U+E364`<br><img src="../assets/weather/night-sleet-storm.png" width="18" height="18" alt=""> `nf-weather-night_sleet_storm` · `U+E363` |
| Гроза со снегом | <img src="../assets/weather/day-snow-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-day_snow_thunderstorm` · `U+E365` | <img src="../assets/weather/night-alt-snow-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-night_alt_snow_thunderstorm` · `U+E367`<br><img src="../assets/weather/night-snow-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-night_snow_thunderstorm` · `U+E366` |
| Ледяная крупа | <img src="../assets/weather/day-hail.png" width="18" height="18" alt=""> `nf-weather-day_hail` · `U+E304` | <img src="../assets/weather/night-alt-hail.png" width="18" height="18" alt=""> `nf-weather-night_alt_hail` · `U+E321`<br><img src="../assets/weather/night-hail.png" width="18" height="18" alt=""> `nf-weather-night_hail` · `U+E32F` |
| Снежная позёмка | <img src="../assets/weather/day-snow-wind.png" width="18" height="18" alt=""> `nf-weather-day_snow_wind` · `U+E35F` | <img src="../assets/weather/night-alt-snow-wind.png" width="18" height="18" alt=""> `nf-weather-night_alt_snow_wind` · `U+E361`<br><img src="../assets/weather/night-snow-wind.png" width="18" height="18" alt=""> `nf-weather-night_snow_wind` · `U+E360` |

## Полный справочник кодов провайдеров

- **Open-Meteo**. 29 кодов. [Open-Meteo](https://open-meteo.com/en/docs#weather_variable_documentation)
- **MET Norway**. 41 базовое состояние и 83 варианта. Суффиксы `_day`, `_night` и `_polartwilight` обозначают варианты освещения. По фазе суток irbit может выбрать дневную или ночную иконку. [MET Norway](https://github.com/metno/weathericons/tree/main/weather)
- **WorldWeatherOnline (wttr.in)**. 60 кодов из справочника WorldWeatherOnline. Публичный wttr.in может возвращать только часть этого списка. [WorldWeatherOnline](https://www.worldweatheronline.com/feed/wwoConditionCodes.txt) · [wttr.in](https://github.com/chubin/wttr.in/discussions/1126)

| В irbit | Open-Meteo | MET Norway | wttr.in / WorldWeatherOnline |
| --- | --- | --- | --- |
| <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Ясно | `0` — Ясно<br>`1` — Преимущественно ясно | `clearsky_day`, `clearsky_night`, `clearsky_polartwilight` — Ясно<br>`fair_day`, `fair_night`, `fair_polartwilight` — Преимущественно ясно | `113` — Ясно |
| <img src="../assets/weather/day-cloudy.png" width="18" height="18" alt=""> Переменная облачность | `2` — Переменная облачность | `partlycloudy_day`, `partlycloudy_night`, `partlycloudy_polartwilight` — Переменная облачность | `116` — Переменная облачность |
| <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Облачно | `3` — Пасмурно | `cloudy` — Облачно | `119` — Облачно<br>`122` — Пасмурно |
| <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Туман | `45` — Туман<br>`48` — Туман с изморозью | `fog` — Туман | `143` — Мгла<br>`248` — Туман<br>`260` — Переохлаждённый туман |
| <img src="../assets/weather/sprinkle.png" width="18" height="18" alt=""> Морось | `51` — Слабая морось<br>`53` — Умеренная морось<br>`55` — Сильная морось | — | `263` — Местами слабая морось<br>`266` — Слабая морось |
| <img src="../assets/weather/rain-mix.png" width="18" height="18" alt=""> Ледяная морось | `56` — Слабая переохлаждённая морось<br>`57` — Сильная переохлаждённая морось | — | `185` — Местами ледяная морось поблизости<br>`281` — Ледяная морось<br>`284` — Сильная ледяная морось |
| <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь | `61` — Слабый дождь<br>`63` — Умеренный дождь<br>`65` — Сильный дождь | `lightrain` — Слабый дождь<br>`rain` — Дождь<br>`heavyrain` — Сильный дождь | `293` — Местами слабый дождь<br>`296` — Слабый дождь<br>`299` — Временами умеренный дождь<br>`302` — Умеренный дождь<br>`305` — Временами сильный дождь<br>`308` — Сильный дождь |
| <img src="../assets/weather/rain-mix.png" width="18" height="18" alt=""> Ледяной дождь | `66` — Слабый ледяной дождь<br>`67` — Сильный ледяной дождь | — | `311` — Слабый ледяной дождь<br>`314` — Умеренный или сильный ледяной дождь |
| <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег | `71` — Слабый снег<br>`73` — Умеренный снег<br>`75` — Сильный снег<br>`77` — Снежные зёрна<br>`85` — Слабый ливневый снег<br>`86` — Сильный ливневый снег | `lightsnowshowers_day`, `lightsnowshowers_night`, `lightsnowshowers_polartwilight` — Слабый ливневый снег<br>`snowshowers_day`, `snowshowers_night`, `snowshowers_polartwilight` — Ливневый снег<br>`heavysnowshowers_day`, `heavysnowshowers_night`, `heavysnowshowers_polartwilight` — Сильный ливневый снег<br>`lightsnow` — Слабый снег<br>`snow` — Снег<br>`heavysnow` — Сильный снег | `323` — Местами слабый снег<br>`326` — Слабый снег<br>`329` — Местами умеренный снег<br>`332` — Умеренный снег<br>`335` — Местами сильный снег<br>`338` — Сильный снег<br>`368` — Слабый ливневый снег<br>`371` — Умеренный или сильный ливневый снег<br>`179` — Местами снег поблизости |
| <img src="../assets/weather/showers.png" width="18" height="18" alt=""> Ливень | `80` — Слабый ливневый дождь<br>`81` — Умеренный ливневый дождь<br>`82` — Очень сильный ливень | `lightrainshowers_day`, `lightrainshowers_night`, `lightrainshowers_polartwilight` — Слабый ливневый дождь<br>`rainshowers_day`, `rainshowers_night`, `rainshowers_polartwilight` — Ливневый дождь<br>`heavyrainshowers_day`, `heavyrainshowers_night`, `heavyrainshowers_polartwilight` — Сильный ливневый дождь | `176` — Местами дождь поблизости<br>`353` — Слабый ливневый дождь<br>`356` — Умеренный или сильный ливневый дождь<br>`359` — Очень сильный ливень |
| <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза | `95` — Гроза<br>`97` — Сильная гроза | `lightrainshowersandthunder_day`, `lightrainshowersandthunder_night`, `lightrainshowersandthunder_polartwilight` — Слабый ливневый дождь с грозой<br>`rainshowersandthunder_day`, `rainshowersandthunder_night`, `rainshowersandthunder_polartwilight` — Ливневый дождь с грозой<br>`heavyrainshowersandthunder_day`, `heavyrainshowersandthunder_night`, `heavyrainshowersandthunder_polartwilight` — Сильный ливневый дождь с грозой<br>`lightrainandthunder` — Слабый дождь с грозой<br>`rainandthunder` — Дождь с грозой<br>`heavyrainandthunder` — Сильный дождь с грозой | `200` — Грозы поблизости<br>`386` — Местами слабый дождь с грозой<br>`389` — Умеренный или сильный дождь с грозой |
| <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза со снегом | — | `lightssnowshowersandthunder_day`, `lightssnowshowersandthunder_night`, `lightssnowshowersandthunder_polartwilight` — Слабый ливневый снег с грозой<br>`snowshowersandthunder_day`, `snowshowersandthunder_night`, `snowshowersandthunder_polartwilight` — Ливневый снег с грозой<br>`heavysnowshowersandthunder_day`, `heavysnowshowersandthunder_night`, `heavysnowshowersandthunder_polartwilight` — Сильный ливневый снег с грозой<br>`lightsnowandthunder` — Слабый снег с грозой<br>`snowandthunder` — Снег с грозой<br>`heavysnowandthunder` — Сильный снег с грозой | `392` — Местами слабый снег с грозой<br>`395` — Умеренный или сильный снег с грозой |
| <img src="../assets/weather/storm-showers.png" width="18" height="18" alt=""> Гроза с градом | `96` — Гроза со слабым градом<br>`99` — Гроза с сильным градом | — | — |
| <img src="../assets/weather/sleet.png" width="18" height="18" alt=""> Мокрый снег | — | `lightsleetshowers_day`, `lightsleetshowers_night`, `lightsleetshowers_polartwilight` — Слабый ливневый мокрый снег<br>`sleetshowers_day`, `sleetshowers_night`, `sleetshowers_polartwilight` — Ливневый мокрый снег<br>`heavysleetshowers_day`, `heavysleetshowers_night`, `heavysleetshowers_polartwilight` — Сильный ливневый мокрый снег<br>`lightsleet` — Слабый мокрый снег<br>`sleet` — Мокрый снег<br>`heavysleet` — Сильный мокрый снег | `362` — Слабый ливневый мокрый снег<br>`365` — Умеренный или сильный ливневый мокрый снег<br>`182` — Местами мокрый снег поблизости<br>`317` — Слабый мокрый снег<br>`320` — Умеренный или сильный мокрый снег |
| <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Мокрый снег с грозой | — | `lightssleetshowersandthunder_day`, `lightssleetshowersandthunder_night`, `lightssleetshowersandthunder_polartwilight` — Слабый ливневый мокрый снег с грозой<br>`sleetshowersandthunder_day`, `sleetshowersandthunder_night`, `sleetshowersandthunder_polartwilight` — Ливневый мокрый снег с грозой<br>`heavysleetshowersandthunder_day`, `heavysleetshowersandthunder_night`, `heavysleetshowersandthunder_polartwilight` — Сильный ливневый мокрый снег с грозой<br>`lightsleetandthunder` — Слабый мокрый снег с грозой<br>`sleetandthunder` — Мокрый снег с грозой<br>`heavysleetandthunder` — Сильный мокрый снег с грозой | — |
| <img src="../assets/weather/hail.png" width="18" height="18" alt=""> Ледяная крупа | — | — | `350` — Ледяная крупа<br>`374` — Слабые заряды ледяной крупы<br>`377` — Умеренные или сильные заряды ледяной крупы |
| <img src="../assets/weather/day-haze.png" width="18" height="18" alt=""> Дымка | — | — | `125` — Дымка |
| <img src="../assets/weather/dust.png" width="18" height="18" alt=""> Пыль | — | — | `128` — Пыльная дымка<br>`131` — Позёмная пыль<br>`134` — Пыльная буря<br>`158` — Пыль из Сахары<br>`161` — Пыль |
| <img src="../assets/weather/sandstorm.png" width="18" height="18" alt=""> Песчаная буря | — | — | `137` — Песчаная буря<br>`140` — Сильная песчаная буря |
| <img src="../assets/weather/smoke.png" width="18" height="18" alt=""> Дым | — | — | `146` — Дым<br>`149` — Дымная мгла |
| <img src="../assets/weather/smog.png" width="18" height="18" alt=""> Смог | — | — | `152` — Смог<br>`155` — Сильный смог |
| <img src="../assets/weather/snow-wind.png" width="18" height="18" alt=""> Снежная позёмка | — | — | `227` — Снежная позёмка<br>`230` — Метель |
