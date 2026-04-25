package com.irvingr.instadev.view.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.irvingr.instadev.view.auth.login.LoginScreen
import com.irvingr.instadev.view.auth.register.RegisterScreen
import com.irvingr.instadev.view.core.navigation.screens.Login

@Composable
fun NavigationWrapper(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Login){
        composable<Login> {
//            LoginScreen()
            RegisterScreen()
        }
    }
}