package com.kimberley.stylemate.ui.screens.onboarding

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.kimberley.stylemate.R
import com.kimberley.stylemate.navigation.ROUT_ONBOARDING
import com.kimberley.stylemate.navigation.ROUT_REGISTER

// ✨ Warm Gold Theme Palette
val WarmGold = Color(0xFFD4AF37)
val ChampagneGold = Color(0xFFEEE1C6)
val SoftIvory = Color(0xFFFFF8E7)

data class OnboardingPage(
    val imageRes: Int,
    val title: String,
    val description: String
)

@Composable
fun OnboardingScreen(navController: NavController) {
    val pages = listOf(
        OnboardingPage(
            imageRes = R.drawable.first,
            title = "Discover",
            description = "Find your perfect style. Explore curated looks and get inspired by trending outfits."
        ),
        OnboardingPage(
            imageRes = R.drawable.second,
            title = "Organize",
            description = "Upload, tag, and organize your outfits in your virtual closet effortlessly."
        ),
        OnboardingPage(
            imageRes = R.drawable.third,
            title = "Style for Weather",
            description = "Get daily outfit suggestions based on the weather and your preferences."
        )
    )

    var currentPage by remember { mutableStateOf(0) }

    // 🌅 Gradient background
    val gradientBackground = Brush.verticalGradient(listOf(ChampagneGold, SoftIvory))

    // 🌀 Custom S-curve shape for image bottom
    val sCurveShape = GenericShape { size, _ ->
        moveTo(0f, 0f)
        lineTo(0f, size.height - 80f)
        quadraticBezierTo(
            size.width * 0.25f, size.height,
            size.width * 0.5f, size.height - 60f
        )
        quadraticBezierTo(
            size.width * 0.75f, size.height - 120f,
            size.width, size.height - 40f
        )
        lineTo(size.width, 0f)
        close()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBackground)
    ) {
        // 🖼 Top Image with S-curve
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.6f)
                .clip(sCurveShape)
        ) {
            Image(
                painter = painterResource(id = pages[currentPage].imageRes),
                contentDescription = pages[currentPage].title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Faint overlay for readability
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color(0x33000000)),
                            startY = 400f
                        )
                    )
            )

            // ✨ Animated Skip Button (fades away on last page)
            AnimatedVisibility(
                visible = currentPage < pages.lastIndex,
                enter = fadeIn(),
                exit = fadeOut(),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 40.dp, end = 20.dp)
            ) {
                TextButton(onClick = { navController.navigate(ROUT_REGISTER) }) {
                    Text(
                        text = "Skip",
                        color = WarmGold,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp
                    )
                }
            }
        }

        // 🧾 Text Section + Buttons
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .offset(y = (-10).dp)
                .shadow(
                    elevation = 10.dp,
                    shape = RoundedCornerShape(topStart = 60.dp, topEnd = 60.dp),
                    ambientColor = WarmGold.copy(alpha = 0.3f),
                    spotColor = WarmGold.copy(alpha = 0.2f)
                )
                .clip(RoundedCornerShape(topStart = 60.dp, topEnd = 60.dp))
                .background(SoftIvory)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 🧠 Title
            Text(
                text = pages[currentPage].title,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = WarmGold
            )

            Spacer(modifier = Modifier.height(4.dp))

            // 📝 Description
            Text(
                text = pages[currentPage].description,
                color = Color(0xFF7A6C5F),
                textAlign = TextAlign.Center,
                fontSize = 16.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ⬤ Page Indicator
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                pages.forEachIndexed { index, _ ->
                    Box(
                        modifier = Modifier
                            .size(if (index == currentPage) 10.dp else 8.dp)
                            .padding(4.dp)
                            .clip(RoundedCornerShape(50))
                            .background(if (index == currentPage) WarmGold else Color(0xFFE5DCC3))
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (currentPage < pages.lastIndex) {
                        currentPage++
                    } else {
                        navController.navigate(ROUT_REGISTER) {
                            popUpTo(ROUT_ONBOARDING) {
                                inclusive = true
                            } // removes onboarding from backstack
                            launchSingleTop = true // avoids multiple copies of the same destination
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = WarmGold),
                shape = RoundedCornerShape(30.dp),
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(48.dp)
            ) {
                Text(
                    text = if (currentPage == pages.lastIndex) "Get Started" else "Next",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}


@Composable
@Preview(showBackground = true, showSystemUi = true)
fun OnboardingPreview() {
    OnboardingScreen(rememberNavController())

}




