package ru.bagautt1.playlistmaker

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState

internal enum class Screen {
    MAIN, SEARCH, PLAYLISTS, FAVORITES, SETTINGS
}

@Composable
internal fun PlaylistHost(navController: NavHostController) {
    val view = LocalView.current
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    SideEffect {
        val window = (view.context as? Activity)?.window ?: return@SideEffect
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars =
            currentRoute != null && currentRoute != Screen.MAIN.name
    }

    fun open(screen: Screen) {
        if (navController.currentDestination?.route == Screen.MAIN.name) {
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
        composable(Screen.SEARCH.name) { SearchScreen(onBack = ::back) }
        composable(Screen.SETTINGS.name) { SettingsScreen(onBack = ::back) }
        composable(Screen.PLAYLISTS.name) { SectionScreen(R.string.playlists, ::back) }
        composable(Screen.FAVORITES.name) { SectionScreen(R.string.favorites, ::back) }
    }
}
