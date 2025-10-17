package com.aks.cryptotracker.di

import com.aks.cryptotracker.BuildConfig
import com.aks.cryptotracker.core.data.networking.HttpClientFactory
import com.aks.cryptotracker.crypto.data.networking.RemoteCoinDataSource
import com.aks.cryptotracker.crypto.domain.CoinDataSource
import com.aks.cryptotracker.crypto.presentation.coin_list.CoinListViewModel
import io.ktor.client.engine.cio.CIO
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module


val appModule = module {
    single { BuildConfig.API_TOKEN }
    single { HttpClientFactory.create(CIO.create(), get<String>()) }
    singleOf(::RemoteCoinDataSource).bind<CoinDataSource>()

    viewModelOf(::CoinListViewModel)
}