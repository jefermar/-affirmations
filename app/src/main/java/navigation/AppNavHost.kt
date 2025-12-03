package com.example.affirmations.navigation

import Screen.Screen1
import Screen.Screen2
import Screen.Screen3
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import com.example.affirmations.navigation.AppRoutes.Screen1

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = AppRoutes.Screen2,
        modifier = modifier
    ) {
        composable(AppRoutes.Screen1) { Screen1() }
        composable(AppRoutes.Screen2) { Screen2() }
        composable(AppRoutes.Screen3) { Screen3() }
    }
}
