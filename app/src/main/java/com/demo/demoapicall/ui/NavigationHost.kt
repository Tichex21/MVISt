package com.demo.demoapicall.ui

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.demo.demoapicall.ui.screen.LoginScreen
import com.demo.demoapicall.ui.screen.SplashScreen


@Composable
fun AppNavHost() {

    val context = LocalContext.current
    val navController = rememberNavController()

    NavHost(navController, "Splash") {
        composable("Splash") {
            SplashScreen() {
                navController.currentBackStackEntry?.savedStateHandle?.set(
                    "msg", "Hello"
                )
               navController.navigate("Login") {
                    popUpTo("Splash") { inclusive = true }
                }
            }

        }

        composable("Login") {
            val msg =
                navController
                    .previousBackStackEntry
                    ?.savedStateHandle
                    ?.get<String>(
                        "msg"
                    )
           //Toast.makeText(context,msg+"", Toast.LENGTH_LONG).show()
            LoginScreen()
        }
    }

}