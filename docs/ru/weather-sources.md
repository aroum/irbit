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

Краткая таблица показывает, какие иконки irbit использует после преобразования кодов провайдера. Ниже приведён полный справочник.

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

## Полный справочник кодов провайдеров

### Open-Meteo

29 кодов. Код 97 сейчас отображается как неизвестное состояние. [Open-Meteo](https://open-meteo.com/en/docs#weather_variable_documentation)

| Код | Состояние у провайдера | В irbit |
| --- | --- | --- |
| `0` | Ясно | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Ясно |
| `1` | Преимущественно ясно | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Ясно |
| `2` | Переменная облачность | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Облачно |
| `3` | Пасмурно | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Облачно |
| `45` | Туман | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Туман |
| `48` | Туман с изморозью | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Туман |
| `51` | Слабая морось | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `53` | Умеренная морось | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `55` | Сильная морось | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `56` | Слабая переохлаждённая морось | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `57` | Сильная переохлаждённая морось | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `61` | Слабый дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `63` | Умеренный дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `65` | Сильный дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `66` | Слабый ледяной дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `67` | Сильный ледяной дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `71` | Слабый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `73` | Умеренный снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `75` | Сильный снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `77` | Снежные зёрна | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `80` | Слабый ливневый дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `81` | Умеренный ливневый дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `82` | Очень сильный ливень | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `85` | Слабый ливневый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `86` | Сильный ливневый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `95` | Гроза | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `96` | Гроза со слабым градом | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `97` | Сильная гроза | Условия неизвестны |
| `99` | Гроза с сильным градом | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |

### MET Norway

41 базовое состояние и 83 варианта. Суффиксы `_day`, `_night` и `_polartwilight` обозначают варианты освещения. irbit пока использует одну иконку для всех вариантов состояния. [MET Norway](https://github.com/metno/weathericons/tree/main/weather)

| Код | Состояние у провайдера | В irbit |
| --- | --- | --- |
| `clearsky_day`, `clearsky_night`, `clearsky_polartwilight` | Ясно | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Ясно |
| `fair_day`, `fair_night`, `fair_polartwilight` | Преимущественно ясно | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Ясно |
| `partlycloudy_day`, `partlycloudy_night`, `partlycloudy_polartwilight` | Переменная облачность | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Облачно |
| `cloudy` | Облачно | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Облачно |
| `lightrainshowers_day`, `lightrainshowers_night`, `lightrainshowers_polartwilight` | Слабый ливневый дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `rainshowers_day`, `rainshowers_night`, `rainshowers_polartwilight` | Ливневый дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `heavyrainshowers_day`, `heavyrainshowers_night`, `heavyrainshowers_polartwilight` | Сильный ливневый дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `lightrainshowersandthunder_day`, `lightrainshowersandthunder_night`, `lightrainshowersandthunder_polartwilight` | Слабый ливневый дождь с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `rainshowersandthunder_day`, `rainshowersandthunder_night`, `rainshowersandthunder_polartwilight` | Ливневый дождь с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `heavyrainshowersandthunder_day`, `heavyrainshowersandthunder_night`, `heavyrainshowersandthunder_polartwilight` | Сильный ливневый дождь с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `lightsleetshowers_day`, `lightsleetshowers_night`, `lightsleetshowers_polartwilight` | Слабый ливневый мокрый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `sleetshowers_day`, `sleetshowers_night`, `sleetshowers_polartwilight` | Ливневый мокрый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `heavysleetshowers_day`, `heavysleetshowers_night`, `heavysleetshowers_polartwilight` | Сильный ливневый мокрый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `lightssleetshowersandthunder_day`, `lightssleetshowersandthunder_night`, `lightssleetshowersandthunder_polartwilight` | Слабый ливневый мокрый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `sleetshowersandthunder_day`, `sleetshowersandthunder_night`, `sleetshowersandthunder_polartwilight` | Ливневый мокрый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `heavysleetshowersandthunder_day`, `heavysleetshowersandthunder_night`, `heavysleetshowersandthunder_polartwilight` | Сильный ливневый мокрый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `lightsnowshowers_day`, `lightsnowshowers_night`, `lightsnowshowers_polartwilight` | Слабый ливневый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `snowshowers_day`, `snowshowers_night`, `snowshowers_polartwilight` | Ливневый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `heavysnowshowers_day`, `heavysnowshowers_night`, `heavysnowshowers_polartwilight` | Сильный ливневый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `lightssnowshowersandthunder_day`, `lightssnowshowersandthunder_night`, `lightssnowshowersandthunder_polartwilight` | Слабый ливневый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `snowshowersandthunder_day`, `snowshowersandthunder_night`, `snowshowersandthunder_polartwilight` | Ливневый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `heavysnowshowersandthunder_day`, `heavysnowshowersandthunder_night`, `heavysnowshowersandthunder_polartwilight` | Сильный ливневый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `lightrain` | Слабый дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `rain` | Дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `heavyrain` | Сильный дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `lightrainandthunder` | Слабый дождь с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `rainandthunder` | Дождь с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `heavyrainandthunder` | Сильный дождь с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `lightsleet` | Слабый мокрый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `sleet` | Мокрый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `heavysleet` | Сильный мокрый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `lightsleetandthunder` | Слабый мокрый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `sleetandthunder` | Мокрый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `heavysleetandthunder` | Сильный мокрый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `lightsnow` | Слабый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `snow` | Снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `heavysnow` | Сильный снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `lightsnowandthunder` | Слабый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `snowandthunder` | Снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `heavysnowandthunder` | Сильный снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `fog` | Туман | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Туман |

### wttr.in / WorldWeatherOnline

60 кодов из справочника WorldWeatherOnline. Публичный wttr.in может возвращать только часть этого списка. [WorldWeatherOnline](https://www.worldweatheronline.com/feed/wwoConditionCodes.txt) · [wttr.in](https://github.com/chubin/wttr.in/discussions/1126)

| Код | Состояние у провайдера | В irbit |
| --- | --- | --- |
| `113` | Ясно | <img src="../assets/weather/day-sunny.png" width="18" height="18" alt=""> Ясно |
| `116` | Переменная облачность | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Облачно |
| `119` | Облачно | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Облачно |
| `122` | Пасмурно | <img src="../assets/weather/cloudy.png" width="18" height="18" alt=""> Облачно |
| `125` | Дымка | Условия неизвестны |
| `128` | Пыльная дымка | Условия неизвестны |
| `131` | Позёмная пыль | Условия неизвестны |
| `134` | Пыльная буря | Условия неизвестны |
| `137` | Песчаная буря | Условия неизвестны |
| `140` | Сильная песчаная буря | Условия неизвестны |
| `143` | Мгла | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Туман |
| `146` | Дым | Условия неизвестны |
| `149` | Дымная мгла | Условия неизвестны |
| `152` | Смог | Условия неизвестны |
| `155` | Сильный смог | Условия неизвестны |
| `158` | Пыль из Сахары | Условия неизвестны |
| `161` | Пыль | Условия неизвестны |
| `176` | Местами дождь поблизости | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `179` | Местами снег поблизости | Условия неизвестны |
| `182` | Местами мокрый снег поблизости | Условия неизвестны |
| `185` | Местами ледяная морось поблизости | Условия неизвестны |
| `200` | Грозы поблизости | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `227` | Снежная позёмка | Условия неизвестны |
| `230` | Метель | Условия неизвестны |
| `248` | Туман | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Туман |
| `260` | Переохлаждённый туман | <img src="../assets/weather/fog.png" width="18" height="18" alt=""> Туман |
| `263` | Местами слабая морось | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `266` | Слабая морось | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `281` | Ледяная морось | Условия неизвестны |
| `284` | Сильная ледяная морось | Условия неизвестны |
| `293` | Местами слабый дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `296` | Слабый дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `299` | Временами умеренный дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `302` | Умеренный дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `305` | Временами сильный дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `308` | Сильный дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `311` | Слабый ледяной дождь | Условия неизвестны |
| `314` | Умеренный или сильный ледяной дождь | Условия неизвестны |
| `317` | Слабый мокрый снег | Условия неизвестны |
| `320` | Умеренный или сильный мокрый снег | Условия неизвестны |
| `323` | Местами слабый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `326` | Слабый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `329` | Местами умеренный снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `332` | Умеренный снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `335` | Местами сильный снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `338` | Сильный снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `350` | Ледяная крупа | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `353` | Слабый ливневый дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `356` | Умеренный или сильный ливневый дождь | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `359` | Очень сильный ливень | <img src="../assets/weather/rain.png" width="18" height="18" alt=""> Дождь |
| `362` | Слабый ливневый мокрый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `365` | Умеренный или сильный ливневый мокрый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `368` | Слабый ливневый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `371` | Умеренный или сильный ливневый снег | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `374` | Слабые заряды ледяной крупы | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `377` | Умеренные или сильные заряды ледяной крупы | <img src="../assets/weather/snow.png" width="18" height="18" alt=""> Снег |
| `386` | Местами слабый дождь с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `389` | Умеренный или сильный дождь с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `392` | Местами слабый снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
| `395` | Умеренный или сильный снег с грозой | <img src="../assets/weather/thunderstorm.png" width="18" height="18" alt=""> Гроза |
