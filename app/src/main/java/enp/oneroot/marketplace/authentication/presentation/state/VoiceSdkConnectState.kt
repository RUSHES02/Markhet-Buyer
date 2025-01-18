package enp.oneroot.marketplace.authentication.presentation.state

data class VoiceSdkConnectState(
	val name: String = "",
	val isConnected: Boolean = false,
	val errorMessage: String? = null,
)
