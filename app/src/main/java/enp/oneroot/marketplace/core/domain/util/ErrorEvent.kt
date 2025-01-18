package enp.oneroot.marketplace.core.domain.util

sealed interface ErrorEvent {
	data class Error(val error: NetworkError) : ErrorEvent
}