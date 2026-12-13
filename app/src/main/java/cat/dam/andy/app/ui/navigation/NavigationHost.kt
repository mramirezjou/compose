package cat.dam.andy.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import cat.dam.andy.app.ui.navigation.NavigationConstants.EXERCICI_23
import cat.dam.andy.app.ui.navigation.NavigationConstants.EXERCICI_6
import cat.dam.andy.app.ui.screens.Exercici23Screen
import cat.dam.andy.app.ui.screens.Exercici6Screen

@Composable
fun NavigationHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = EXERCICI_6) {
        composable(EXERCICI_6) { Exercici6Screen() }
        composable(EXERCICI_23) { Exercici23Screen() }
    }
}
