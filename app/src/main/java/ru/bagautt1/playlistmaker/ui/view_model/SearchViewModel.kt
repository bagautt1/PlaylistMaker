package ru.bagautt1.playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.withContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.bagautt1.playlistmaker.domain.api.TracksRepository

class SearchViewModel(private val trackRepository: TracksRepository) : ViewModel() {
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()
    private var searchJob: Job? = null

    fun searchTracks(query: String) {
        if (query.isBlank()) return clearSearch()
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            _searchScreenState.value = SearchState.Searching
            try {
                val tracks = withContext(Dispatchers.IO) {
                    trackRepository.searchTracksContains(query)
                }
                _searchScreenState.value = SearchState.Success(tracks)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                ensureActive()
                _searchScreenState.value = SearchState.Fail
            }
        }
    }

    fun clearSearch() {
        searchJob?.cancel()
        _searchScreenState.value = SearchState.Initial
    }
}
