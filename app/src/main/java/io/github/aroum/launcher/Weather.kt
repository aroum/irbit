package io.github.aroum.launcher

import io.github.aroum.android.common.BackupStreams
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URI
import java.net.URLEncoder
import java.time.ZoneId

internal const val DEFAULT_WEATHER_MINUTES = 30
internal const val WEATHER_FORMAT_C_ICON = 4
internal const val WEATHER_FORMAT_F_ICON = 5
internal val WEATHER_MINUTES_RANGE = 30..180

// Codes outside the Open-Meteo range preserve conditions from the other providers.
internal const val WEATHER_SLEET = 100
internal const val WEATHER_SLEET_THUNDER = 101
internal const val WEATHER_ICE_PELLETS = 102
internal const val WEATHER_HAZE = 103
internal const val WEATHER_DUST = 104
internal const val WEATHER_SANDSTORM = 105
internal const val WEATHER_SMOKE = 106
internal const val WEATHER_SMOG = 107
internal const val WEATHER_BLOWING_SNOW = 108
internal const val WEATHER_SNOW_THUNDER = 109

internal enum class WeatherProvider(val label: String) {
    OPEN_METEO("Open-Meteo"),
    MET_NORWAY("MET Norway"),
    WTTR("wttr.in");

    fun forecastUrl(city: City): String = when (this) {
        OPEN_METEO -> "https://open-meteo.com/en/docs?latitude=${city.latitude}&longitude=${city.longitude}" +
            "&hourly=temperature_2m&timezone=${encode(city.forecastTimezone)}"
        MET_NORWAY -> if (city.isCoordinate) metForecastUrl(city)
        else "https://www.yr.no/en/forecast/daily-table/2-${city.id}"
        WTTR -> "https://wttr.in/${city.latitude},${city.longitude}"
    }
}

internal data class City(
    val id: Long,
    val label: String,
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
) {
    init {
        require(id >= 0 && label.isNotBlank() && label.length <= 300)
        require(latitude in -90.0..90.0 && longitude in -180.0..180.0)
        ZoneId.of(timezone)
    }

    val isCoordinate get() = id == 0L
    val forecastTimezone get() = if (isCoordinate) "auto" else timezone

    fun json() = JSONObject().put("id", id).put("label", label)
        .put("latitude", latitude).put("longitude", longitude).put("timezone", timezone)

    companion object {
        private val decimal = """[+-]?(?:[0-9]+(?:[.,][0-9]+)?|[.,][0-9]+)"""
        private val dotDecimal = decimal.replace("[.,]", "[.]")
        private val commaPair = Regex("""($dotDecimal)\s*,\s*($dotDecimal)""")
        private val separatedPair = Regex("""($decimal)(?:\s*;\s*|\s+)($decimal)""")
        private val coordinateCharacters = Regex("""[0-9+.,;\s-]+""")

        fun fromCoordinateQuery(value: String): City? {
            val query = value.trim().replace('−', '-').replace('\u00A0', ' ')
            if (!coordinateCharacters.matches(query) || query.none { it == ',' || it == ';' || it.isWhitespace() }) {
                return null
            }
            val pair = requireNotNull(commaPair.matchEntire(query) ?: separatedPair.matchEntire(query))
            val latitude = pair.groupValues[1].replace(',', '.').toDouble()
            val longitude = pair.groupValues[2].replace(',', '.').toDouble()
            return City(0, "$latitude, $longitude", latitude, longitude, "UTC")
        }

        fun read(json: JSONObject) = City(json.getLong("id"), json.getString("label"),
            json.getDouble("latitude"), json.getDouble("longitude"), json.getString("timezone"))
    }
}

internal data class CurrentWeather(val city: City, val celsius: Double, val code: Int, val fetched: Long,
    val provider: WeatherProvider = WeatherProvider.OPEN_METEO,
    val isDay: Boolean? = null,
) {
    init {
        require(celsius.isFinite() && fetched > 0)
    }

    fun json() = city.json().put("temperature_2m", celsius).put("weather_code", code).put("fetched", fetched)
        .put("provider", provider.name).put("is_day", isDay)

    companion object {
        fun read(json: JSONObject) = CurrentWeather(City.read(json), json.getDouble("temperature_2m"),
            json.getInt("weather_code"), json.getLong("fetched"),
            WeatherProvider.valueOf(json.optString("provider", WeatherProvider.OPEN_METEO.name)),
            json.opt("is_day") as? Boolean)
    }
}

internal object WeatherApi {
    fun search(query: String, language: String): List<City> {
        val result = get("https://geocoding-api.open-meteo.com/v1/search?name=${encode(query)}&language=${encode(language)}")
            .optJSONArray("results") ?: return emptyList()
        return (0 until result.length()).mapNotNull { index ->
            runCatching {
                val item = result.getJSONObject(index)
                val label = listOf("name", "admin1", "country").map { item.optString(it) }
                    .filter(String::isNotBlank).distinct().joinToString(", ")
                City(item.getLong("id"), label, item.getDouble("latitude"),
                    item.getDouble("longitude"), item.getString("timezone"))
            }.getOrNull()
        }
    }

    fun current(city: City, provider: WeatherProvider): CurrentWeather {
        val lat = coordinate(city.latitude)
        val lon = coordinate(city.longitude)
        val (temperature, code, isDay) = when (provider) {
            WeatherProvider.OPEN_METEO -> {
                val data = get("https://api.open-meteo.com/v1/forecast?latitude=$lat&longitude=$lon" +
                    "&current=temperature_2m,weather_code,is_day&timezone=${encode(city.forecastTimezone)}").getJSONObject("current")
                val day = when (data.optInt("is_day", -1)) {
                    1 -> true
                    0 -> false
                    else -> null
                }
                Triple(data.getDouble("temperature_2m"), data.getInt("weather_code"), day)
            }
            WeatherProvider.MET_NORWAY -> {
                val data = get(metForecastUrl(city))
                    .getJSONObject("properties").getJSONArray("timeseries").getJSONObject(0).getJSONObject("data")
                val symbol = data.optJSONObject("next_1_hours") ?: data.optJSONObject("next_6_hours")
                val symbolCode = symbol?.getJSONObject("summary")?.getString("symbol_code").orEmpty()
                val day = when {
                    symbolCode.endsWith("_day") -> true
                    symbolCode.endsWith("_night") -> false
                    else -> null
                }
                Triple(data.getJSONObject("instant").getJSONObject("details").getDouble("air_temperature"),
                    metCode(symbolCode), day)
            }
            WeatherProvider.WTTR -> {
                val (temp, condition) = parseWttr(get("https://wttr.in/$lat,$lon?format=j1", timeoutMs = 12_000))
                Triple(temp, condition, null)
            }
        }
        return CurrentWeather(city, temperature, code, System.currentTimeMillis(), provider, isDay)
    }

    internal fun parseWttr(root: JSONObject): Pair<Double, Int> {
        val conditions = root.optJSONArray("current_condition")
            ?: root.getJSONObject("data").getJSONArray("current_condition")
        val data = conditions.getJSONObject(0)
        val temp = data.get("temp_C").toString().trim().toDouble()
        val code = data.get("weatherCode").toString().trim().toInt()
        return temp to wttrCode(code)
    }

    internal fun metCode(symbol: String): Int = when {
        "sleet" in symbol && "thunder" in symbol -> WEATHER_SLEET_THUNDER
        "snow" in symbol && "thunder" in symbol -> WEATHER_SNOW_THUNDER
        "thunder" in symbol -> 95
        "sleet" in symbol -> WEATHER_SLEET
        "snow" in symbol -> 71
        "rainshowers" in symbol -> 80
        "rain" in symbol -> 61
        symbol.startsWith("fog") -> 45
        symbol.startsWith("clearsky") -> 0
        symbol.startsWith("fair") -> 1
        symbol.startsWith("partlycloudy") -> 2
        symbol.startsWith("cloudy") -> 3
        else -> -1
    }

    internal fun wttrCode(code: Int): Int = when (code) {
        113 -> 0
        116 -> 2
        119, 122 -> 3
        125 -> WEATHER_HAZE
        128, 131, 134, 158, 161 -> WEATHER_DUST
        137, 140 -> WEATHER_SANDSTORM
        146, 149 -> WEATHER_SMOKE
        152, 155 -> WEATHER_SMOG
        143, 248, 260 -> 45
        200, 386, 389 -> 95
        392, 395 -> WEATHER_SNOW_THUNDER
        176, 353, 356, 359 -> 80
        179, 323, 326, 329, 332, 335, 338, 368, 371 -> 71
        182, 317, 320, 362, 365 -> WEATHER_SLEET
        185, 281, 284 -> 56
        227, 230 -> WEATHER_BLOWING_SNOW
        263, 266 -> 51
        293, 296, 299, 302, 305, 308 -> 61
        311, 314 -> 66
        350, 374, 377 -> WEATHER_ICE_PELLETS
        else -> -1
    }

    private fun get(address: String, timeoutMs: Int = 5000): JSONObject {
        val connection = URI(address).toURL().openConnection() as HttpURLConnection
        return try {
            connection.setRequestProperty("User-Agent", "irbit (https://github.com/aroum/irbit)")
            connection.setRequestProperty("Accept", "application/json")
            connection.connectTimeout = timeoutMs
            connection.readTimeout = timeoutMs
            connection.instanceFollowRedirects = false
            check(connection.responseCode == HttpURLConnection.HTTP_OK)
            JSONObject(connection.inputStream.use { BackupStreams.readBounded(it, JSON_LIMIT).decodeToString(throwOnInvalidSequence = true) })
        } finally {
            connection.disconnect()
        }
    }
}

internal fun weatherPhaseGlyphs(code: Int, isDay: Boolean?): List<String> {
    if (isDay == null) return emptyList()
    return when (code) {
        0, 1 -> if (isDay) listOf("\uE30D") else listOf("\uE32B")
        2 -> if (isDay) listOf("\uE302") else listOf("\uE379", "\uE37B")
        45, 48 -> if (isDay) listOf("\uE303") else listOf("\uE346")
        51, 53, 55 -> if (isDay) listOf("\uE30B") else listOf("\uE328", "\uE336")
        56, 57, 66, 67 -> if (isDay) listOf("\uE306") else listOf("\uE323", "\uE331")
        61, 63, 65 -> if (isDay) listOf("\uE308") else listOf("\uE325", "\uE333")
        71, 73, 75, 77, 85, 86 -> if (isDay) listOf("\uE30A") else listOf("\uE327", "\uE335")
        80, 81, 82 -> if (isDay) listOf("\uE309") else listOf("\uE326", "\uE334")
        95, 97 -> if (isDay) listOf("\uE30F") else listOf("\uE32A", "\uE338")
        96, 99 -> if (isDay) listOf("\uE30E") else listOf("\uE329", "\uE337")
        WEATHER_SLEET -> if (isDay) listOf("\uE3AA") else listOf("\uE3AC", "\uE3AB")
        WEATHER_SLEET_THUNDER -> if (isDay) listOf("\uE362") else listOf("\uE364", "\uE363")
        WEATHER_SNOW_THUNDER -> if (isDay) listOf("\uE365") else listOf("\uE367", "\uE366")
        WEATHER_ICE_PELLETS -> if (isDay) listOf("\uE304") else listOf("\uE321", "\uE32F")
        WEATHER_BLOWING_SNOW -> if (isDay) listOf("\uE35F") else listOf("\uE361", "\uE360")
        else -> emptyList()
    }
}

private fun coordinate(value: Double) = String.format(java.util.Locale.ROOT, "%.4f", value)

private fun metForecastUrl(city: City) = "https://api.met.no/weatherapi/locationforecast/2.0/compact" +
    "?lat=${coordinate(city.latitude)}&lon=${coordinate(city.longitude)}"

private fun encode(value: String) = URLEncoder.encode(value, Charsets.UTF_8.name())
