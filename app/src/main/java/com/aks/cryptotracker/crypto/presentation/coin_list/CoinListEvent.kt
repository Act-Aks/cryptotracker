package com.aks.cryptotracker.crypto.presentation.coin_list

import com.aks.cryptotracker.core.domain.util.NetworkError

sealed interface CoinListEvent {
    data class Error(val error: NetworkError) : CoinListEvent
}