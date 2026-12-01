package com.example.healthwithfitness

import DashboardScreen
import FitnessScreen
 import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.healthwithfitness.apputility.Screen

import com.example.healthwithfitness.feature_splash.presentation.screen.SplashScreenUi
import com.example.healthwithfitness.features_nutrition.presention.screen.NutritionScreen

@Composable
fun AppNavGraph(navController: NavHostController = rememberNavController()){

    NavHost(navController = navController,
            startDestination = Screen.Splash.route ){
        composable(Screen.Splash.route){
            SplashScreenUi(
                onSplashFinished = {
                    navController.navigate(
                        Screen.DashBoard.route
                    ) {
                         popUpTo(Screen.Splash.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Screen.DashBoard.route){
            DashboardScreen(
                onFitnessClick = {
                    navController.navigate(Screen.Fitness.route)
                },
                onTechnologyClick = {
                    navController.navigate(Screen.Nutrition.route)
                }
            )
        }


        composable(Screen.Fitness.route) {
            FitnessScreen()
        }
        composable(Screen.Nutrition.route) {
            NutritionScreen()
        }

    }

}