package enp.oneroot.marketplace.authentication.presentation.state


data class LocationListState (
    val loading: Boolean = false,
    val success: Boolean = false,
    val data: List<String> = emptyList(),
)