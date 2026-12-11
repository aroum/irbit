**Language / Язык:** [English](weather-sources.md) | [Русский](../ru/weather-sources.md)

---

# Weather and city data

irbit requests weather using the selected city's coordinates. City search sends the supplied name to Open-Meteo's geocoding API. Display rounds temperatures, optionally converts them to °F, and turns condition codes into localized descriptions.

- [Open-Meteo](https://open-meteo.com/) data is under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). The free hosted endpoint is for non-commercial use. Commercial access has [separate terms](https://open-meteo.com/en/terms).
- [MET Norway Locationforecast](https://api.met.no/weatherapi/locationforecast/2.0/documentation) is provided by the Norwegian Meteorological Institute under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Its [API terms](https://api.met.no/doc/TermsOfService) include client identification and reasonable request frequency.
- [GeoNames](https://www.geonames.org/) supplies city data under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) through [Open-Meteo geocoding](https://open-meteo.com/en/docs/geocoding-api).

## wttr.in

[wttr.in documents JSON output](https://github.com/chubin/wttr.in#json-output). Its [Apache 2.0 license](https://github.com/chubin/wttr.in/blob/master/LICENSE) covers the server code. The published documentation did not establish a separate open license for hosted responses, commercial use permission or a guaranteed quota. The service can reach [capacity limits](https://github.com/chubin/wttr.in/issues/522). Confirm terms with the service operator before commercial use or redistribution of responses.
