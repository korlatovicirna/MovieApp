package com.movie.ui.theme.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import java.time.Year

private val TextSecondary = Color(0xFF9AA0A6)

@Composable
fun MovieYear(year: String){
    Text(
        text = "($year)",
        color = TextSecondary,
        fontSize = 13.sp
        )
}