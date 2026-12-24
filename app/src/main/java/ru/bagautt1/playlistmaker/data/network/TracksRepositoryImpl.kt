package ru.bagautt1.playlistmaker.data.network

import ru.bagautt1.playlistmaker.data.NetworkClient
import ru.bagautt1.playlistmaker.domain.api.TracksRepository
import ru.bagautt1.playlistmaker.domain.model.Track
import java.util.Locale

class TracksRepositoryImpl(private val networkClient: NetworkClient) : TracksRepository {
    override suspend fun searchTracksContains(expression: String): List<Track> {
        val term = expression.trim()
        if (term.isEmpty()) return emptyList()
        return networkClient.getTracks()
            .filter { track ->
                track.trackName.contains(term, ignoreCase = true) ||
                    track.artistName.contains(term, ignoreCase = true)
            }
            .map { dto ->
                val seconds = dto.trackTimeMillis / 1000
                val time = "%02d:%02d".format(Locale.ROOT, seconds / 60, seconds % 60)
                Track(dto.id, dto.trackName, dto.artistName, time)
            }
    }
}
