package com.jaysdevapp.myweatherproject.ui.weather

import android.Manifest
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.jaysdevapp.myweatherproject.data.remote.MainDto
import com.jaysdevapp.myweatherproject.data.remote.WeatherDto
import com.jaysdevapp.myweatherproject.data.remote.WeatherInfoDto
import com.jaysdevapp.myweatherproject.ui.theme.MyWeatherProjectTheme

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun WeatherScreen(viewModel: WeatherViewModel = hiltViewModel()) {

    val state by viewModel.state.collectAsState()
    val permissionState = rememberMultiplePermissionsState(
        permissions = listOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
    )

    //앱 시작시 권한 요청 + 데이터 요청
    LaunchedEffect(key1 = true) {
        permissionState.launchMultiplePermissionRequest()
    }
    LaunchedEffect(key1 = permissionState.allPermissionsGranted) {
        if(permissionState.allPermissionsGranted){
            viewModel.loadWeatherInfo()
        }
    }

    WeatherContent(state = state)
}

@Composable
fun WeatherContent(state: WeatherUiState) {

    //전체 배경 (그라데이션)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF4A90E2), Color(0xFF13294B))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(color = Color.White)
            } else if (state.error != null) {
                Text(text = state.error, color = Color.Red)
            } else {
                state.data?.let { data ->
                    WeatherCard(data = data)
                }
            }
        }
    }
}

@Preview
@Composable
fun WeatherPreview() {

    val mockData = WeatherDto(
        main = MainDto(temp = 25.5f, humidity = 60),
        weather = listOf(WeatherInfoDto(description = "Partly Cloudy", icon = "01d")),
        cityName = "Seoul"
    )

    val mockState = WeatherUiState(
        data = mockData,
        isLoading = false
    )

    MyWeatherProjectTheme { // 네 프로젝트 테마 이름 확인!
        WeatherContent(state = mockState)
    }
}
