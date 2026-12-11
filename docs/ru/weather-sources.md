**Language / Язык:** [English](../en/weather-sources.md) | [Русский](weather-sources.md)

---

# Источники погоды и поиска городов

Приложение запрашивает погоду по координатам выбранного города. При поиске введённое название отправляется в API геокодирования Open-Meteo. Приложение округляет температуру, при необходимости переводит её в °F и преобразует коды погоды в локализованные описания. MIT распространяется на собственный код irbit.

- **Open-Meteo** — [погодные данные](https://open-meteo.com/) по [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Доступ к бесплатному размещённому API предназначен для некоммерческого использования. Для коммерческого доступа действуют [отдельные условия](https://open-meteo.com/en/terms).
- **MET Norway (Norwegian Meteorological Institute)** — [Locationforecast](https://api.met.no/weatherapi/locationforecast/2.0/documentation) по [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Действуют [условия API](https://api.met.no/doc/TermsOfService), включая идентификацию клиента и разумную частоту запросов.
- **GeoNames** — [данные о городах](https://www.geonames.org/) по [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), предоставляемые через [геокодирование Open-Meteo](https://open-meteo.com/en/docs/geocoding-api).

## wttr.in

Публичный [интерфейс wttr.in](https://wttr.in/:help) документирует [ответы JSON](https://github.com/chubin/wttr.in#json-output). [Apache 2.0 в репозитории](https://github.com/chubin/wttr.in/blob/master/LICENSE) относится к серверному коду. В опубликованной документации не удалось подтвердить отдельную открытую лицензию на ответы размещённого сервиса, разрешение на коммерческое использование или гарантированную квоту. У публичного сервиса бывают [ограничения ёмкости](https://github.com/chubin/wttr.in/issues/522). Перед коммерческим использованием или повторным распространением ответов условия нужно уточнить у оператора сервиса. В приложении wttr.in остаётся выбираемым источником с указанием сервиса.
