package ru.bagautt1.playlistmaker.data.dto

data class TrackDto(
    val id: Int,
    val trackName: String,
    val artistName: String,
    val trackTimeMillis: Long
)
