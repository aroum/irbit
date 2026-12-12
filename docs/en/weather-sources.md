**Language / Язык:** [English](weather-sources.md) | [Русский](../ru/weather-sources.md)

---

# Weather and city data

irbit requests weather using coordinates from a selected city or a manually entered point. City search sends the supplied name to Open-Meteo's geocoding API. Display rounds temperatures, optionally converts them to °F, and turns condition codes into localized descriptions.

- [Open-Meteo](https://open-meteo.com/) data is under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). The free hosted endpoint is for non-commercial use. Commercial access has [separate terms](https://open-meteo.com/en/terms).
- [MET Norway Locationforecast](https://api.met.no/weatherapi/locationforecast/2.0/documentation) is provided by the Norwegian Meteorological Institute under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Its [API terms](https://api.met.no/doc/TermsOfService) include client identification and reasonable request frequency.
- [GeoNames](https://www.geonames.org/) supplies city data under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) through [Open-Meteo geocoding](https://open-meteo.com/en/docs/geocoding-api).

## wttr.in

[wttr.in documents JSON output](https://github.com/chubin/wttr.in#json-output). Its [Apache 2.0 license](https://github.com/chubin/wttr.in/blob/master/LICENSE) covers the server code. The published documentation did not establish a separate open license for hosted responses, commercial use permission or a guaranteed quota. The service can reach [capacity limits](https://github.com/chubin/wttr.in/issues/522). Confirm terms with the service operator before commercial use or redistribution of responses.

## Nerd Font weather icons

This summary shows the icons irbit selects after normalizing provider codes. The full code reference follows below.

| Condition | Icon | Nerd Fonts glyph | Weather code |
| --- | --- | --- | --- |
| Clear | <img src="../assets/weather/day-sunny.png" width="28" height="28" alt=""> | `nf-weather-day_sunny` · `U+E30D` | 0, 1 |
| Partly cloudy | <img src="../assets/weather/day-cloudy.png" width="28" height="28" alt=""> | `nf-weather-day_cloudy` · `U+E302` | 2 |
| Cloudy | <img src="../assets/weather/cloudy.png" width="28" height="28" alt=""> | `nf-weather-cloudy` · `U+E312` | 3 |
| Fog | <img src="../assets/weather/fog.png" width="28" height="28" alt=""> | `nf-weather-fog` · `U+E313` | 45, 48 |
| Drizzle | <img src="../assets/weather/sprinkle.png" width="28" height="28" alt=""> | `nf-weather-sprinkle` · `U+E31B` | 51, 53, 55 |
| Freezing drizzle | <img src="../assets/weather/rain-mix.png" width="28" height="28" alt=""> | `nf-weather-rain_mix` · `U+E316` | 56, 57 |
| Rain | <img src="../assets/weather/rain.png" width="28" height="28" alt=""> | `nf-weather-rain` · `U+E318` | 61, 63, 65 |
| Freezing rain | <img src="../assets/weather/rain-mix.png" width="28" height="28" alt=""> | `nf-weather-rain_mix` · `U+E316` | 66, 67 |
| Snow | <img src="../assets/weather/snow.png" width="28" height="28" alt=""> | `nf-weather-snow` · `U+E31A` | 71, 73, 75, 77, 85, 86 |
| Rain showers | <img src="../assets/weather/showers.png" width="28" height="28" alt=""> | `nf-weather-showers` · `U+E319` | 80, 81, 82 |
| Thunderstorms | <img src="../assets/weather/thunderstorm.png" width="28" height="28" alt=""> | `nf-weather-thunderstorm` · `U+E31D` | 95, 97 |
| Thunderstorms with hail | <img src="../assets/weather/storm-showers.png" width="28" height="28" alt=""> | `nf-weather-storm_showers` · `U+E31C` | 96, 99 |
| Sleet | <img src="../assets/weather/sleet.png" width="28" height="28" alt=""> | `nf-weather-sleet` · `U+E3AD` | 100 |
| Sleet with thunder | <img src="../assets/weather/thunderstorm.png" width="28" height="28" alt=""> | `nf-weather-thunderstorm` · `U+E31D` | 101 |
| Snow with thunder | <img src="../assets/weather/thunderstorm.png" width="28" height="28" alt=""> | `nf-weather-thunderstorm` · `U+E31D` | 109 |
| Ice pellets | <img src="../assets/weather/hail.png" width="28" height="28" alt=""> | `nf-weather-hail` · `U+E314` | 102 |
| Haze | <img src="../assets/weather/day-haze.png" width="28" height="28" alt=""> | `nf-weather-day_haze` · `U+E3AE` | 103 |
| Dust | <img src="../assets/weather/dust.png" width="28" height="28" alt=""> | `nf-weather-dust` · `U+E35D` | 104 |
| Sandstorm | <img src="../assets/weather/sandstorm.png" width="28" height="28" alt=""> | `nf-weather-sandstorm` · `U+E37A` | 105 |
| Smoke | <img src="../assets/weather/smoke.png" width="28" height="28" alt=""> | `nf-weather-smoke` · `U+E35C` | 106 |
| Smog | <img src="../assets/weather/smog.png" width="28" height="28" alt=""> | `nf-weather-smog` · `U+E36D` | 107 |
| Blowing snow | <img src="../assets/weather/snow-wind.png" width="28" height="28" alt=""> | `nf-weather-snow_wind` · `U+E35E` | 108 |
| Conditions unknown | — | — | Other codes |
| Weather data unavailable | — | — | No data |
| Cached | Condition icon | — | Previous condition |

Previews were rasterized from Weather Icons 2.0.12 (SIL OFL 1.1). [Weather Icons](https://github.com/erikflowers/weather-icons/tree/2.0.12) · [Nerd Fonts Cheat Sheet](https://www.nerdfonts.com/cheat-sheet)

## Day and night icons

irbit uses day and night variants when Open-Meteo or MET Norway indicates the phase. For wttr.in and unknown phases it uses the general icon. If a glyph is unavailable, irbit tries each variant in table order, then the general icon, then the condition text.

| Condition | Day | Night |
| --- | --- | --- |
| Clear | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> `nf-weather-day_sunny` · `U+E30D` | <img src="../assets/weather/night-clear.png" width="18" height="18" alt=""> `nf-weather-night_clear` · `U+E32B` |
| Partly cloudy | <img src="../assets/weather/day-cloudy.png" width="18" height="18" alt=""> `nf-weather-day_cloudy` · `U+E302` | <img src="../assets/weather/night-alt-partly-cloudy.png" width="18" height="18" alt=""> `nf-weather-night_alt_partly_cloudy` · `U+E379`<br><img src="../assets/weather/night-partly-cloudy.png" width="18" height="18" alt=""> `nf-weather-night_partly_cloudy` · `U+E37B` |
| Fog | <img src="../assets/weather/day-fog.png" width="18" height="18" alt=""> `nf-weather-day_fog` · `U+E303` | <img src="../assets/weather/night-fog.png" width="18" height="18" alt=""> `nf-weather-night_fog` · `U+E346` |
| Drizzle | <img src="../assets/weather/day-sprinkle.png" width="18" height="18" alt=""> `nf-weather-day_sprinkle` · `U+E30B` | <img src="../assets/weather/night-alt-sprinkle.png" width="18" height="18" alt=""> `nf-weather-night_alt_sprinkle` · `U+E328`<br><img src="../assets/weather/night-sprinkle.png" width="18" height="18" alt=""> `nf-weather-night_sprinkle` · `U+E336` |
| Freezing drizzle | <img src="../assets/weather/day-rain-mix.png" width="18" height="18" alt=""> `nf-weather-day_rain_mix` · `U+E306` | <img src="../assets/weather/night-alt-rain-mix.png" width="18" height="18" alt=""> `nf-weather-night_alt_rain_mix` · `U+E323`<br><img src="../assets/weather/night-rain-mix.png" width="18" height="18" alt=""> `nf-weather-night_rain_mix` · `U+E331` |
| Rain | <img src="../assets/weather/day-rain.png" width="18" height="18" alt=""> `nf-weather-day_rain` · `U+E308` | <img src="../assets/weather/night-alt-rain.png" width="18" height="18" alt=""> `nf-weather-night_alt_rain` · `U+E325`<br><img src="../assets/weather/night-rain.png" width="18" height="18" alt=""> `nf-weather-night_rain` · `U+E333` |
| Freezing rain | <img src="../assets/weather/day-rain-mix.png" width="18" height="18" alt=""> `nf-weather-day_rain_mix` · `U+E306` | <img src="../assets/weather/night-alt-rain-mix.png" width="18" height="18" alt=""> `nf-weather-night_alt_rain_mix` · `U+E323`<br><img src="../assets/weather/night-rain-mix.png" width="18" height="18" alt=""> `nf-weather-night_rain_mix` · `U+E331` |
| Snow | <img src="../assets/weather/day-snow.png" width="18" height="18" alt=""> `nf-weather-day_snow` · `U+E30A` | <img src="../assets/weather/night-alt-snow.png" width="18" height="18" alt=""> `nf-weather-night_alt_snow` · `U+E327`<br><img src="../assets/weather/night-snow.png" width="18" height="18" alt=""> `nf-weather-night_snow` · `U+E335` |
| Rain showers | <img src="../assets/weather/day-showers.png" width="18" height="18" alt=""> `nf-weather-day_showers` · `U+E309` | <img src="../assets/weather/night-alt-showers.png" width="18" height="18" alt=""> `nf-weather-night_alt_showers` · `U+E326`<br><img src="../assets/weather/night-showers.png" width="18" height="18" alt=""> `nf-weather-night_showers` · `U+E334` |
| Thunderstorms | <img src="../assets/weather/day-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-day_thunderstorm` · `U+E30F` | <img src="../assets/weather/night-alt-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-night_alt_thunderstorm` · `U+E32A`<br><img src="../assets/weather/night-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-night_thunderstorm` · `U+E338` |
| Thunderstorms with hail | <img src="../assets/weather/day-storm-showers.png" width="18" height="18" alt=""> `nf-weather-day_storm_showers` · `U+E30E` | <img src="../assets/weather/night-alt-storm-showers.png" width="18" height="18" alt=""> `nf-weather-night_alt_storm_showers` · `U+E329`<br><img src="../assets/weather/night-storm-showers.png" width="18" height="18" alt=""> `nf-weather-night_storm_showers` · `U+E337` |
| Sleet | <img src="../assets/weather/day-sleet.png" width="18" height="18" alt=""> `nf-weather-day_sleet` · `U+E3AA` | <img src="../assets/weather/night-alt-sleet.png" width="18" height="18" alt=""> `nf-weather-night_alt_sleet` · `U+E3AC`<br><img src="../assets/weather/night-sleet.png" width="18" height="18" alt=""> `nf-weather-night_sleet` · `U+E3AB` |
| Sleet with thunder | <img src="../assets/weather/day-sleet-storm.png" width="18" height="18" alt=""> `nf-weather-day_sleet_storm` · `U+E362` | <img src="../assets/weather/night-alt-sleet-storm.png" width="18" height="18" alt=""> `nf-weather-night_alt_sleet_storm` · `U+E364`<br><img src="../assets/weather/night-sleet-storm.png" width="18" height="18" alt=""> `nf-weather-night_sleet_storm` · `U+E363` |
| Snow with thunder | <img src="../assets/weather/day-snow-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-day_snow_thunderstorm` · `U+E365` | <img src="../assets/weather/night-alt-snow-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-night_alt_snow_thunderstorm` · `U+E367`<br><img src="../assets/weather/night-snow-thunderstorm.png" width="18" height="18" alt=""> `nf-weather-night_snow_thunderstorm` · `U+E366` |
| Ice pellets | <img src="../assets/weather/day-hail.png" width="18" height="18" alt=""> `nf-weather-day_hail` · `U+E304` | <img src="../assets/weather/night-alt-hail.png" width="18" height="18" alt=""> `nf-weather-night_alt_hail` · `U+E321`<br><img src="../assets/weather/night-hail.png" width="18" height="18" alt=""> `nf-weather-night_hail` · `U+E32F` |
| Blowing snow | <img src="../assets/weather/day-snow-wind.png" width="18" height="18" alt=""> `nf-weather-day_snow_wind` · `U+E35F` | <img src="../assets/weather/night-alt-snow-wind.png" width="18" height="18" alt=""> `nf-weather-night_alt_snow_wind` · `U+E361`<br><img src="../assets/weather/night-snow-wind.png" width="18" height="18" alt=""> `nf-weather-night_snow_wind` · `U+E360` |

## Full provider code reference

- **Open-Meteo**. 29 codes. [Open-Meteo](https://open-meteo.com/en/docs#weather_variable_documentation)
- **MET Norway**. 41 base conditions and 83 variants. The `_day`, `_night` and `_polartwilight` suffixes distinguish lighting variants. The phase can select a day or night icon. [MET Norway](https://github.com/metno/weathericons/tree/main/weather)
- **WorldWeatherOnline (wttr.in)**. 60 codes from the WorldWeatherOnline reference. The public wttr.in endpoint may return only a subset of this list. [WorldWeatherOnline](https://www.worldweatheronline.com/feed/wwoConditionCodes.txt) · [wttr.in](https://github.com/chubin/wttr.in/discussions/1126)

| In irbit | Open-Meteo | MET Norway | wttr.in / WorldWeatherOnline |
| --- | --- | --- | --- |
| <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Clear | `0` — Clear sky<br>`1` — Mostly clear | `clearsky_day`, `clearsky_night`, `clearsky_polartwilight` — Clear sky<br>`fair_day`, `fair_night`, `fair_polartwilight` — Fair | `113` — Clear/Sunny |
| <img src="../assets/weather/day-cloudy.png" width="18" height="18" alt=""> Partly cloudy | `2` — Partly cloudy | `partlycloudy_day`, `partlycloudy_night`, `partlycloudy_polartwilight` — Partly cloudy | `116` — Partly Cloudy |
| <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy | `3` — Overcast | `cloudy` — Cloudy | `119` — Cloudy<br>`122` — Overcast |
| <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog | `45` — Fog<br>`48` — Rime fog | `fog` — Fog | `143` — Mist<br>`248` — Fog<br>`260` — Freezing fog |
| <img src="../assets/weather/sprinkle.png" width="18" height="18" alt=""> Drizzle | `51` — Light drizzle<br>`53` — Moderate drizzle<br>`55` — Heavy drizzle | — | `263` — Patchy light drizzle<br>`266` — Light drizzle |
| <img src="../assets/weather/rain-mix.png" width="18" height="18" alt=""> Freezing drizzle | `56` — Light freezing drizzle<br>`57` — Heavy freezing drizzle | — | `185` — Patchy freezing drizzle nearby<br>`281` — Freezing drizzle<br>`284` — Heavy freezing drizzle |
| <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain | `61` — Light rain<br>`63` — Moderate rain<br>`65` — Heavy rain | `lightrain` — Light rain<br>`rain` — Rain<br>`heavyrain` — Heavy rain | `293` — Patchy light rain<br>`296` — Light rain<br>`299` — Moderate rain at times<br>`302` — Moderate rain<br>`305` — Heavy rain at times<br>`308` — Heavy rain |
| <img src="../assets/weather/rain-mix.png" width="18" height="18" alt=""> Freezing rain | `66` — Light freezing rain<br>`67` — Heavy freezing rain | — | `311` — Light freezing rain<br>`314` — Moderate or heavy freezing rain |
| <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow | `71` — Light snow<br>`73` — Moderate snow<br>`75` — Heavy snow<br>`77` — Snow grains<br>`85` — Light snow showers<br>`86` — Heavy snow showers | `lightsnowshowers_day`, `lightsnowshowers_night`, `lightsnowshowers_polartwilight` — Light snow showers<br>`snowshowers_day`, `snowshowers_night`, `snowshowers_polartwilight` — Snow showers<br>`heavysnowshowers_day`, `heavysnowshowers_night`, `heavysnowshowers_polartwilight` — Heavy snow showers<br>`lightsnow` — Light snow<br>`snow` — Snow<br>`heavysnow` — Heavy snow | `323` — Patchy light snow<br>`326` — Light snow<br>`329` — Patchy moderate snow<br>`332` — Moderate snow<br>`335` — Patchy heavy snow<br>`338` — Heavy snow<br>`368` — Light snow showers<br>`371` — Moderate or heavy snow showers<br>`179` — Patchy snow nearby |
| <img src="../assets/weather/showers.png" width="18" height="18" alt=""> Rain showers | `80` — Light rain showers<br>`81` — Moderate rain showers<br>`82` — Violent rain showers | `lightrainshowers_day`, `lightrainshowers_night`, `lightrainshowers_polartwilight` — Light rain showers<br>`rainshowers_day`, `rainshowers_night`, `rainshowers_polartwilight` — Rain showers<br>`heavyrainshowers_day`, `heavyrainshowers_night`, `heavyrainshowers_polartwilight` — Heavy rain showers | `176` — Patchy rain nearby<br>`353` — Light rain shower<br>`356` — Moderate or heavy rain shower<br>`359` — Torrential rain shower |
| <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms | `95` — Thunderstorm<br>`97` — Heavy thunderstorm | `lightrainshowersandthunder_day`, `lightrainshowersandthunder_night`, `lightrainshowersandthunder_polartwilight` — Light rain showers and thunder<br>`rainshowersandthunder_day`, `rainshowersandthunder_night`, `rainshowersandthunder_polartwilight` — Rain showers and thunder<br>`heavyrainshowersandthunder_day`, `heavyrainshowersandthunder_night`, `heavyrainshowersandthunder_polartwilight` — Heavy rain showers and thunder<br>`lightrainandthunder` — Light rain and thunder<br>`rainandthunder` — Rain and thunder<br>`heavyrainandthunder` — Heavy rain and thunder | `200` — Thundery outbreaks in nearby<br>`386` — Patchy light rain in area with thunder<br>`389` — Moderate or heavy rain in area with thunder |
| <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Snow with thunder | — | `lightssnowshowersandthunder_day`, `lightssnowshowersandthunder_night`, `lightssnowshowersandthunder_polartwilight` — Light snow showers and thunder<br>`snowshowersandthunder_day`, `snowshowersandthunder_night`, `snowshowersandthunder_polartwilight` — Snow showers and thunder<br>`heavysnowshowersandthunder_day`, `heavysnowshowersandthunder_night`, `heavysnowshowersandthunder_polartwilight` — Heavy snow showers and thunder<br>`lightsnowandthunder` — Light snow and thunder<br>`snowandthunder` — Snow and thunder<br>`heavysnowandthunder` — Heavy snow and thunder | `392` — Patchy light snow in area with thunder<br>`395` — Moderate or heavy snow in area with thunder |
| <img src="../assets/weather/storm-showers.png" width="18" height="18" alt=""> Thunderstorms with hail | `96` — Thunderstorm with light hail<br>`99` — Thunderstorm with heavy hail | — | — |
| <img src="../assets/weather/sleet.png" width="18" height="18" alt=""> Sleet | — | `lightsleetshowers_day`, `lightsleetshowers_night`, `lightsleetshowers_polartwilight` — Light sleet showers<br>`sleetshowers_day`, `sleetshowers_night`, `sleetshowers_polartwilight` — Sleet showers<br>`heavysleetshowers_day`, `heavysleetshowers_night`, `heavysleetshowers_polartwilight` — Heavy sleet showers<br>`lightsleet` — Light sleet<br>`sleet` — Sleet<br>`heavysleet` — Heavy sleet | `362` — Light sleet showers<br>`365` — Moderate or heavy sleet showers<br>`182` — Patchy sleet nearby<br>`317` — Light sleet<br>`320` — Moderate or heavy sleet |
| <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Sleet with thunder | — | `lightssleetshowersandthunder_day`, `lightssleetshowersandthunder_night`, `lightssleetshowersandthunder_polartwilight` — Light sleet showers and thunder<br>`sleetshowersandthunder_day`, `sleetshowersandthunder_night`, `sleetshowersandthunder_polartwilight` — Sleet showers and thunder<br>`heavysleetshowersandthunder_day`, `heavysleetshowersandthunder_night`, `heavysleetshowersandthunder_polartwilight` — Heavy sleet showers and thunder<br>`lightsleetandthunder` — Light sleet and thunder<br>`sleetandthunder` — Sleet and thunder<br>`heavysleetandthunder` — Heavy sleet and thunder | — |
| <img src="../assets/weather/hail.png" width="18" height="18" alt=""> Ice pellets | — | — | `350` — Ice pellets<br>`374` — Light showers of ice pellets<br>`377` — Moderate or heavy showers of ice pellets |
| <img src="../assets/weather/day-haze.png" width="18" height="18" alt=""> Haze | — | — | `125` — Haze |
| <img src="../assets/weather/dust.png" width="18" height="18" alt=""> Dust | — | — | `128` — Dust haze<br>`131` — Blowing dust<br>`134` — Dust storm<br>`158` — Saharan dust<br>`161` — Dust |
| <img src="../assets/weather/sandstorm.png" width="18" height="18" alt=""> Sandstorm | — | — | `137` — Sandstorm<br>`140` — Severe sandstorm |
| <img src="../assets/weather/smoke.png" width="18" height="18" alt=""> Smoke | — | — | `146` — Smoke<br>`149` — Smoky haze |
| <img src="../assets/weather/smog.png" width="18" height="18" alt=""> Smog | — | — | `152` — Smog<br>`155` — Severe smog |
| <img src="../assets/weather/snow-wind.png" width="18" height="18" alt=""> Blowing snow | — | — | `227` — Blowing snow<br>`230` — Blizzard |
