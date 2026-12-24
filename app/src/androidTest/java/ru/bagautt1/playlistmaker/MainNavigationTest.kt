package ru.bagautt1.playlistmaker

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import org.junit.Rule
import org.junit.Test

class MainNavigationTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun openSearchAndReturn() = checkNavigation("Поиск")

    @Test
    fun openSettingsAndReturn() = checkNavigation("Настройки")

    @Test
    fun openPlaylistsAndReturn() = checkNavigation("Плейлисты")

    @Test
    fun openFavoritesAndReturn() = checkNavigation("Избранное")

    private fun checkNavigation(title: String) {
        compose.onNodeWithText("Playlist maker").assertIsDisplayed()
        compose.onNodeWithText(title).performScrollTo().performClick()
        compose.onNodeWithContentDescription("Назад").assertIsDisplayed()
        compose.onNodeWithText(title).assertIsDisplayed()
        compose.onNodeWithContentDescription("Назад").performClick()
        compose.onNodeWithText("Playlist maker").assertIsDisplayed()
    }
}
