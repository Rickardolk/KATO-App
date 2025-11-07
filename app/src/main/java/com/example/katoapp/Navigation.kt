package com.example.katoapp

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.katoapp.view.Dashboard_User
import com.example.katoapp.view.Login_Screen
import com.example.katoapp.view.Register_Screen
import com.example.katoapp.view.ResetPass_Screen

@Composable
fun Navigation() {
    val context = LocalContext.current
    val navController = rememberNavController()

    NavHost(
        startDestination = "Login_Screen",
        navController = navController
    ) {
        composable("Login_Screen") {
            Login_Screen(
                context = context,
                navController = navController
            )
        }
        composable("Register_Screen") {
            Register_Screen(
                context = context ,
                navController = navController
            )
        }
        composable("ResetPass_Screen") {
            ResetPass_Screen(
                context = context,
                navController = navController
            )
        }
        composable("Dashboard_User") {
            Dashboard_User()
        }
    }
}