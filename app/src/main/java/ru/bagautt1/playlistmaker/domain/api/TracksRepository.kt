package ru.bagautt1.playlistmaker.domain.api

import ru.bagautt1.playlistmaker.domain.model.Track

interface TracksRepository {
    suspend fun searchTracksContains(expression: String): List<Track>
}
