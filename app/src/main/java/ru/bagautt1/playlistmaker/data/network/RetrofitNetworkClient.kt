package ru.bagautt1.playlistmaker.data.network

import kotlinx.coroutines.delay
import ru.bagautt1.playlistmaker.data.NetworkClient
import ru.bagautt1.playlistmaker.data.dto.TrackDto

// До подключения API эмулируем ответ сервера данными из задания.
class RetrofitNetworkClient : NetworkClient {
    override suspend fun getTracks(): List<TrackDto> {
        delay(3_000)
        return listOf(
            TrackDto(1, "Yesterday (Remastered 2009)", "The Beatles", 125000L),
            TrackDto(2, "Here Comes The Sun (Remastered...)", "The Beatles", 187000L),
            TrackDto(3, "No Reply", "The Beatles", 152000L),
            TrackDto(4, "Let It Be", "The Beatles", 243000L),
            TrackDto(5, "Girl", "The Beatles", 138000L),
            TrackDto(6, "Michelle", "The Beatles", 167000L),
            TrackDto(7, "Eleanor Rigby", "The Beatles", 198000L),
            TrackDto(8, "Come Together", "The Beatles", 259000L)
        )
    }
}
