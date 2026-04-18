package com.jaysdevapp.myweatherproject.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherDto(
    @SerialName("main") val main: MainDto,
    @SerialName("weather") val weather: List<WeatherInfoDto>,
    @SerialName("name") val cityName: String
)