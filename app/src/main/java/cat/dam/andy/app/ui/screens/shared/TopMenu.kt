package cat.dam.andy.app.ui.screens.shared

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import cat.dam.andy.app.ui.navigation.NavigationConstants
import cat.dam.andy.app.ui.theme.Blue
import cat.dam.andy.app.ui.theme.Gray
import cat.dam.andy.app.ui.theme.White

private data class NavItem(val route: String, val label: String)

private val navItems = listOf(
    NavItem(NavigationConstants.EXERCICI_6, "Ex 6: Calculadora"),
    NavItem(NavigationConstants.EXERCICI_23, "Ex 23: Scaffold")
)

@Composable
fun TopMenu(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: NavigationConstants.EXERCICI_6

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Gray)
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        navItems.forEach { item ->
            val isSelected = currentRoute == item.route
            Button(
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSelected) Blue else Color.LightGray,
                    contentColor = if (isSelected) White else Color.Black
                ),
                shape = RoundedCornerShape(50)
            ) {
                Text(item.label)
            }
        }
    }
}
