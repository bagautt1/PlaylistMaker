package ru.bagautt1.playlistmaker.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.bagautt1.playlistmaker.R
import ru.bagautt1.playlistmaker.domain.model.Track
import ru.bagautt1.playlistmaker.ui.view_model.SearchState
import ru.bagautt1.playlistmaker.ui.view_model.SearchViewModel

@Composable
internal fun SearchScreen(
    searchViewModel: SearchViewModel,
    onBack: () -> Unit,
    navigateToDetailScreen: (Track) -> Unit
) {
    val state by searchViewModel.searchScreenState.collectAsStateWithLifecycle()
    val focus = LocalFocusManager.current
    var query by rememberSaveable { mutableStateOf("") }
    val hint = colorResource(R.color.search_hint)
    val style = TextStyle(fontSize = 16.sp, color = colorResource(R.color.ink))

    fun submit() {
        if (query.isNotBlank()) {
            focus.clearFocus()
            searchViewModel.searchTracks(query)
        }
    }

    fun edit(text: String) {
        query = text
        searchViewModel.clearSearch()
    }

    SectionScreen(R.string.search, onBack) {
        BasicTextField(
            value = query,
            onValueChange = ::edit,
            singleLine = true,
            textStyle = style,
            cursorBrush = SolidColor(colorResource(R.color.blue)),
            keyboardActions = KeyboardActions(onSearch = { submit() }),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            decorationBox = { input ->
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .background(colorResource(R.color.search_background), RoundedCornerShape(8.dp))
                        .heightIn(min = 40.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = ::submit, modifier = Modifier.size(44.dp)) {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = stringResource(R.string.run_search),
                            tint = hint,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Box(Modifier.weight(1f).padding(vertical = 8.dp)) {
                        if (query.isEmpty()) {
                            Text(stringResource(R.string.search), style = style, color = hint)
                        }
                        input()
                    }
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { edit("") }, modifier = Modifier.size(40.dp)) {
                            Icon(
                                Icons.Default.Clear,
                                contentDescription = stringResource(R.string.clear_query),
                                tint = hint,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        )
        SearchResults(state, navigateToDetailScreen, retry = ::submit)
    }
}

@Composable
private fun SearchResults(state: SearchState, onTrackClick: (Track) -> Unit, retry: () -> Unit) {
    when (state) {
        SearchState.Initial -> InformerState(R.string.enter_query)
        SearchState.Searching -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = colorResource(R.color.blue))
        }
        is SearchState.Success -> if (state.foundList.isEmpty()) {
            InformerState(R.string.no_tracks)
        } else {
            LazyColumn(Modifier.fillMaxSize()) {
                items(state.foundList, key = { it.id }) { track ->
                    TrackListItem(track) { onTrackClick(track) }
                    HorizontalDivider(thickness = 0.5.dp, color = colorResource(R.color.search_background))
                }
            }
        }
        SearchState.Fail -> InformerState(R.string.search_error, retry)
    }
}

@Composable
private fun InformerState(@StringRes message: Int, retry: (() -> Unit)? = null) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(message),
            fontSize = 18.sp,
            color = colorResource(if (retry == null) R.color.search_hint else R.color.error_text)
        )
        if (retry != null) {
            TextButton(onClick = retry) { Text(stringResource(R.string.retry)) }
        }
    }
}

@Composable
private fun TrackListItem(track: Track, onClick: () -> Unit) {
    val muted = colorResource(R.color.search_hint)
    Row(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painterResource(R.drawable.ic_music), contentDescription = null,
            modifier = Modifier.size(48.dp)
                .background(colorResource(R.color.search_background), RoundedCornerShape(6.dp))
                .padding(10.dp),
            tint = muted
        )
        Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
            Text(
                track.trackName, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = colorResource(R.color.ink),
                maxLines = 1, overflow = TextOverflow.Ellipsis
            )
            Text(
                track.artistName, fontSize = 12.sp, color = muted,
                maxLines = 1, overflow = TextOverflow.Ellipsis
            )
        }
        Text(track.trackTime, fontSize = 12.sp, color = muted)
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = muted)
    }
}
