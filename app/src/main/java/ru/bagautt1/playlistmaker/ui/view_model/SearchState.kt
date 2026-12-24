package ru.bagautt1.playlistmaker.ui.view_model

import ru.bagautt1.playlistmaker.domain.model.Track

sealed class SearchState {
    data object Initial : SearchState()
    data object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class Fail(val reason: Reason) : SearchState()

    enum class Reason { NO_RESULTS, REQUEST_ERROR }
}
