package com.jaysdevapp.myweatherproject.domain.repository

import com.jaysdevapp.myweatherproject.data.remote.WeatherDto

// 어떤 데이터 가져올 지 정의
interface WeatherRepository {
    suspend fun getWeatherData(lat: Double, lon: Double): Result<WeatherDto>
}