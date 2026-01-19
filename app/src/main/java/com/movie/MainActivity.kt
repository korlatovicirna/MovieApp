package com.movie

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.movie.ui.theme.screen.HomeScreen
import com.movie.ui.theme.MovieTheme
import com.movie.ui.theme.screen.DetailsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovieTheme {
                HomeScreen()
                //DetailsScreen()
            }
        }
    }
}
