package ru.bagautt1.playlistmaker.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.bagautt1.playlistmaker.R

@Composable
internal fun SectionScreen(
    @StringRes title: Int,
    onBack: () -> Unit,
    content: @Composable () -> Unit = {}
) {
    val ink = colorResource(R.color.ink)
    Column(Modifier.fillMaxSize().background(Color.White).safeDrawingPadding()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.back),
                    tint = ink
                )
            }
            Text(
                text = stringResource(title),
                modifier = Modifier.padding(horizontal = 8.dp).semantics { heading() },
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium,
                color = ink
            )
        }
        content()
    }
}
