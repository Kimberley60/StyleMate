package com.kimberley.stylemate.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kimberley.stylemate.model.Outfit
import com.kimberley.stylemate.ui.screens.auth.LoginScreen
import com.kimberley.stylemate.ui.screens.auth.RegisterScreen
import com.kimberley.stylemate.ui.screens.closet.ClosetScreen
import com.kimberley.stylemate.ui.screens.closet.OutfitDetailScreen
import com.kimberley.stylemate.ui.screens.gender.GenderScreen
import com.kimberley.stylemate.ui.screens.home.HomeScreen
import com.kimberley.stylemate.ui.screens.onboarding.OnboardingScreen
import com.kimberley.stylemate.ui.screens.outfitgenerator.SuggestedMatchingOutfit
import com.kimberley.stylemate.ui.screens.profile.ProfileScreen
import com.kimberley.stylemate.ui.screens.splash.SplashScreen
import com.kimberley.stylemate.ui.screens.uploadoutfit.UploadOutfitScreen
import com.kimberley.stylemate.ui.screens.weather.WeatherScreen


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_SPLASH // default start
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        // 💦 Splash Screen
        composable(ROUT_SPLASH) {
            SplashScreen(navController)
        }

        // 🧭 Onboarding
        composable(ROUT_ONBOARDING) {
            OnboardingScreen(navController)
        }

        // 📝 Register
        composable(ROUT_REGISTER) {
            RegisterScreen(navController)
        }

        // 🔐 Login
        composable(ROUT_LOGIN) {
            LoginScreen(navController)
        }

        // 🏠 Home Screen
        composable(
            route = "$ROUT_HOME/{userGender}",
            arguments = listOf(
                navArgument("userGender") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val userGender = backStackEntry.arguments?.getString("userGender") ?: "male"
            HomeScreen(navController = navController, userGender = userGender)
        }

        // 🌤️ WEATHER SCREEN — receives imageUri from UploadOutfitScreen
        composable(
            route = "weather/{imageUri}",
            arguments = listOf(
                navArgument("imageUri") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val imageUri = backStackEntry.arguments?.getString("imageUri") ?: ""
            WeatherScreen(
                navController = navController,
                imageUri = imageUri
            )
        }


        // 👚 Closet Screen
        composable(ROUT_CLOSET) {
            ClosetScreen(
                navController = navController,
                userGender = "female", // can be dynamic later
                outfits = listOf(
                    Outfit(
                        outfitId =   "1",
                        category = "Dress",
                        season = "Summer",
                        condition = "Sunny",
                        imageUrl = "https://via.placeholder.com/400x500.png?text=Dress"
                    ),
                    Outfit(
                        outfitId = "2",
                        category = "Shirt",
                        season = "Spring",
                        condition = "Breezy",
                        imageUrl = "https://via.placeholder.com/400x500.png?text=Shirt"
                    ),
                    Outfit(
                        outfitId = "3",
                        category = "Shoes",
                        season = "All Seasons",
                        condition = "Any",
                        imageUrl = "https://via.placeholder.com/400x500.png?text=Shoes"
                    )
                ),
                onAddOutfit = {
                    navController.navigate("$ROUT_UPLOADOUTFIT/female")
                },
                onOutfitClick = { outfit ->
                    // ✅ Save selected outfit before navigating
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("selectedOutfit", outfit)
                    navController.navigate("outfitDetails")
                },
                onSearch = { /* TODO: Implement search later */ }
            )
        }

        // 👗 Outfit Details Screen
        composable("outfitDetails") {
            val outfit = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<Outfit>("selectedOutfit")

            outfit?.let {
                OutfitDetailScreen(
                    outfit = it,
                    onBack = { navController.popBackStack() },
                    onEdit = { /* handle edit logic */ },
                    onDelete = { /* handle delete logic */ }
                )
            }
        }

        // 🚻 Gender Screen
        composable(ROUT_GENDER) {
            GenderScreen(navController)
        }

        // 👕 Suggested Matching Outfit Screen
        composable(
            route = "suggestedMatchingOutfit/{imageUri}/{temperature}/{condition}",
            arguments = listOf(
                navArgument("imageUri") { type = NavType.StringType },
                navArgument("temperature") { type = NavType.FloatType },
                navArgument("condition") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val imageUri = backStackEntry.arguments?.getString("imageUri") ?: ""
            val temperature = backStackEntry.arguments?.getFloat("temperature") ?.toDouble() ?: 0.0
            val condition = backStackEntry.arguments?.getString("condition") ?: "Clear"

            SuggestedMatchingOutfit(
                navController = navController,
                imageUri = imageUri,
                temperature = temperature.toDouble(),
                condition = condition
            )
        }



        // 📸 Upload Outfit Screen
        composable(
            route = "$ROUT_UPLOADOUTFIT/{userGender}",
            arguments = listOf(navArgument("userGender") { type = NavType.StringType })
        ) { backStackEntry ->
            val userGender = backStackEntry.arguments?.getString("userGender") ?: "female"
            UploadOutfitScreen(navController = navController, userGender = userGender)
        }

        // 👤 Profile Screen
        composable(ROUT_PROFILE) {
            ProfileScreen(navController)
        }
    }
}
