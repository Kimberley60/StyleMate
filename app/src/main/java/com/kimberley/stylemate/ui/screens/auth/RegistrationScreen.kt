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
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.kimberley.stylemate.navigation.ROUT_LOGIN
import com.kimberley.stylemate.ui.theme.WarmGold
import com.kimberley.stylemate.ui.theme.ChampagneGold
import com.kimberley.stylemate.ui.theme.SoftIvory

// 🌊 Custom wave top shape
val WaveShape = GenericShape { size, _ ->
    moveTo(0f, 0f)
    quadraticBezierTo(size.width * 0.25f, 50f, size.width * 0.5f, 30f)
    quadraticBezierTo(size.width * 0.75f, 10f, size.width, 60f)
    lineTo(size.width, size.height)
    lineTo(0f, size.height)
    close()
}

@Composable
fun RegisterScreen(navController: NavController) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    // 🌅 Gradient Background
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(WarmGold.copy(alpha = 0.9f), ChampagneGold, SoftIvory)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Card with wave top (3/4 height of screen)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.75f)
                .background(SoftIvory, shape = WaveShape)
                .border(2.dp, WarmGold, shape = WaveShape)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 40.dp, start = 16.dp, end = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "StyleMate",
                    fontSize = 40.sp,
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Italic,
                    color = WarmGold
                )
                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Start your journey to smarter, effortless style",
                    fontSize = 15.sp,
                    color = Color(0xFF7A6C5F)
                )
                Spacer(modifier = Modifier.height(15.dp))

                // Username
                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    modifier = Modifier.width(360.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = WarmGold,
                        unfocusedLeadingIconColor = WarmGold
                    ),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "person"
                        )
                    },
                    placeholder = { Text(text = "Username") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                )
                Spacer(modifier = Modifier.height(10.dp))

                // Email
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.width(360.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = WarmGold,
                        unfocusedLeadingIconColor = WarmGold
                    ),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "Email"
                        )
                    },
                    placeholder = { Text(text = "Email") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                )
                Spacer(modifier = Modifier.height(10.dp))

                // Password
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier.width(360.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = WarmGold,
                        unfocusedLeadingIconColor = WarmGold
                    ),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "lock"
                        )
                    },
                    placeholder = { Text(text = "Password") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation()
                )
                Spacer(modifier = Modifier.height(10.dp))

                // Confirm Password
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    modifier = Modifier.width(360.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = WarmGold,
                        unfocusedLeadingIconColor = WarmGold
                    ),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "lock"
                        )
                    },
                    placeholder = { Text(text = "Repeat Password") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation()
                )
                Spacer(modifier = Modifier.height(15.dp))

                // Sign Up Button
                Button(
                    onClick = { navController.navigate(ROUT_LOGIN) },
                    shape = RoundedCornerShape(size = 10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = WarmGold),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Text(
                        text = "Sign Up",
                        color = SoftIvory
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))

                // Login Text
                Text(
                    text = "Already have an account? Login",
                    color = Color(0xFF7A6C5F)
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun RegisterScreenPreview() {
    RegisterScreen(navController = rememberNavController())
}
