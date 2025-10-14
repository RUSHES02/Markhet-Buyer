package enp.oneroot.marketplace.orders.data.remote.mapper

import android.util.Log
import enp.oneroot.marketplace.core.presentation.utils.getCropType
import enp.oneroot.marketplace.home.data.remote.mapper.toCoordinates
import enp.oneroot.marketplace.orders.data.remote.dto.PurchaseOrderDto
import enp.oneroot.marketplace.orders.domain.modal.PurchaseOrder

fun PurchaseOrderDto.toPurchaseOrder(): PurchaseOrder {
    Log.d("OrdersOverview", "OrdersOverview: ${companyName} || ${interests}")

    return PurchaseOrder(
        id = id,
        companyName = companyName,
        companyLogo = company_logo,
        isActive = isActive,
        coordinates = coordinates.toCoordinates(),

        cropType = getCropType(cropName),
        cropVariety = cropVariety,

        village = village,
        district = district,
        taluk = taluk,

        measure = measure,
        minQuantity = minQuantity,
        moisturePercent = moisturePercent,
        unit = unit,
        priceMeasure = price_measure,
        priceRate = price_rate,
        quality = quality,

        specificationEn = specification_en?.takeIf { it.isNotBlank() },

        specificationKn = specification_kn?.takeIf { it.isNotBlank() },
        specificationTe = specification_te?.takeIf { it.isNotBlank() },
        termsAndConditionsEn = termsAndConditions_en?.takeIf { it.isNotBlank() },
        termsAndConditionsKn = termsAndConditions_kn?.takeIf { it.isNotBlank() },
        termsAndConditionsTe = termsAndConditions_te?.takeIf { it.isNotBlank() },
        expiresAt = expiresAt,
        createdAt = createdAt,
        updatedAt = updatedAt,

        interestedList = interests?.map { it.user?.id ?: "" } ?: emptyList()
    )
}