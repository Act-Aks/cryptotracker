package com.aks.cryptotracker.crypto.data.networking

import com.aks.cryptotracker.core.data.networking.constructUrl
import com.aks.cryptotracker.core.data.networking.safeCall
import com.aks.cryptotracker.core.domain.util.NetworkError
import com.aks.cryptotracker.core.domain.util.Result
import com.aks.cryptotracker.core.domain.util.map
import com.aks.cryptotracker.crypto.data.mappers.toCoin
import com.aks.cryptotracker.crypto.data.mappers.toCoinPrice
import com.aks.cryptotracker.crypto.data.networking.dto.CoinHistoryResponseDto
import com.aks.cryptotracker.crypto.data.networking.dto.CoinsResponseDto
import com.aks.cryptotracker.crypto.domain.Coin
import com.aks.cryptotracker.crypto.domain.CoinDataSource
import com.aks.cryptotracker.crypto.domain.CoinPrice
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import java.time.ZoneId
import java.time.ZonedDateTime

class RemoteCoinDataSource(private val httpClient: HttpClient) : CoinDataSource {

    override suspend fun getCoins(): Result<List<Coin>, NetworkError> {
        return safeCall<CoinsResponseDto> {
            httpClient.get(
                urlString = constructUrl("/assets")
            )
        }.map { response ->
            response.data.map {
                it.toCoin()
            }
        }
    }

    override suspend fun getCoinHistory(
        coinId: String,
        start: ZonedDateTime,
        end: ZonedDateTime
    ): Result<List<CoinPrice>, NetworkError> {
        val startMillis = start
            .withZoneSameInstant(ZoneId.of("UTC"))
            .toInstant()
            .toEpochMilli()
        val endMillis = end
            .withZoneSameInstant(ZoneId.of("UTC"))
            .toInstant()
            .toEpochMilli()
        return safeCall<CoinHistoryResponseDto> {
            httpClient.get(
                urlString = constructUrl("/assets/${coinId}/history")
            ) {
                parameter("interval", "h6")
                parameter("start", startMillis)
                parameter("end", endMillis)
            }
        }.map { response ->
            response.data.map {
                it.toCoinPrice()
            }
        }
    }
}