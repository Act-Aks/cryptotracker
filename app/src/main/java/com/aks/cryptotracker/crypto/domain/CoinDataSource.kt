package com.aks.cryptotracker.crypto.domain

import com.aks.cryptotracker.core.domain.util.NetworkError
import com.aks.cryptotracker.core.domain.util.Result

interface CoinDataSource {
    suspend fun getCoins(): Result<List<Coin>, NetworkError>
}