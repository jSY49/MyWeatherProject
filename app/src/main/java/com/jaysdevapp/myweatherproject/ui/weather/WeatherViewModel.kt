package com.jaysdevapp.myweatherproject.ui.weather

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jaysdevapp.myweatherproject.data.remote.MainDto
import com.jaysdevapp.myweatherproject.data.remote.WeatherDto
import com.jaysdevapp.myweatherproject.data.remote.WeatherInfoDto
import com.jaysdevapp.myweatherproject.domain.location.LocationTracker
import com.jaysdevapp.myweatherproject.domain.repository.WeatherRepository
import com.jaysdevapp.myweatherproject.ui.theme.MyWeatherProjectTheme
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: WeatherRepository,
    private val locationTracker: LocationTracker
) : ViewModel() {

    private val _state = MutableStateFlow(WeatherUiState())
    val state = _state.asStateFlow()

    fun loadWeatherInfo() {

        viewModelScope.launch {

            _state.update { it.copy(isLoading = true, error = null) }

            // 위치 가져오기
            val location = locationTracker.getCurrentLocation()
            Log.d("WeatherApp", "Location: $location") // 로그 추가!

            if (location != null) {
                val result = repository.getWeatherData(location.latitude, location.longitude)
                result.onSuccess { dto ->
                    Log.d("WeatherApp", "Success: ${dto.cityName}")
                    _state.update { it.copy(data = dto, isLoading = false) }
                }.onFailure { exception ->
                    Log.e("WeatherApp", "Error: ${exception.message}")
                    _state.update { it.copy(error = exception.message, isLoading = false) }
                }
            } else {
                // 위치 못가져오면 에러 처리
                _state.update {
                    Log.d("WeatherApp", "Location is null")
                    it.copy(isLoading = false, error = "위치 정보를 가져올 수 없습니다.")
                }
            }
        }
    }

}

