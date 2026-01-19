package com.movie.ui.theme.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import java.net.URL
private val Outline = Color(0xFF272D38)
private val posterBg = Color(0xFF222734)
@Composable
fun Poster(posterURL: String){
    SubcomposeAsyncImage (
        model = posterURL,
        contentDescription = "Movie poster",
        modifier = Modifier
            .width(96.dp)
            .aspectRatio(2f / 3f)
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, Outline, RoundedCornerShape(12.dp))
            .background(posterBg, RoundedCornerShape(12.dp)),
        contentScale = ContentScale.Crop,
    )
}