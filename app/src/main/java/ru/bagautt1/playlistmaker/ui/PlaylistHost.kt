package ru.bagautt1.playlistmaker.ui

import android.app.Activity
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.google.gson.Gson
import ru.bagautt1.playlistmaker.R
import ru.bagautt1.playlistmaker.domain.model.Track
import ru.bagautt1.playlistmaker.ui.view_model.SearchViewModel

internal enum class Screen {
    MAIN, SEARCH, PLAYLISTS, FAVORITES, SETTINGS, DETAILS
}

@Composable
internal fun PlaylistHost(
    navController: NavHostController,
    gson: Gson,
    searchViewModel: SearchViewModel
) {
    val view = LocalView.current
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    SideEffect {
        val window = (view.context as? Activity)?.window ?: return@SideEffect
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars =
            currentRoute != null && currentRoute != Screen.MAIN.name
    }

    fun open(screen: Screen) {
        if (navController.currentDestination?.route == Screen.MAIN.name) {
            if (screen == Screen.SEARCH) searchViewModel.clearSearch()
            navController.navigate(screen.name) { launchSingleTop = true }
        }
    }

    fun back() {
        if (navController.previousBackStackEntry != null) {
            navController.popBackStack()
        }
    }

    NavHost(navController = navController, startDestination = Screen.MAIN.name) {
        composable(Screen.MAIN.name) { MainScreen(onSectionClick = ::open) }
        composable(Screen.SEARCH.name) {
            SearchScreen(
                searchViewModel = searchViewModel,
                onBack = ::back,
                navigateToDetailScreen = { track ->
                    val encoded = Uri.encode(gson.toJson(track))
                    navController.navigate("${Screen.DETAILS.name}/$encoded") {
                        launchSingleTop = true
                    }
                }
            )
        }
        composable("${Screen.DETAILS.name}/{trackJson}") { entry ->
            val json = requireNotNull(entry.arguments?.getString("trackJson"))
            val track = gson.fromJson(json, Track::class.java)
            DetailsScreen(track, onBack = ::back)
        }
        composable(Screen.SETTINGS.name) { SettingsScreen(onBack = ::back) }
        composable(Screen.PLAYLISTS.name) { SectionScreen(R.string.playlists, ::back) }
        composable(Screen.FAVORITES.name) { SectionScreen(R.string.favorites, ::back) }
    }
}
