package enp.oneroot.marketplace.core.data.local.mapper

import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.data.local.entity.BuyerEntity
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.core.presentation.utils.getCropType

fun Buyer.toBuyerEntity(): BuyerEntity{
	return BuyerEntity(
		id = id!!,
		crops = getCropName(crops),
		district = district!!,
		isVerified = isVerified!!,
		language = language!!,
		mobileNumber = mobileNumber!!,
		name = name!!,
		pincode = pincode!!,
		taluk = taluk!!,
		village = village!!
	)
}

fun BuyerEntity.toBuyer(): Buyer{
	return Buyer(
		id = id,
		crops = getCropType(crops),
		district = district,
		isVerified = isVerified,
		language = language,
		mobileNumber = mobileNumber,
		name = name,
		pincode = pincode,
		taluk = taluk,
		village = village
	)
}