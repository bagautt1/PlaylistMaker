package ru.bagautt1.playlistmaker

import android.os.Looper
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test
import ru.bagautt1.playlistmaker.domain.api.TracksRepository
import ru.bagautt1.playlistmaker.domain.model.Track
import ru.bagautt1.playlistmaker.ui.SearchScreen
import ru.bagautt1.playlistmaker.ui.view_model.SearchViewModel
import java.io.IOException

class SearchErrorTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun failedRequestCanBeRetriedWithoutLosingQuery() {
        val repository = object : TracksRepository {
            var attempts = 0

            override suspend fun searchTracksContains(expression: String): List<Track> {
                check(Looper.myLooper() != Looper.getMainLooper())
                check(expression == "Girl")
                if (++attempts == 1) throw IOException()
                return listOf(Track(5, "Girl", "The Beatles", "02:18"))
            }
        }
        val model = SearchViewModel(repository)
        compose.setContent {
            SearchScreen(model, onBack = {}, navigateToDetailScreen = {})
        }
        compose.onNodeWithText("Введите строку для поиска").assertIsDisplayed()
        compose.onNode(hasSetTextAction()).performTextInput("Girl")
        compose.onNodeWithContentDescription("Найти треки").performClick()
        waitForText("Ошибка при поиске")
        compose.onNodeWithText("Повторить").performClick()
        waitForText("The Beatles")
        compose.onNodeWithText("02:18").assertIsDisplayed()
        compose.onNodeWithText("Ошибка при поиске").assertDoesNotExist()
        compose.onNodeWithContentDescription("Очистить запрос").performClick()
        compose.onNodeWithText("Введите строку для поиска").assertIsDisplayed()
    }

    private fun waitForText(text: String) {
        compose.waitUntil(timeoutMillis = 10_000) {
            compose.onAllNodesWithText(text).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText(text).assertIsDisplayed()
    }
}
