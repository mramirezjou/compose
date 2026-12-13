package cat.dam.andy.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import cat.dam.andy.app.ui.theme.AppTheme
import cat.dam.andy.app.ui.theme.Navy
import cat.dam.andy.app.ui.theme.Red
import cat.dam.andy.app.ui.theme.White

private val calculatorRows = listOf(
    listOf("7", "8", "9", "÷"),
    listOf("4", "5", "6", "×"),
    listOf("1", "2", "3", "-"),
    listOf(".", "0", "=", "+")
)

/**
 * Exercici 6: Calculadora.
 * Quadrícula responsiva de 4 files x 4 columnes amb pesos iguals (weight = 1f).
 * Les 3 primeres columnes tenen fons Navy i la 4a columna (operadors) té fons Red.
 */
@Composable
fun Exercici6Screen() {
    Column(modifier = Modifier.fillMaxSize()) {
        calculatorRows.forEach { rowItems ->
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                rowItems.forEachIndexed { colIndex, label ->
                    val backgroundColor = if (colIndex == rowItems.lastIndex) Red else Navy
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(backgroundColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            color = White,
                            fontSize = 24.sp
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Vertical")
@Preview(showBackground = true, widthDp = 640, heightDp = 360, name = "Horitzontal")
@Composable
fun Exercici6Preview() {
    AppTheme {
        Exercici6Screen()
    }
}
