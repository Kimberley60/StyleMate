package com.kimberley.stylemate.ui.screens.splash

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.kimberley.stylemate.R
import com.kimberley.stylemate.navigation.ROUT_ONBOARDING
import com.kimberley.stylemate.navigation.ROUT_SPLASH
import kotlinx.coroutines.delay

// ✨ Theme Colors
val WarmGold = Color(0xFFD4AF37)
val ChampagneGold = Color(0xFFEEE1C6)
val SoftIvory = Color(0xFFFFF8E7)

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun SplashScreen(navController: NavController) {

    // 🌅 Elegant Gradient Background
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            WarmGold.copy(alpha = 0.9f),
            ChampagneGold,
            SoftIvory
        )
    )

    // 🧥 Main Splash Content
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // App Logo
            Image(
                painter = painterResource(id = R.drawable.ic_hanger),
                contentDescription = "App Logo",
                modifier = Modifier.size(180.dp)
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Title
            Text(
                text = "STYLEMATE",
                fontSize = 46.sp,
                fontWeight = FontWeight.Bold,
                fontStyle = FontStyle.Italic,
                color = WarmGold,
                textAlign = TextAlign.Center,
                style = TextStyle(letterSpacing = 2.sp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Loading Indicator
            CircularProgressIndicator(
                color = WarmGold,
                strokeWidth = 5.dp,
                modifier = Modifier.size(42.dp)
            )
        }
    }

    // 🔁 Navigate after delay
    LaunchedEffect(Unit) {
        delay(2500)
        navController.navigate(ROUT_ONBOARDING) {
            popUpTo(ROUT_SPLASH) { inclusive = true }
        }
    }
}

// 🧩 Preview
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SplashScreenPreview() {
    SplashScreen(navController = rememberNavController())
}
