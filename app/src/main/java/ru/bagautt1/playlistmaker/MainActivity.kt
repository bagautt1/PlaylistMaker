package ru.bagautt1.playlistmaker

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT))
        setContent {
            MainScreen { section ->
                val destination = when (section) {
                    Section.SEARCH -> SearchActivity::class.java
                    Section.PLAYLISTS -> PlaylistsActivity::class.java
                    Section.FAVORITES -> FavoritesActivity::class.java
                    Section.SETTINGS -> SettingsActivity::class.java
                }
                startActivity(Intent(this, destination))
            }
        }
    }
}
