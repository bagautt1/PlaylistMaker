package ru.bagautt1.playlistmaker.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.bagautt1.playlistmaker.R

private enum class Section(val screen: Screen, @param:StringRes val title: Int, val icon: ImageVector) {
    SEARCH(Screen.SEARCH, R.string.search, Icons.Default.Search),
    PLAYLISTS(Screen.PLAYLISTS, R.string.playlists, Icons.Default.LibraryMusic),
    FAVORITES(Screen.FAVORITES, R.string.favorites, Icons.Outlined.FavoriteBorder),
    SETTINGS(Screen.SETTINGS, R.string.settings, Icons.Default.Settings)
}

@Composable
internal fun MainScreen(onSectionClick: (Screen) -> Unit) {
    Column(
        Modifier.fillMaxSize()
            .background(colorResource(R.color.blue))
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top))
    ) {
        Text(
            text = stringResource(R.string.app_name),
            color = Color.White,
            fontWeight = FontWeight.Medium,
            fontSize = 22.sp,
            lineHeight = 26.sp,
            modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))
                .padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 28.dp)
        )
        Column(
            Modifier.fillMaxSize()
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .background(Color.White)
                .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom))
                .verticalScroll(rememberScrollState())
                .padding(top = 8.dp)
        ) {
            Section.entries.forEach { section ->
                MenuRow(section) { onSectionClick(section.screen) }
            }
        }
    }
}

@Composable
private fun MenuRow(section: Section, onClick: () -> Unit) {
    val ink = colorResource(R.color.ink)
    Row(
        modifier = Modifier.fillMaxWidth()
            .heightIn(min = 66.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 28.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(section.icon, contentDescription = null, modifier = Modifier.size(24.dp), tint = ink)
        Text(
            text = stringResource(section.title),
            modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
            color = ink,
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium,
            lineHeight = 26.sp
        )
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = colorResource(R.color.arrow)
        )
    }
}

@Preview(widthDp = 360, heightDp = 800)
@Composable
private fun MainScreenPreview() {
    MainScreen {}
}
