package com.jaysdevapp.myweatherproject.ui.weather

import com.jaysdevapp.myweatherproject.data.remote.WeatherDto


data class WeatherUiState(
    val data: WeatherDto? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)