package com.example.healthwithfitness.apputility

sealed class Screen(val route : String) {
    data object Splash : Screen("splash")
    data object DashBoard : Screen("DashBoard")
    data object Fitness : Screen("fitness")
    data object Nutrition : Screen("nutrition")
}