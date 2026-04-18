package com.jaysdevapp.myweatherproject.ui.weather

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.compose.AsyncImagePainter
import com.jaysdevapp.myweatherproject.R
import com.jaysdevapp.myweatherproject.data.remote.MainDto
import com.jaysdevapp.myweatherproject.data.remote.WeatherDto
import com.jaysdevapp.myweatherproject.data.remote.WeatherInfoDto
import com.jaysdevapp.myweatherproject.ui.theme.MyWeatherProjectTheme

@Composable
fun WeatherCard(data: WeatherDto) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.15f) // 반투명 효과
        ),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = data.cityName,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 날씨 아이콘 (Coil 사용)
            AsyncImage(
                model = "https://openweathermap.org/img/wn/${data.weather.firstOrNull()?.icon}@4x.png",
                contentDescription = null,
                modifier = Modifier.size(120.dp),
                onState = { state: AsyncImagePainter.State -> // 타입을 직접 써줘!
                    when (state) {
                        is AsyncImagePainter.State.Error -> {
                            Log.e("WeatherApp", "이미지 로딩 실패 원인: ${state.result.throwable}")
                        }
                        is AsyncImagePainter.State.Success -> {
                            Log.d("WeatherApp", "이미지 로딩 성공!")
                        }
                        else -> {}
                    }
                }
            )

            Text(
                text = "${data.main.temp.toInt()}°C",
                style = MaterialTheme.typography.displayLarge.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )

            Text(
                text = data.weather.firstOrNull()?.description ?: "",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 추가 정보 (습도 등)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                WeatherInfoItem(label = "Humidity", value = "${data.main.humidity}%")
                WeatherInfoItem(label = "Wind", value = "TODO") // Wind 속도 추가 가능
            }
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WeatherCardPreview() {
    val mockWeatherData = WeatherDto(
        main = MainDto(
            temp = 29.8f,
            humidity = 85
        ),
        weather = listOf(
            WeatherInfoDto(
                description = "흐리고 비",
                icon = "10d"    // 비 아이콘 (OpenWeatherMap 기준)
            )
        ),
        cityName = "Seoul"
    )

    // 2. 테마를 감싸서 프리뷰 생성
    MyWeatherProjectTheme {
        // 프리뷰에서는 배경 그라데이션이 없으니, 실제 앱처럼 보이기 위해
        // 간단한 파란색 배경을 Box로 깔아주자.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1E88E5)), // 앱 메인 색상과 비슷한 파란색
            contentAlignment = Alignment.Center
        ) {
            WeatherCard(data = mockWeatherData)
        }
    }
}