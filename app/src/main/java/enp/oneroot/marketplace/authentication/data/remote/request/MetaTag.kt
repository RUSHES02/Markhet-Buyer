package enp.oneroot.marketplace.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class MetaDataRequest(
	val meta: List<MetaTag<Double>> = emptyList()
)


@Serializable
data class MetaTag<T>(
	val key: String,
	val value: T,
)

