package enp.oneroot.marketplace.authentication.domain.modal

data class Location(
    val district: String,
    val pincode: String,
    val state: String,
    val taluk: String,
    val village: String
)
