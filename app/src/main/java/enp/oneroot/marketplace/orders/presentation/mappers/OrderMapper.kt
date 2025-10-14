package enp.oneroot.marketplace.orders.presentation.mappers

import enp.oneroot.marketplace.orders.domain.modal.PurchaseOrder
import enp.oneroot.marketplace.orders.presentation.modal.CompanyDetails
import enp.oneroot.marketplace.orders.presentation.modal.OrdersOverview

fun PurchaseOrder.toOrdersOverview(userId: String): OrdersOverview {
    fun getInfoList(): List<String> {
        val infoList = mutableListOf<String>()
        cropVariety?.let { infoList.add(it) }
        quality?.let { infoList.add(it) }
        return infoList
    }

    return OrdersOverview(
        id = id,
        cropType = cropType,
        companyDetails = this.toCompanyDetails(),
        measure = measure,
        minQuantity = minQuantity,
        unit = unit,
        moisturePercent = moisturePercent,
        infoList = getInfoList(),
        priceMeasure = priceMeasure,
        priceRate = priceRate,
        expiresAt = expiresAt,
        markedInterested = interestedList.contains(userId)
    )
}

fun PurchaseOrder.toCompanyDetails(): CompanyDetails {
    return CompanyDetails(
        companyName = companyName,
        companyLogo = companyLogo,
        isActive = isActive,
        location = "${village}, ${taluk}, $district",
        distance = distance
    )
}