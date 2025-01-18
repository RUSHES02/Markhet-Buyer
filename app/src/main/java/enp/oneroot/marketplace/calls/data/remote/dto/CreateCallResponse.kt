package enp.oneroot.marketplace.calls.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreateCallResponse(
	val status: Int,
	val message: String,
	val data: CallDto
)
