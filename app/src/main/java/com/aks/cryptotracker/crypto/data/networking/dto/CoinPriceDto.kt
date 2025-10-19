package com.aks.cryptotracker.crypto.data.networking.dto

import kotlinx.serialization.Serializable

@Serializable
data class CoinPriceDto(
    val circulatingSupply: Int,
    val priceUsd: Double,
    val time: Long,
    val date: String,
)