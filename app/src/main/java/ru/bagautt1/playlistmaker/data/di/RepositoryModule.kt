package ru.bagautt1.playlistmaker.data.di

import org.koin.dsl.module
import ru.bagautt1.playlistmaker.data.Storage
import ru.bagautt1.playlistmaker.data.NetworkClient
import ru.bagautt1.playlistmaker.data.network.RetrofitNetworkClient
import ru.bagautt1.playlistmaker.data.network.TracksRepositoryImpl
import ru.bagautt1.playlistmaker.domain.api.TracksRepository

val repositoryModule = module {
    single { Storage() }
    factory<NetworkClient> { RetrofitNetworkClient(get()) }
    factory<TracksRepository> { TracksRepositoryImpl(get()) }
}
