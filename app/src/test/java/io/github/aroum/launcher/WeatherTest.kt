package io.github.aroum.launcher

import org.junit.Assert.assertEquals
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

    @Test fun providerLinksTargetTheSelectedCity() {
        val city = City(2988507, "Paris, France", 48.8566, 2.3522, "Europe/Paris")

        assertEquals("https://open-meteo.com/en/docs?latitude=48.8566&longitude=2.3522" +
            "&hourly=temperature_2m&timezone=Europe%2FParis", WeatherProvider.OPEN_METEO.forecastUrl(city))
        assertEquals("https://www.yr.no/en/forecast/daily-table/2-2988507", WeatherProvider.MET_NORWAY.forecastUrl(city))
        assertEquals("https://wttr.in/48.8566,2.3522", WeatherProvider.WTTR.forecastUrl(city))
    }

    @Test fun mapsWttrAndMetConditionCodes() {
        assertEquals(0, WeatherApi.wttrCode(113))
        assertEquals(3, WeatherApi.wttrCode(122))
        assertEquals(71, WeatherApi.wttrCode(326))
        assertEquals(61, WeatherApi.wttrCode(302))
        assertEquals(0, WeatherApi.metCode("clearsky_day"))
        assertEquals(61, WeatherApi.metCode("lightrain"))
    }
}
