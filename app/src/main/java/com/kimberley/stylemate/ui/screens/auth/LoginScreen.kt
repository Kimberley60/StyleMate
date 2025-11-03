package com.kimberley.stylemate.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.kimberley.stylemate.navigation.ROUT_GENDER
import com.kimberley.stylemate.navigation.ROUT_REGISTER
import com.kimberley.stylemate.ui.theme.WarmGold
import com.kimberley.stylemate.ui.theme.ChampagneGold
import com.kimberley.stylemate.ui.theme.SoftIvory
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            WarmGold.copy(alpha = 0.9f),
            ChampagneGold,
            SoftIvory
        )
    )

    val WaveShape = GenericShape { size, _ ->
        moveTo(0f, size.height * 0.08f)
        cubicTo(
            size.width * 0.25f, 0f,
            size.width * 0.75f, 0.15f * size.height,
            size.width, size.height * 0.08f
        )
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 🪙 Card area
        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .background(SoftIvory, shape = WaveShape)
                .border(2.dp, WarmGold, shape = WaveShape)
                .padding(horizontal = 24.dp, vertical = 24.dp),
            // ⬇ Move the column lower (between half and 3/4 height)
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 120.dp), // shifted further down
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Login",
                    fontSize = 38.sp,
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.Bold,
                    color = WarmGold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Please sign in to continue",
                    fontSize = 15.sp,
                    color = Color(0xFF7A6C5F)
                )

                Spacer(modifier = Modifier.height(25.dp))

                // ✉️ Email Field
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Enter your email") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = WarmGold,
                        unfocusedBorderColor = WarmGold,
                        focusedLeadingIconColor = WarmGold,
                        unfocusedLeadingIconColor = WarmGold
                    ),
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Email, contentDescription = "Email")
                    },
                    label = { Text("Email") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(15.dp))

                // 🔒 Password Field
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Enter your password") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = WarmGold,
                        unfocusedBorderColor = WarmGold,
                        focusedLeadingIconColor = WarmGold,
                        unfocusedLeadingIconColor = WarmGold
                    ),
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Lock, contentDescription = "Password")
                    },
                    label = { Text("Password") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(25.dp))

                // 🌟 Login Button
                var isPressed by remember { mutableStateOf(false) }
                val coroutineScope = rememberCoroutineScope()

// Run this effect automatically when isPressed changes
                LaunchedEffect(isPressed) {
                    if (isPressed) {
                        // Small visual delay to show the press animation
                        kotlinx.coroutines.delay(150)
                        isPressed = false
                    }
                }

                Button(
                    onClick = {
                        isPressed = true
                        coroutineScope.launch {
                            // Navigate after the visual press
                            navController.navigate(ROUT_GENDER)
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = WarmGold),
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = if (isPressed) 20.dp else 8.dp,
                            shape = RoundedCornerShape(10.dp),
                            ambientColor = WarmGold.copy(alpha = 0.6f),
                            spotColor = WarmGold.copy(alpha = 0.6f)
                        ),
                    contentPadding = PaddingValues(vertical = 12.dp)
                ) {
                    Text(
                        text = "Continue",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                        text = "Login",
                        color = SoftIvory,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // 🔗 Register link
                TextButton(onClick = { navController.navigate(ROUT_REGISTER) }) {
                    Text(
                        text = "Don't have an account? Sign Up",
                        color = Color(0xFF7A6C5F)
                    )
                }
            }
        }
    }


@Preview(showSystemUi = true, showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen(rememberNavController())
}
