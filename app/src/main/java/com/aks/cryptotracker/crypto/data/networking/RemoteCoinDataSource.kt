package com.aks.cryptotracker.crypto.data.networking

import com.aks.cryptotracker.core.data.networking.constructUrl
import com.aks.cryptotracker.core.data.networking.safeCall
import com.aks.cryptotracker.core.domain.util.NetworkError
import com.aks.cryptotracker.core.domain.util.Result
import com.aks.cryptotracker.core.domain.util.map
import com.aks.cryptotracker.crypto.data.mappers.toCoin
import com.aks.cryptotracker.crypto.data.networking.dto.CoinsResponseDto
import com.aks.cryptotracker.crypto.domain.Coin
import com.aks.cryptotracker.crypto.domain.CoinDataSource
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class RemoteCoinDataSource(private val httpClient: HttpClient) : CoinDataSource {

    override suspend fun getCoins(): Result<List<Coin>, NetworkError> {
        return safeCall<CoinsResponseDto> {
            httpClient.get(
                urlString = constructUrl("/assets")
            )
        }.map { response -> response.data.map { it.toCoin() } }
    }
}