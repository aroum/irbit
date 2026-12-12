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

Codes are shown after irbit normalizes the provider response.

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
