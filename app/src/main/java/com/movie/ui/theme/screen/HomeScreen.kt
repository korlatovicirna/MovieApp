package com.movie.ui.theme.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.movie.data.MovieDto
import com.movie.data.OmdbClient
import kotlinx.coroutines.launch

private val ScreenBg = Color(0xFF2C2F33)
private val TextPrimary = Color(0xFFE8EAED)
private val TextSecondary = Color(0xFF9AA0A6)
private val InputBg = Color(0xFF11151D)
private val Outline = Color(0xFF272D38)
private val Accent = Color(0xFFFFB800)
private val TextBlack = Color(0xFF000000)


@Composable
fun HomeScreen(){
    var query by remember { mutableStateOf("") }
    var movies by remember { mutableStateOf<List<MovieDto>>(emptyList()) }
    val apiKey = "9f3c514b"
    val scope = rememberCoroutineScope()

    fun onSearchClick(){
        val trimed = query.trim()
        if (trimed.length<4){
            return
        }

        scope.launch {
            try {
                val response = OmdbClient.api.searchMovies(apiKey = apiKey, title = trimed)
                movies =  if (response.Response == "True"){
                    response.Search.orEmpty()
                } else {
                    emptyList()
                }
            } catch (e: Exception){
                movies = emptyList()
            }
        }

    }

    movies = listOf(
        MovieDto(
            Title = "Spiderman",
            Year = "2002",
            imdbID = "213213dsa",
            Poster = "https://m.media-amazon.com/images/M/MV5BZWM0OWVmNTEtNWVkOS00MzgyLTkyMzgtMmE2ZTZiNjY4MmFiXkEyXkFqcGc@._V1_.jpg",
            Type = "movie"
        )
    )

    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScreenBg)
        .padding(start = 16.dp, end = 16.dp, top = 60.dp, bottom = 16.dp)
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = InputBg)
        ) {
            Column(modifier = Modifier.padding(all = 12.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    singleLine = true,
                    placeholder = {
                        Text(
                            text = "Search movies",
                            color = TextSecondary
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(focusedTextColor = TextPrimary)

                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {onSearchClick()},
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    enabled = query.trim().length > 3,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Accent,
                        contentColor = TextBlack,
                        disabledContainerColor = Outline,
                        disabledContentColor = TextSecondary
                    )
                ) {
                    Text(text = "Search", fontWeight = FontWeight.Bold)
                }

            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(movies) { movie ->
                MovieCard(poster = movie.Poster, title = movie.Title, year = movie.Year)
            }

        }
    }
}
