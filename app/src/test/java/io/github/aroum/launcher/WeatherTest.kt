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

    @Test fun mapsWttrAndMetConditionCodes() {
        assertEquals(0, WeatherApi.wttrCode(113))
        assertEquals(3, WeatherApi.wttrCode(122))
        assertEquals(71, WeatherApi.wttrCode(326))
        assertEquals(61, WeatherApi.wttrCode(302))
        assertEquals(0, WeatherApi.metCode("clearsky_day"))
        assertEquals(61, WeatherApi.metCode("lightrain"))
    }
}
