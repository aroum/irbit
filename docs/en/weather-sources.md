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

### Open-Meteo

29 codes. Code 97 currently displays as unknown. [Open-Meteo](https://open-meteo.com/en/docs#weather_variable_documentation)

| Code | Provider condition | In irbit |
| --- | --- | --- |
| `0` | Clear sky | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Clear |
| `1` | Mostly clear | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Clear |
| `2` | Partly cloudy | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| `3` | Overcast | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| `45` | Fog | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |
| `48` | Rime fog | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |
| `51` | Light drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `53` | Moderate drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `55` | Heavy drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `56` | Light freezing drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `57` | Heavy freezing drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `61` | Light rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `63` | Moderate rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `65` | Heavy rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `66` | Light freezing rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `67` | Heavy freezing rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `71` | Light snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `73` | Moderate snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `75` | Heavy snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `77` | Snow grains | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `80` | Light rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `81` | Moderate rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `82` | Violent rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `85` | Light snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `86` | Heavy snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `95` | Thunderstorm | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `96` | Thunderstorm with light hail | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `97` | Heavy thunderstorm | Conditions unknown |
| `99` | Thunderstorm with heavy hail | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |

### MET Norway

41 base conditions and 83 variants. The `_day`, `_night` and `_polartwilight` suffixes distinguish lighting variants. irbit currently uses the same icon for all variants of a condition. [MET Norway](https://github.com/metno/weathericons/tree/main/weather)

| Code | Provider condition | In irbit |
| --- | --- | --- |
| `clearsky_day`, `clearsky_night`, `clearsky_polartwilight` | Clear sky | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Clear |
| `fair_day`, `fair_night`, `fair_polartwilight` | Fair | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Clear |
| `partlycloudy_day`, `partlycloudy_night`, `partlycloudy_polartwilight` | Partly cloudy | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| `cloudy` | Cloudy | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| `lightrainshowers_day`, `lightrainshowers_night`, `lightrainshowers_polartwilight` | Light rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `rainshowers_day`, `rainshowers_night`, `rainshowers_polartwilight` | Rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `heavyrainshowers_day`, `heavyrainshowers_night`, `heavyrainshowers_polartwilight` | Heavy rain showers | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `lightrainshowersandthunder_day`, `lightrainshowersandthunder_night`, `lightrainshowersandthunder_polartwilight` | Light rain showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `rainshowersandthunder_day`, `rainshowersandthunder_night`, `rainshowersandthunder_polartwilight` | Rain showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `heavyrainshowersandthunder_day`, `heavyrainshowersandthunder_night`, `heavyrainshowersandthunder_polartwilight` | Heavy rain showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `lightsleetshowers_day`, `lightsleetshowers_night`, `lightsleetshowers_polartwilight` | Light sleet showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `sleetshowers_day`, `sleetshowers_night`, `sleetshowers_polartwilight` | Sleet showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `heavysleetshowers_day`, `heavysleetshowers_night`, `heavysleetshowers_polartwilight` | Heavy sleet showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `lightssleetshowersandthunder_day`, `lightssleetshowersandthunder_night`, `lightssleetshowersandthunder_polartwilight` | Light sleet showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `sleetshowersandthunder_day`, `sleetshowersandthunder_night`, `sleetshowersandthunder_polartwilight` | Sleet showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `heavysleetshowersandthunder_day`, `heavysleetshowersandthunder_night`, `heavysleetshowersandthunder_polartwilight` | Heavy sleet showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `lightsnowshowers_day`, `lightsnowshowers_night`, `lightsnowshowers_polartwilight` | Light snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `snowshowers_day`, `snowshowers_night`, `snowshowers_polartwilight` | Snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `heavysnowshowers_day`, `heavysnowshowers_night`, `heavysnowshowers_polartwilight` | Heavy snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `lightssnowshowersandthunder_day`, `lightssnowshowersandthunder_night`, `lightssnowshowersandthunder_polartwilight` | Light snow showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `snowshowersandthunder_day`, `snowshowersandthunder_night`, `snowshowersandthunder_polartwilight` | Snow showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `heavysnowshowersandthunder_day`, `heavysnowshowersandthunder_night`, `heavysnowshowersandthunder_polartwilight` | Heavy snow showers and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `lightrain` | Light rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `rain` | Rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `heavyrain` | Heavy rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `lightrainandthunder` | Light rain and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `rainandthunder` | Rain and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `heavyrainandthunder` | Heavy rain and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `lightsleet` | Light sleet | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `sleet` | Sleet | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `heavysleet` | Heavy sleet | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `lightsleetandthunder` | Light sleet and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `sleetandthunder` | Sleet and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `heavysleetandthunder` | Heavy sleet and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `lightsnow` | Light snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `snow` | Snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `heavysnow` | Heavy snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `lightsnowandthunder` | Light snow and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `snowandthunder` | Snow and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `heavysnowandthunder` | Heavy snow and thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `fog` | Fog | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |

### wttr.in / WorldWeatherOnline

60 codes from the WorldWeatherOnline reference. The public wttr.in endpoint may return only a subset of this list. [WorldWeatherOnline](https://www.worldweatheronline.com/feed/wwoConditionCodes.txt) · [wttr.in](https://github.com/chubin/wttr.in/discussions/1126)

| Code | Provider condition | In irbit |
| --- | --- | --- |
| `113` | Clear/Sunny | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Clear |
| `116` | Partly Cloudy | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| `119` | Cloudy | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| `122` | Overcast | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Cloudy |
| `125` | Haze | Conditions unknown |
| `128` | Dust haze | Conditions unknown |
| `131` | Blowing dust | Conditions unknown |
| `134` | Dust storm | Conditions unknown |
| `137` | Sandstorm | Conditions unknown |
| `140` | Severe sandstorm | Conditions unknown |
| `143` | Mist | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |
| `146` | Smoke | Conditions unknown |
| `149` | Smoky haze | Conditions unknown |
| `152` | Smog | Conditions unknown |
| `155` | Severe smog | Conditions unknown |
| `158` | Saharan dust | Conditions unknown |
| `161` | Dust | Conditions unknown |
| `176` | Patchy rain nearby | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `179` | Patchy snow nearby | Conditions unknown |
| `182` | Patchy sleet nearby | Conditions unknown |
| `185` | Patchy freezing drizzle nearby | Conditions unknown |
| `200` | Thundery outbreaks in nearby | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `227` | Blowing snow | Conditions unknown |
| `230` | Blizzard | Conditions unknown |
| `248` | Fog | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |
| `260` | Freezing fog | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Fog |
| `263` | Patchy light drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `266` | Light drizzle | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `281` | Freezing drizzle | Conditions unknown |
| `284` | Heavy freezing drizzle | Conditions unknown |
| `293` | Patchy light rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `296` | Light rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `299` | Moderate rain at times | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `302` | Moderate rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `305` | Heavy rain at times | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `308` | Heavy rain | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `311` | Light freezing rain | Conditions unknown |
| `314` | Moderate or heavy freezing rain | Conditions unknown |
| `317` | Light sleet | Conditions unknown |
| `320` | Moderate or heavy sleet | Conditions unknown |
| `323` | Patchy light snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `326` | Light snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `329` | Patchy moderate snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `332` | Moderate snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `335` | Patchy heavy snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `338` | Heavy snow | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `350` | Ice pellets | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `353` | Light rain shower | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `356` | Moderate or heavy rain shower | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `359` | Torrential rain shower | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Rain |
| `362` | Light sleet showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `365` | Moderate or heavy sleet showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `368` | Light snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `371` | Moderate or heavy snow showers | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `374` | Light showers of ice pellets | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `377` | Moderate or heavy showers of ice pellets | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Snow |
| `386` | Patchy light rain in area with thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `389` | Moderate or heavy rain in area with thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `392` | Patchy light snow in area with thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
| `395` | Moderate or heavy snow in area with thunder | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Thunderstorms |
