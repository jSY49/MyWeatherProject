package com.jaysdevapp.myweatherproject.data.repository

import com.jaysdevapp.myweatherproject.BuildConfig
import com.jaysdevapp.myweatherproject.data.remote.WeatherApi
import com.jaysdevapp.myweatherproject.data.remote.WeatherDto
import com.jaysdevapp.myweatherproject.domain.repository.WeatherRepository
import javax.inject.Inject

// 실제 API 호출 로직

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi
) : WeatherRepository {

    override suspend fun getWeatherData(
        lat: Double,
        lon: Double
    ): Result<WeatherDto> {

        return try {
            val response = api.getWeather(lat,lon, BuildConfig.MAPS_API_KEY)
            Result.success(response)
        } catch (e : Exception){
            Result.failure(e)
        }
    }
}