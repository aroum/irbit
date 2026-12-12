package io.github.aroum.launcher

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Test
import java.time.DateTimeException

class WeatherTest {
    @Test fun rejectsInvalidCoordinatesAndTimezone() {
        assertThrows(IllegalArgumentException::class.java) {
            City(1, "City", 91.0, 0.0, "Europe/Moscow")
        }
        assertThrows(DateTimeException::class.java) {
            City(1, "City", 55.75, 37.62, "Invalid/Zone")
        }
    }

    @Test fun recognizesCoordinatePairsWithoutTreatingCityNamesAsCoordinates() {
        val location = City(0, "55.7558, -37.6173", 55.7558, -37.6173, "UTC")
        assertEquals(location, City.fromCoordinateQuery("55.7558, -37.6173"))
        assertEquals(location, City.fromCoordinateQuery("55,7558; −37,6173"))
        assertEquals(location, City.fromCoordinateQuery("55.7558 -37.6173"))
        assertEquals(location, City.read(location.json()))
        assertEquals("auto", location.forecastTimezone)
        assertEquals("https://wttr.in/55.7558,-37.6173", WeatherProvider.WTTR.forecastUrl(location))
        assertEquals("https://api.met.no/weatherapi/locationforecast/2.0/compact?lat=55.7558&lon=-37.6173",
            WeatherProvider.MET_NORWAY.forecastUrl(location))
        assertNull(City.fromCoordinateQuery("Paris, France"))
        assertNull(City.fromCoordinateQuery("12345"))
        for (invalid in listOf("91, 0", "0; -181", "55,37,10", "55,")) {
            assertThrows(IllegalArgumentException::class.java) { City.fromCoordinateQuery(invalid) }
        }
    }

    @Test fun providerLinksTargetTheSelectedCity() {
        val city = City(2988507, "Paris, France", 48.8566, 2.3522, "Europe/Paris")

        assertEquals("https://open-meteo.com/en/docs?latitude=48.8566&longitude=2.3522" +
            "&hourly=temperature_2m&timezone=Europe%2FParis", WeatherProvider.OPEN_METEO.forecastUrl(city))
        assertEquals("https://www.yr.no/en/forecast/daily-table/2-2988507", WeatherProvider.MET_NORWAY.forecastUrl(city))
        assertEquals("https://wttr.in/48.8566,2.3522", WeatherProvider.WTTR.forecastUrl(city))
    }

    @Test fun preservesSnowThunderstormAndSelectsDayAndNightGlyphs() {
        assertEquals(WEATHER_SNOW_THUNDER, WeatherApi.metCode("lightssnowshowersandthunder_day"))
        assertEquals(WEATHER_SNOW_THUNDER, WeatherApi.wttrCode(395))
        assertEquals(listOf("\uE30F"), weatherPhaseGlyphs(95, true))
        assertEquals(listOf("\uE32A", "\uE338"), weatherPhaseGlyphs(95, false))
        assertEquals(listOf("\uE365"), weatherPhaseGlyphs(WEATHER_SNOW_THUNDER, true))
        assertEquals(listOf("\uE367", "\uE366"), weatherPhaseGlyphs(WEATHER_SNOW_THUNDER, false))
        assertEquals(emptyList<String>(), weatherPhaseGlyphs(WEATHER_SNOW_THUNDER, null))
        assertEquals("\uE366",
            weatherPhaseGlyphs(WEATHER_SNOW_THUNDER, false).firstOrNull { it == "\uE366" })
        val city = City(1, "City", 55.75, 37.62, "Europe/Moscow")
        val weather = CurrentWeather(city, -2.0, WEATHER_SNOW_THUNDER, 1, isDay = false)
        assertEquals(weather, CurrentWeather.read(weather.json()))
    }

    @Test fun mapsWttrAndMetConditionCodes() {
        assertEquals(0, WeatherApi.wttrCode(113))
        assertEquals(3, WeatherApi.wttrCode(122))
        assertEquals(71, WeatherApi.wttrCode(326))
        assertEquals(61, WeatherApi.wttrCode(302))
        assertEquals(0, WeatherApi.metCode("clearsky_day"))
        assertEquals(61, WeatherApi.metCode("lightrain"))
        assertEquals(2, WeatherApi.metCode("partlycloudy_night"))
        assertEquals(80, WeatherApi.metCode("rainshowers_day"))
        assertEquals(WEATHER_SLEET, WeatherApi.metCode("lightsleetshowers_night"))
        assertEquals(WEATHER_SLEET_THUNDER, WeatherApi.metCode("lightssleetshowersandthunder_day"))
        assertEquals(WEATHER_SLEET, WeatherApi.wttrCode(182))
        assertEquals(56, WeatherApi.wttrCode(185))
        assertEquals(66, WeatherApi.wttrCode(314))
        assertEquals(WEATHER_ICE_PELLETS, WeatherApi.wttrCode(350))
        assertEquals(WEATHER_SANDSTORM, WeatherApi.wttrCode(140))
        assertEquals(71, WeatherApi.wttrCode(179))
        assertEquals(-1, WeatherApi.wttrCode(999))
    }
}
