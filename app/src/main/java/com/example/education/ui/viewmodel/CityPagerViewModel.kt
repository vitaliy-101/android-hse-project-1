package com.example.education.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.education.data.Params

class CityPagerViewModel : ViewModel() {
    fun buildWeatherUrl(city: String, selectedParam: Params): String {
        val cityPath = cityToGismeteoPath[city] ?: return GISMETEO_BASE_URL
        val forecastPath = when (selectedParam) {
            Params.TODAY -> ""
            Params.TOMORROW -> "tomorrow/"
            Params.DAYS_3 -> "3-days/"
            Params.DAYS_10 -> "10-days/"
        }
        return "$GISMETEO_BASE_URL$cityPath$forecastPath"
    }

    private companion object {
        const val GISMETEO_BASE_URL = "https://www.gismeteo.ru"

        val cityToGismeteoPath = mapOf(
            "Нижний Новгород" to "/weather-nizhny-novgorod-4355/",
            "Москва" to "/weather-moscow-4368/",
            "Санкт-Петербург" to "/weather-sankt-peterburg-4079/",
            "Пермь" to "/weather-perm-4476/",
            "Севастополь" to "/weather-sevastopol-5003/",
            "Владимир" to "/weather-vladimir-4350/",
            "Волгоград" to "/weather-volgograd-5089/",
            "Иркутск" to "/weather-irkutsk-4787/",
            "Омск" to "/weather-omsk-4578/",
            "Екатеринбург" to "/weather-yekaterinburg-4517/"
        )
    }
}
