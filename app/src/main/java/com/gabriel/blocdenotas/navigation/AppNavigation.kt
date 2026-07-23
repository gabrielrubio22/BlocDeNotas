package com.gabriel.blocdenotas.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gabriel.blocdenotas.ui.screens.CreateNoteScreen
import com.gabriel.blocdenotas.ui.screens.HomeScreen

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME){
            HomeScreen(
                onAddNoteClick = {
                    navController.navigate(Routes.CREATE_NOTE)
                }
            )
        }

        composable(Routes.CREATE_NOTE){
            CreateNoteScreen()
        }


    }

}