package com.jaysdevapp.myweatherproject.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherInfoDto(
    @SerialName("main") val description: String,
    @SerialName("icon") val icon: String
)