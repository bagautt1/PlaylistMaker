package ru.bagautt1.playlistmaker.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.bagautt1.playlistmaker.R

@Composable
internal fun SettingsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val error = stringResource(R.string.no_handler)
    SettingsContent(onBack) { intent ->
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, error, Toast.LENGTH_SHORT).show()
        }
    }
}

@Composable
internal fun SettingsContent(onBack: () -> Unit, launch: (Intent) -> Unit) {
    val shareTitle = stringResource(R.string.share_app)
    val message = stringResource(R.string.share_message)
    val recipient = stringResource(R.string.developer_email)
    val subject = stringResource(R.string.email_subject)
    val body = stringResource(R.string.email_body)
    val offer = stringResource(R.string.offer_url)

    SectionScreen(R.string.settings, onBack) {
        Column(Modifier.verticalScroll(rememberScrollState()).padding(top = 16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().heightIn(min = 60.dp).padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    stringResource(R.string.dark_theme),
                    modifier = Modifier.weight(1f),
                    fontSize = 16.sp,
                    color = colorResource(R.color.ink)
                )
                Switch(checked = false, onCheckedChange = null, enabled = false)
            }
            SettingsAction(shareTitle, Icons.Default.Share) {
                val send = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, message)
                }
                launch(Intent.createChooser(send, shareTitle))
            }
            SettingsAction(stringResource(R.string.write_developers), Icons.Outlined.SupportAgent) {
                val mail = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:$recipient?subject=${Uri.encode(subject)}&body=${Uri.encode(body)}")
                    putExtra(Intent.EXTRA_EMAIL, arrayOf(recipient))
                    putExtra(Intent.EXTRA_SUBJECT, subject)
                    putExtra(Intent.EXTRA_TEXT, body)
                }
                launch(mail)
            }
            SettingsAction(stringResource(R.string.user_agreement), Icons.AutoMirrored.Filled.ArrowForward) {
                launch(Intent(Intent.ACTION_VIEW, Uri.parse(offer)))
            }
        }
    }
}

@Composable
private fun SettingsAction(label: String, icon: ImageVector, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .heightIn(min = 60.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            modifier = Modifier.weight(1f).padding(end = 12.dp),
            fontSize = 16.sp,
            color = colorResource(R.color.ink)
        )
        Icon(icon, contentDescription = null, tint = colorResource(R.color.arrow))
    }
}
