package ru.bagautt1.playlistmaker

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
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

    @Test
    fun typeAndClearQuery() {
        compose.onNodeWithText("Поиск").performScrollTo().performClick()
        waitForScreen(hasSetTextAction())
        val field = compose.onNode(hasSetTextAction())
        compose.onAllNodesWithText("Поиск", useUnmergedTree = true).assertCountEquals(2)
        compose.onNodeWithContentDescription("Очистить запрос").assertDoesNotExist()
        field.performTextInput("Земфира")
        field.assertTextContains("Земфира")
        compose.onNodeWithContentDescription("Очистить запрос").performClick()
        compose.onAllNodesWithText("Поиск", useUnmergedTree = true).assertCountEquals(2)
        field.assert(SemanticsMatcher.expectValue(
            SemanticsProperties.EditableText, androidx.compose.ui.text.AnnotatedString("")
        ))
        compose.onNodeWithContentDescription("Очистить запрос").assertDoesNotExist()
    }

    private fun waitForScreen(marker: SemanticsMatcher) {
        compose.waitUntil(timeoutMillis = 10_000) {
            compose.onAllNodes(marker)
                .fetchSemanticsNodes(atLeastOneRootRequired = false)
                .isNotEmpty()
        }
    }

    private fun checkNavigation(title: String) {
        waitForScreen(hasText("Playlist maker"))
        compose.onNodeWithText("Playlist maker").assertIsDisplayed()
        compose.onNodeWithText(title).performScrollTo().performClick()
        waitForScreen(hasContentDescription("Назад"))
        compose.onNodeWithContentDescription("Назад").assertIsDisplayed()
        compose.onNode(hasText(title) and SemanticsMatcher.keyIsDefined(SemanticsProperties.Heading)).assertIsDisplayed()
        compose.onNodeWithContentDescription("Назад").performClick()
        waitForScreen(hasText("Playlist maker"))
        compose.onNodeWithText("Playlist maker").assertIsDisplayed()
    }
}
