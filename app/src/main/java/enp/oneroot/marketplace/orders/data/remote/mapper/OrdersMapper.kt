package enp.oneroot.marketplace.orders.data.remote.mapper

import enp.oneroot.marketplace.core.presentation.utils.getCropType
import enp.oneroot.marketplace.home.data.remote.mapper.toCoordinates
import enp.oneroot.marketplace.orders.data.remote.dto.PurchaseOrderDto
import enp.oneroot.marketplace.orders.domain.modal.PurchaseOrder

fun PurchaseOrderDto.toPurchaseOrder(): PurchaseOrder {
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

            specificationEn = specification_en,
            specificationKn = specification_kn,
            specificationTe = specification_te,
            termsAndConditionsEn = termsAndConditions_en,
            termsAndConditionsKn = termsAndConditions_kn,
            termsAndConditionsTe = termsAndConditions_te,
            expiresAt = expiresAt,
            createdAt = createdAt,
            updatedAt = updatedAt
        )
}