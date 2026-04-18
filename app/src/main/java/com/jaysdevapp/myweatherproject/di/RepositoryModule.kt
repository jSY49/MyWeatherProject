package com.jaysdevapp.myweatherproject.di

import com.jaysdevapp.myweatherproject.domain.repository.WeatherRepository
import com.jaysdevapp.myweatherproject.data.repository.WeatherRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

//Hilt가 WeatherRepository 인터페이스를 봤을 때 WeatherRepositoryImpl을 넣어주도록
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindWeatherRepository(
        weatherRepositoryImpl: WeatherRepositoryImpl
    ): WeatherRepository

}