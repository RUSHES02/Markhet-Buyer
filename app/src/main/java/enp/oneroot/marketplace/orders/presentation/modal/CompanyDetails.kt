package enp.oneroot.marketplace.orders.presentation.modal

data class CompanyDetails(
    val companyName: String,
    val companyLogo: String,
    val isActive: Boolean,
    val isVerified: Boolean = true,
    val distance: Double = 0.0,
    val location: String,
)
