package com.example.markhetbuyerclient.core.domain.util

sealed interface CoinListEvent {
	data class Error(val error: NetworkError) : CoinListEvent
}