package ru.bagautt1.playlistmaker.data.network

import kotlinx.coroutines.delay
import ru.bagautt1.playlistmaker.data.Storage
import ru.bagautt1.playlistmaker.data.NetworkClient
import ru.bagautt1.playlistmaker.data.dto.TrackDto

// До подключения API эмулируем ответ сервера данными из задания.
class RetrofitNetworkClient(private val storage: Storage) : NetworkClient {
    override suspend fun getTracks(): List<TrackDto> {
        delay(3_000)
        return storage.tracks
    }
}
