**Language / Язык:** [English](../en/weather-sources.md) | [Русский](weather-sources.md)

---

# Источники погоды и поиска городов

Приложение запрашивает погоду по координатам выбранного города. При поиске введённое название отправляется в API геокодирования Open-Meteo. Приложение округляет температуру, при необходимости переводит её в °F и преобразует коды погоды в локализованные описания. MIT распространяется на собственный код irbit.

- **Open-Meteo** — [погодные данные](https://open-meteo.com/) по [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Доступ к бесплатному размещённому API предназначен для некоммерческого использования. Для коммерческого доступа действуют [отдельные условия](https://open-meteo.com/en/terms).
- **MET Norway (Norwegian Meteorological Institute)** — [Locationforecast](https://api.met.no/weatherapi/locationforecast/2.0/documentation) по [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Действуют [условия API](https://api.met.no/doc/TermsOfService), включая идентификацию клиента и разумную частоту запросов.
- **GeoNames** — [данные о городах](https://www.geonames.org/) по [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), предоставляемые через [геокодирование Open-Meteo](https://open-meteo.com/en/docs/geocoding-api).

## wttr.in

Публичный [интерфейс wttr.in](https://wttr.in/:help) документирует [ответы JSON](https://github.com/chubin/wttr.in#json-output). [Apache 2.0 в репозитории](https://github.com/chubin/wttr.in/blob/master/LICENSE) относится к серверному коду. В опубликованной документации не удалось подтвердить отдельную открытую лицензию на ответы размещённого сервиса, разрешение на коммерческое использование или гарантированную квоту. У публичного сервиса бывают [ограничения ёмкости](https://github.com/chubin/wttr.in/issues/522). Перед коммерческим использованием или повторным распространением ответов условия нужно уточнить у оператора сервиса. В приложении wttr.in остаётся выбираемым источником с указанием сервиса.

## Иконки погоды Nerd Fonts

Коды приведены после преобразования ответа провайдера в общий формат irbit.

| Состояние | Иконка | Глиф Nerd Fonts | Код погоды |
| --- | --- | --- | --- |
| Ясно | <img src="../assets/weather/day-sunny.png" width="28" height="28" alt="Ясно"> | `nf-weather-day_sunny` · `U+E30D` | 0, 1 |
| Облачно | <img src="../assets/weather/cloudy.png" width="28" height="28" alt="Облачно"> | `nf-weather-cloudy` · `U+E312` | 2, 3 |
| Туман | <img src="../assets/weather/fog.png" width="28" height="28" alt="Туман"> | `nf-weather-fog` · `U+E313` | 45, 48 |
| Дождь | <img src="../assets/weather/rain.png" width="28" height="28" alt="Дождь"> | `nf-weather-rain` · `U+E318` | 51, 53, 55, 56, 57, 61, 63, 65, 66, 67, 80, 81, 82 |
| Снег | <img src="../assets/weather/snow.png" width="28" height="28" alt="Снег"> | `nf-weather-snow` · `U+E31A` | 71, 73, 75, 77, 85, 86 |
| Гроза | <img src="../assets/weather/thunderstorm.png" width="28" height="28" alt="Гроза"> | `nf-weather-thunderstorm` · `U+E31D` | 95, 96, 99 |
| Условия неизвестны | — | — | Остальные коды |
| Данные о погоде недоступны | — | — | Нет данных |
| Из кэша | Иконка состояния | — | Прежнее состояние |

Предпросмотры растеризованы из Weather Icons 2.0.12 (SIL OFL 1.1). [Weather Icons](https://github.com/erikflowers/weather-icons/tree/2.0.12) · [Nerd Fonts Cheat Sheet](https://www.nerdfonts.com/cheat-sheet)
