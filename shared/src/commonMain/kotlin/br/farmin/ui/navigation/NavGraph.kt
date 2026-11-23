package br.farmin.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import br.farmin.ui.screens.home.HomeScreen
import br.farmin.ui.screens.login.LoginScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onCreateAccountClick = {
                   navController.navigate("new_account")
                },
                onForgotPassClick = {
                    navController.navigate("forgot_password")
                }
            )
        }
        composable("home") { HomeScreen() }
        composable("setup") {

        }
    }
}
