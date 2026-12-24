package ru.bagautt1.playlistmaker

import android.content.Intent
import ru.bagautt1.playlistmaker.ui.SettingsContent
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.core.content.IntentCompat
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class SettingsActionsTest {
    @get:Rule
    val compose = createComposeRule()

    private fun click(label: String): Intent {
        var captured: Intent? = null
        compose.setContent {
            SettingsContent(onBack = {}, launch = { captured = it })
        }
        compose.onNodeWithText(label).performScrollTo().performClick()
        return compose.runOnIdle { checkNotNull(captured) }
    }

    @Test
    fun shareOpensTextChooser() {
        val chooser = click("Поделиться приложением")
        assertEquals(Intent.ACTION_CHOOSER, chooser.action)
        val send = checkNotNull(IntentCompat.getParcelableExtra(chooser, Intent.EXTRA_INTENT, Intent::class.java))
        assertEquals(Intent.ACTION_SEND, send.action)
        assertEquals("text/plain", send.type)
        assertEquals("Попробуй Playlist Maker! Найди любимые треки по названию или исполнителю.", send.getStringExtra(Intent.EXTRA_TEXT))
    }

    @Test
    fun emailHasRecipientSubjectAndBody() {
        val mail = click("Написать разработчикам")
        assertEquals(Intent.ACTION_SENDTO, mail.action)
        assertEquals("mailto", mail.scheme)
        assertEquals("bagaauttdinova@mail.ru", mail.getStringArrayExtra(Intent.EXTRA_EMAIL)?.single())
        assertEquals(
            "Сообщение разработчикам и разработчицам приложения Playlist Maker",
            mail.getStringExtra(Intent.EXTRA_SUBJECT)
        )
        assertEquals(
            "Спасибо разработчикам и разработчицам за крутое приложение!",
            mail.getStringExtra(Intent.EXTRA_TEXT)
        )
    }

    @Test
    fun openPracticumOffer() {
        val intent = click("Пользовательское соглашение")
        assertEquals(Intent.ACTION_VIEW, intent.action)
        assertEquals("https://yandex.ru/legal/practicum_offer/ru/", intent.dataString)
    }
}
