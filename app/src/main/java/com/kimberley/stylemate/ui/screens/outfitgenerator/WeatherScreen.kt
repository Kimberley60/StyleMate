package com.kimberley.stylemate.ui.screens.weather

import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.kimberley.stylemate.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query


// ---------- DATA MODELS ----------
data class WeatherResponse(
    val main: Main,
    val weather: List<WeatherDescription>
)

data class Main(val temp: Double)
data class WeatherDescription(val main: String, val description: String)


// ---------- RETROFIT API ----------
interface WeatherApiService {
    @GET("weather")
    suspend fun getWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): WeatherResponse
}


// ---------- RETROFIT INSTANCE ----------
object RetrofitInstance {
    private const val BASE_URL = "https://api.openweathermap.org/data/2.5/"

    val api: WeatherApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WeatherApiService::class.java)
    }
}


// ---------- VIEWMODEL ----------
class WeatherViewModel : ViewModel() {

    private val _weather = MutableStateFlow<WeatherResponse?>(null)
    val weather: StateFlow<WeatherResponse?> = _weather

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun fetchWeather(city: String, apiKey: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getWeather(city, apiKey)
                _weather.value = response
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Failed to fetch weather: ${e.message}"
                _weather.value = null
            }
        }
    }
}


// ---------- COMPOSABLE UI ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    navController: NavController,
    imageUri: String // ✅ Comes from UploadOutfitScreen
) {
    val apiKey = "d356bc0b629b4294518ba39de1a447a7"
    val viewModel: WeatherViewModel = viewModel()

    var city by remember { mutableStateOf("Nairobi") }
    var isLoading by remember { mutableStateOf(false) }

    val weatherState by viewModel.weather.collectAsState()
    val errorMessage by viewModel.error.collectAsState()

    val gradientBrush = Brush.verticalGradient(
        colors = listOf(Color(0xFF3F51B5), Color(0xFF2196F3), Color(0xFF64B5F6))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = gradientBrush)
            .padding(16.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "☀ Live Weather Update",
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            OutlinedTextField(
                value = city,
                onValueChange = { city = it },
                label = { Text("Enter your city", color = Color.White) },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.7f),
                    cursorColor = Color.White
                ),
                textStyle = LocalTextStyle.current.copy(color = Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if (city.isNotBlank()) {
                        isLoading = true
                        viewModel.fetchWeather(city, apiKey)
                    }
                },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .shadow(8.dp, RoundedCornerShape(50))
            ) {
                Text("Check Weather", color = Color(0xFF3F51B5), fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (isLoading && weatherState == null && errorMessage == null) {
                CircularProgressIndicator(color = Color.White)
            }

            weatherState?.let { weather ->
                isLoading = false
                val temperature = weather.main.temp
                val condition = weather.weather.firstOrNull()?.main ?: "Clear"

                val suggestion = when {
                    temperature < 15 -> Triple("🥶 Cold Weather", R.drawable.jacket, "Wear a cozy jacket and scarf.")
                    temperature in 15.0..25.0 -> Triple("🌤 Mild Weather", R.drawable.shirt, "Perfect day for a comfy T-shirt and jeans.")
                    else -> Triple("🔥 Hot Weather", R.drawable.shorts, "Stay cool with shorts and light clothes.")
                }

                AnimatedVisibility(visible = true, enter = fadeIn(), exit = fadeOut()) {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.96f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .animateContentSize(),
                        elevation = CardDefaults.cardElevation(10.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Current Temp in $city",
                                style = MaterialTheme.typography.titleMedium.copy(color = Color.Gray)
                            )
                            Text(
                                text = "${"%.1f".format(temperature)}°C ($condition)",
                                style = MaterialTheme.typography.displaySmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF2196F3)
                                )
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Image(
                                painter = painterResource(id = suggestion.second),
                                contentDescription = null,
                                modifier = Modifier.size(130.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = suggestion.first,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF333333)
                                )
                            )
                            Text(
                                text = suggestion.third,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = Color(0xFF666666),
                                    textAlign = TextAlign.Center
                                ),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // ✅ Navigate to SuggestedMatchingOutfit screen
                            Button(
                                onClick = {
                                    navController.navigate(
                                        "suggestedMatchingOutfit/${Uri.encode(imageUri)}/${temperature}/${condition}"
                                    )

                                },
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3F51B5))
                            ) {
                                Text("Continue to Outfit Suggestions", color = Color.White)
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(Icons.Default.ArrowForward, contentDescription = null, tint = Color.White)
                            }
                        }
                    }
                }
            }

            errorMessage?.let {
                isLoading = false
                Text("⚠️ $it", color = Color.Red, fontWeight = FontWeight.Bold)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun WeatherScreenPreview() {
    WeatherScreen(
        navController = rememberNavController(),
        imageUri = "https://example.com/sample.jpg"
    )
}
