package ru.bagautt1.playlistmaker.data

import ru.bagautt1.playlistmaker.data.dto.TrackDto

interface NetworkClient {
    suspend fun getTracks(): List<TrackDto>
}
