package com.jaysdevapp.myweatherproject.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MainDto(
    @SerialName("temp") val temp: Float,
    @SerialName("humidity") val humidity: Int
)