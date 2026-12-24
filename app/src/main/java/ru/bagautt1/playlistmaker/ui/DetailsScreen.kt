package ru.bagautt1.playlistmaker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.bagautt1.playlistmaker.R
import ru.bagautt1.playlistmaker.domain.model.Track

@Composable
internal fun DetailsScreen(track: Track, onBack: () -> Unit) {
    val ink = colorResource(R.color.ink)
    SectionScreen(R.string.track_details, onBack) {
        Column(Modifier.verticalScroll(rememberScrollState()).padding(24.dp)) {
            Icon(
                Icons.Default.MusicNote, contentDescription = null,
                tint = colorResource(R.color.blue),
                modifier = Modifier.widthIn(max = 360.dp).fillMaxWidth().aspectRatio(1f)
                    .background(colorResource(R.color.search_background), RoundedCornerShape(16.dp))
                    .padding(48.dp)
            )
            Spacer(Modifier.height(24.dp))
            Text(track.trackName, color = ink, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Text(track.artistName, color = ink, fontSize = 16.sp)
            Spacer(Modifier.height(24.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(stringResource(R.string.track_duration), color = colorResource(R.color.search_hint))
                Text(track.trackTime, color = ink)
            }
        }
    }
}
