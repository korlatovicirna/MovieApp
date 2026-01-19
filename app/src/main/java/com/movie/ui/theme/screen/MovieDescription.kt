package com.movie.ui.theme.screen

import android.app.wallpaper.WallpaperDescription
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp

private val TextSecondary = Color(0xFF9AA0A6)

@Composable
fun MovieDescription (description: String){
    Text(
        text = description,
        color = TextSecondary,
        fontSize = 12.sp,
        lineHeight = 17.sp,
        maxLines = 3,
        overflow = TextOverflow.Ellipsis
    )
}