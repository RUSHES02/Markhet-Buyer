package enp.oneroot.marketplace.authentication.presentation.state

import enp.oneroot.marketplace.authentication.domain.modal.Location

data class LocationState (
    val loading: Boolean = false,
    val success: Boolean = false,
    val data: Location? = null,
)