package com.movie.ui.theme.screen

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import coil.compose.AsyncImage
import org.jetbrains.annotations.Async

private val CardBg = Color(0xFF151922)
private val TextPrimary = Color(0xFFE8EAED)
private val TextSecondary = Color(0xFF9AA0A6)
private val TextBlack = Color(0xFF000000)
private val Accent = Color(0xFFFFB800)


@Composable
fun DetailsScreen(title: String, poster: String, year: String, imdbId: String) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Column (
        modifier = Modifier.fillMaxSize()
            .background(CardBg)
            .verticalScroll(scrollState)
    ) {
        AsyncImage (
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(2f/3f),
            model = poster,
            contentDescription = "movie poster",
            contentScale = ContentScale.Fit
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Text(
                text = title,
                color = TextPrimary,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = year,
                color = TextSecondary,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .background(color = Accent, shape = RoundedCornerShape(10.dp))
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "6.7",
                    color = TextBlack,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "After being bitten by a genetically-modified spider, a shy teenager gains spider-like abilities that he uses to fight injustice as a masked superhero and face a vengeful enemy.",
                color = TextPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )

            Text(
                modifier = Modifier.clickable() {
                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        "https://www.imdb.com/title/${imdbId}".toUri()
                    )
                    context.startActivity(intent)
                },
                text = "$title - IMDB",
                color = Accent,
                fontSize = 16.sp,
            )
        }

    }
}