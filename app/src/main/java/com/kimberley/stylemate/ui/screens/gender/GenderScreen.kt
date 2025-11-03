package com.kimberley.stylemate.ui.screens.gender

import android.content.Context
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.kimberley.stylemate.R
import com.kimberley.stylemate.navigation.ROUT_GENDER
import com.kimberley.stylemate.navigation.ROUT_HOME
import com.kimberley.stylemate.ui.theme.WarmGold
import com.kimberley.stylemate.ui.theme.ChampagneGold
import com.kimberley.stylemate.ui.theme.SoftIvory
import kotlinx.coroutines.launch
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

// 🗂 Create DataStore instance for gender persistence
val Context.userPreferencesDataStore by preferencesDataStore(name = "user_preferences")

class GenderViewModel(private val context: Context) : ViewModel() {
    private val SELECTED_GENDER = stringPreferencesKey("selected_gender")

    fun saveGender(gender: String) {
        viewModelScope.launch {
            context.userPreferencesDataStore.edit { prefs ->
                prefs[SELECTED_GENDER] = gender
            }
        }
    }
}

@Composable
fun AnimatedGradientBackground(content: @Composable () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "goldGradient")
    val animatedOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1200f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "offsetAnim"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        SoftIvory.copy(alpha = 0.95f),
                        ChampagneGold.copy(alpha = 0.9f),
                        WarmGold.copy(alpha = 0.8f)
                    ),
                    start = Offset(animatedOffset, 0f),
                    end = Offset(animatedOffset, 2000f)
                )
            )
    ) {
        content()
    }
}

@Composable
fun GenderScreen(navController: NavController) {
    val context = LocalContext.current
    val viewModel = remember { GenderViewModel(context) }
    var selectedGender by remember { mutableStateOf<String?>(null) }

    AnimatedGradientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 🌟 Header
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Welcome to StyleMate",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = WarmGold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Choose your style journey.\nWe’ll personalize outfits just for you.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF7A6C5F),
                    textAlign = TextAlign.Center
                )
            }

            // 🚻 Gender Options
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                GenderCard(
                    label = "Male",
                    icon = R.drawable.male,
                    isSelected = selectedGender == "male",
                    accentColor = ChampagneGold.copy(alpha = 0.9f),
                    onClick = { selectedGender = "male" }
                )
                GenderCard(
                    label = "Female",
                    icon = R.drawable.female,
                    isSelected = selectedGender == "female",
                    accentColor = WarmGold.copy(alpha = 0.85f),
                    onClick = { selectedGender = "female" }
                )
            }

            // 🎯 Continue Button
            Button(
                onClick = {
                    selectedGender?.let { gender ->
                        // ✅ Save selected gender permanently
                        viewModel.saveGender(gender)

                        // ✅ Navigate to home, clearing GenderScreen
                        val encodedGender = URLEncoder.encode(gender, StandardCharsets.UTF_8.toString())
                        navController.navigate("$ROUT_HOME/$encodedGender") {
                            popUpTo(ROUT_GENDER) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                },
                enabled = selectedGender != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .border(2.dp, Color(0xFFA87143), RoundedCornerShape(14.dp))
                    .shadow(12.dp, RoundedCornerShape(14.dp), clip = false)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(WarmGold, Color(0xFFDDB970), ChampagneGold)
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    disabledContainerColor = ChampagneGold.copy(alpha = 0.6f)
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 14.dp
                )
            ) {
                Text(
                    text = "Continue",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = SoftIvory
                )
            }
        }
    }
}

@Composable
fun GenderCard(
    label: String,
    icon: Int,
    isSelected: Boolean,
    accentColor: Color,
    onClick: () -> Unit
) {
    val animatedElevation by animateDpAsState(
        targetValue = if (isSelected) 12.dp else 4.dp,
        label = "cardElevation"
    )
    val animatedColor by animateColorAsState(
        targetValue = if (isSelected) accentColor else SoftIvory,
        label = "cardColor"
    )
    val animatedTextColor by animateColorAsState(
        targetValue = if (isSelected) SoftIvory else Color(0xFF7A6C5F),
        label = "textColor"
    )

    Surface(
        modifier = Modifier
            .width(140.dp)
            .height(180.dp)
            .clickable { onClick() }
            .shadow(animatedElevation, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        color = animatedColor,
        tonalElevation = 6.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = icon),
                contentDescription = "$label Icon",
                modifier = Modifier.size(64.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = label,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = animatedTextColor
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GenderScreenPreview() {
    GenderScreen(navController = rememberNavController())
}
