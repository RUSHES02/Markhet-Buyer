package enp.oneroot.marketplace.core.data.local.mapper

import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.data.local.entity.BuyerEntity
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.core.presentation.utils.getCropType

// Mapper for the local room database

fun Buyer.toBuyerEntity(): BuyerEntity{
	return BuyerEntity(
		id = id ?: "",
		crops = crops.map { getCropName(it) },
		district = district ?: "",
		isVerified = isVerified == true,
		language = language ?: "",
		mobileNumber = mobileNumber ?: "",
		name = name ?: "",
		pincode = pincode ?: "",
		taluk = taluk ?: "",
		village = village ?: ""
	)
}

fun BuyerEntity.toBuyer(): Buyer{
	return Buyer(
		id = id,
		crops = crops.map { getCropType(it) },
		district = district,
		isVerified = isVerified == true,
		language = language,
		mobileNumber = mobileNumber,
		name = name,
		pincode = pincode,
		taluk = taluk,
		village = village
	)
}