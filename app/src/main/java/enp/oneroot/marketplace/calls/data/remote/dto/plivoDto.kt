package enp.oneroot.marketplace.calls.data.remote.dto

data class plivoDto(
    val callStatus: String,
    val callType: String,
    val callUUID: String,
    val conferenceName: Any,
    val createdAt: String,
    val direction: String,
    val duration: Any,
    val endStamp: Any,
    val event: String,
    val hangupCause: Any,
    val hangupCauseName: Any,
    val hangupSource: Any,
    val id: String,
    val parentAuthId: String,
    val recordingUrl: String,
    val routeType: String,
    val startStamp: Any,
    val stirAttestation: String,
    val stirVerification: String,
    val updatedAt: String
)