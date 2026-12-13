package cat.dam.andy.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.dam.andy.app.ui.theme.AppTheme
import cat.dam.andy.app.ui.theme.Black
import cat.dam.andy.app.ui.theme.Blue
import cat.dam.andy.app.ui.theme.Fuchsia
import cat.dam.andy.app.ui.theme.Gray
import cat.dam.andy.app.ui.theme.Green
import cat.dam.andy.app.ui.theme.White

/**
 * Exercici 23: Estructura general de pantalla amb Scaffold.
 * Inclou TopAppBar (fons Blue, text White), BottomAppBar (fons Gray, text White, padding 8dp),
 * FloatingActionButton (fons Fuchsia/Magenta, text White) i contingut principal (fons Green, text Black).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Exercici23Screen() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = "TopAppBar", color = White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Blue,
                    titleContentColor = White
                )
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = Gray,
                contentColor = White,
                contentPadding = PaddingValues(8.dp)
            ) {
                Text(
                    text = "BottomAppBar",
                    color = White,
                    modifier = Modifier.padding(8.dp)
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { },
                shape = CircleShape,
                containerColor = Fuchsia,
                contentColor = White
            ) {
                Text(text = "FAB", color = White)
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Green)
        ) {
            Text(
                text = "Content",
                color = Black,
                modifier = Modifier.padding(4.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Exercici23Preview() {
    AppTheme {
        Exercici23Screen()
    }
}
