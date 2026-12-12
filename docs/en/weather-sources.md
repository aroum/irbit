**Language / Язык:** [English](weather-sources.md) | [Русский](../ru/weather-sources.md)

---

# Weather and city data

irbit requests weather using the selected city's coordinates. City search sends the supplied name to Open-Meteo's geocoding API. Display rounds temperatures, optionally converts them to °F, and turns condition codes into localized descriptions.

- [Open-Meteo](https://open-meteo.com/) data is under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). The free hosted endpoint is for non-commercial use. Commercial access has [separate terms](https://open-meteo.com/en/terms).
- [MET Norway Locationforecast](https://api.met.no/weatherapi/locationforecast/2.0/documentation) is provided by the Norwegian Meteorological Institute under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Its [API terms](https://api.met.no/doc/TermsOfService) include client identification and reasonable request frequency.
- [GeoNames](https://www.geonames.org/) supplies city data under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) through [Open-Meteo geocoding](https://open-meteo.com/en/docs/geocoding-api).

## wttr.in

[wttr.in documents JSON output](https://github.com/chubin/wttr.in#json-output). Its [Apache 2.0 license](https://github.com/chubin/wttr.in/blob/master/LICENSE) covers the server code. The published documentation did not establish a separate open license for hosted responses, commercial use permission or a guaranteed quota. The service can reach [capacity limits](https://github.com/chubin/wttr.in/issues/522). Confirm terms with the service operator before commercial use or redistribution of responses.

## Nerd Font weather icons

This summary shows the icons irbit selects after normalizing provider codes. The full code reference follows below.

| Condition | Icon | Nerd Fonts glyph | Weather code |
| --- | --- | --- | --- |
| Clear | <img src="../assets/weather/day-sunny.png" width="28" height="28" alt="Clear"> | `nf-weather-day_sunny` · `U+E30D` | 0, 1 |
| Cloudy | <img src="../assets/weather/cloudy.png" width="28" height="28" alt="Cloudy"> | `nf-weather-cloudy` · `U+E312` | 2, 3 |
| Fog | <img src="../assets/weather/fog.png" width="28" height="28" alt="Fog"> | `nf-weather-fog` · `U+E313` | 45, 48 |
| Rain | <img src="../assets/weather/rain.png" width="28" height="28" alt="Rain"> | `nf-weather-rain` · `U+E318` | 51, 53, 55, 56, 57, 61, 63, 65, 66, 67, 80, 81, 82 |
| Snow | <img src="../assets/weather/snow.png" width="28" height="28" alt="Snow"> | `nf-weather-snow` · `U+E31A` | 71, 73, 75, 77, 85, 86 |
| Thunderstorms | <img src="../assets/weather/thunderstorm.png" width="28" height="28" alt="Thunderstorms"> | `nf-weather-thunderstorm` · `U+E31D` | 95, 96, 99 |
| Conditions unknown | — | — | Other codes |
| Weather data unavailable | — | — | No data |
| Cached | Condition icon | — | Previous condition |

Previews were rasterized from Weather Icons 2.0.12 (SIL OFL 1.1). [Weather Icons](https://github.com/erikflowers/weather-icons/tree/2.0.12) · [Nerd Fonts Cheat Sheet](https://www.nerdfonts.com/cheat-sheet)

## Full provider code reference

- **Open-Meteo**. 29 codes. Code 97 currently displays as unknown. [Open-Meteo](https://open-meteo.com/en/docs#weather_variable_documentation)
- **MET Norway**. 41 base conditions and 83 variants. The `_day`, `_night` and `_polartwilight` suffixes distinguish lighting variants. irbit currently uses the same icon for all variants of a condition. [MET Norway](https://github.com/metno/weathericons/tree/main/weather)
- **WorldWeatherOnline (wttr.in)**. 60 codes from the WorldWeatherOnline reference. The public wttr.in endpoint may return only a subset of this list. [WorldWeatherOnline](https://www.worldweatheronline.com/feed/wwoConditionCodes.txt) · [wttr.in](https://github.com/chubin/wttr.in/discussions/1126)

| Provider | Code | Provider condition | In irbit |
| --- | --- | --- | --- |
| Open-Meteo | `0` | Clear sky | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Clear |
| Open-Meteo | `1` | Mostly clear | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Clear |
| Open-Meteo | `2` | Partly cloudy | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| Open-Meteo | `3` | Overcast | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| Open-Meteo | `45` | Fog | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |
| Open-Meteo | `48` | Rime fog | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |
| Open-Meteo | `51` | Light drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `53` | Moderate drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `55` | Heavy drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `56` | Light freezing drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `57` | Heavy freezing drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `61` | Light rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `63` | Moderate rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `65` | Heavy rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `66` | Light freezing rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `67` | Heavy freezing rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `71` | Light snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| Open-Meteo | `73` | Moderate snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| Open-Meteo | `75` | Heavy snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| Open-Meteo | `77` | Snow grains | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| Open-Meteo | `80` | Light rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `81` | Moderate rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `82` | Violent rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| Open-Meteo | `85` | Light snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| Open-Meteo | `86` | Heavy snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| Open-Meteo | `95` | Thunderstorm | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| Open-Meteo | `96` | Thunderstorm with light hail | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| Open-Meteo | `97` | Heavy thunderstorm | Conditions unknown |
| Open-Meteo | `99` | Thunderstorm with heavy hail | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `clearsky_day`, `clearsky_night`, `clearsky_polartwilight` | Clear sky | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Clear |
| MET Norway | `fair_day`, `fair_night`, `fair_polartwilight` | Fair | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Clear |
| MET Norway | `partlycloudy_day`, `partlycloudy_night`, `partlycloudy_polartwilight` | Partly cloudy | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| MET Norway | `cloudy` | Cloudy | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| MET Norway | `lightrainshowers_day`, `lightrainshowers_night`, `lightrainshowers_polartwilight` | Light rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| MET Norway | `rainshowers_day`, `rainshowers_night`, `rainshowers_polartwilight` | Rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| MET Norway | `heavyrainshowers_day`, `heavyrainshowers_night`, `heavyrainshowers_polartwilight` | Heavy rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| MET Norway | `lightrainshowersandthunder_day`, `lightrainshowersandthunder_night`, `lightrainshowersandthunder_polartwilight` | Light rain showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `rainshowersandthunder_day`, `rainshowersandthunder_night`, `rainshowersandthunder_polartwilight` | Rain showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `heavyrainshowersandthunder_day`, `heavyrainshowersandthunder_night`, `heavyrainshowersandthunder_polartwilight` | Heavy rain showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `lightsleetshowers_day`, `lightsleetshowers_night`, `lightsleetshowers_polartwilight` | Light sleet showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `sleetshowers_day`, `sleetshowers_night`, `sleetshowers_polartwilight` | Sleet showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `heavysleetshowers_day`, `heavysleetshowers_night`, `heavysleetshowers_polartwilight` | Heavy sleet showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `lightssleetshowersandthunder_day`, `lightssleetshowersandthunder_night`, `lightssleetshowersandthunder_polartwilight` | Light sleet showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `sleetshowersandthunder_day`, `sleetshowersandthunder_night`, `sleetshowersandthunder_polartwilight` | Sleet showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `heavysleetshowersandthunder_day`, `heavysleetshowersandthunder_night`, `heavysleetshowersandthunder_polartwilight` | Heavy sleet showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `lightsnowshowers_day`, `lightsnowshowers_night`, `lightsnowshowers_polartwilight` | Light snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `snowshowers_day`, `snowshowers_night`, `snowshowers_polartwilight` | Snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `heavysnowshowers_day`, `heavysnowshowers_night`, `heavysnowshowers_polartwilight` | Heavy snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `lightssnowshowersandthunder_day`, `lightssnowshowersandthunder_night`, `lightssnowshowersandthunder_polartwilight` | Light snow showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `snowshowersandthunder_day`, `snowshowersandthunder_night`, `snowshowersandthunder_polartwilight` | Snow showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `heavysnowshowersandthunder_day`, `heavysnowshowersandthunder_night`, `heavysnowshowersandthunder_polartwilight` | Heavy snow showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `lightrain` | Light rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| MET Norway | `rain` | Rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| MET Norway | `heavyrain` | Heavy rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| MET Norway | `lightrainandthunder` | Light rain and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `rainandthunder` | Rain and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `heavyrainandthunder` | Heavy rain and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `lightsleet` | Light sleet | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `sleet` | Sleet | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `heavysleet` | Heavy sleet | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `lightsleetandthunder` | Light sleet and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `sleetandthunder` | Sleet and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `heavysleetandthunder` | Heavy sleet and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `lightsnow` | Light snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `snow` | Snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `heavysnow` | Heavy snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| MET Norway | `lightsnowandthunder` | Light snow and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `snowandthunder` | Snow and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `heavysnowandthunder` | Heavy snow and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| MET Norway | `fog` | Fog | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |
| WorldWeatherOnline (wttr.in) | `113` | Clear/Sunny | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Clear |
| WorldWeatherOnline (wttr.in) | `116` | Partly Cloudy | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| WorldWeatherOnline (wttr.in) | `119` | Cloudy | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| WorldWeatherOnline (wttr.in) | `122` | Overcast | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| WorldWeatherOnline (wttr.in) | `125` | Haze | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `128` | Dust haze | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `131` | Blowing dust | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `134` | Dust storm | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `137` | Sandstorm | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `140` | Severe sandstorm | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `143` | Mist | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |
| WorldWeatherOnline (wttr.in) | `146` | Smoke | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `149` | Smoky haze | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `152` | Smog | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `155` | Severe smog | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `158` | Saharan dust | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `161` | Dust | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `176` | Patchy rain nearby | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `179` | Patchy snow nearby | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `182` | Patchy sleet nearby | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `185` | Patchy freezing drizzle nearby | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `200` | Thundery outbreaks in nearby | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| WorldWeatherOnline (wttr.in) | `227` | Blowing snow | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `230` | Blizzard | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `248` | Fog | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |
| WorldWeatherOnline (wttr.in) | `260` | Freezing fog | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |
| WorldWeatherOnline (wttr.in) | `263` | Patchy light drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `266` | Light drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `281` | Freezing drizzle | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `284` | Heavy freezing drizzle | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `293` | Patchy light rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `296` | Light rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `299` | Moderate rain at times | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `302` | Moderate rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `305` | Heavy rain at times | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `308` | Heavy rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `311` | Light freezing rain | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `314` | Moderate or heavy freezing rain | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `317` | Light sleet | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `320` | Moderate or heavy sleet | Conditions unknown |
| WorldWeatherOnline (wttr.in) | `323` | Patchy light snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `326` | Light snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `329` | Patchy moderate snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `332` | Moderate snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `335` | Patchy heavy snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `338` | Heavy snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `350` | Ice pellets | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `353` | Light rain shower | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `356` | Moderate or heavy rain shower | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `359` | Torrential rain shower | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| WorldWeatherOnline (wttr.in) | `362` | Light sleet showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `365` | Moderate or heavy sleet showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `368` | Light snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `371` | Moderate or heavy snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `374` | Light showers of ice pellets | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `377` | Moderate or heavy showers of ice pellets | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| WorldWeatherOnline (wttr.in) | `386` | Patchy light rain in area with thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| WorldWeatherOnline (wttr.in) | `389` | Moderate or heavy rain in area with thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| WorldWeatherOnline (wttr.in) | `392` | Patchy light snow in area with thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| WorldWeatherOnline (wttr.in) | `395` | Moderate or heavy snow in area with thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
