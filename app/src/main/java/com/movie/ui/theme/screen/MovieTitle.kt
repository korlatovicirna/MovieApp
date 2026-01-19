package com.movie.ui.theme.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow

private val TextPrimary = Color(0xFFE8EAED)

@Composable
fun MovieTitle (title: String){
    Text(text = title,
        color = TextPrimary,
        fontWeight = FontWeight.SemiBold,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
        )
}