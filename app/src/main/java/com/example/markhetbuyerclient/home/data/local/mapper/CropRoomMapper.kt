package com.example.markhetbuyerclient.home.data.local.mapper

import com.example.markhetbuyerclient.home.data.local.entity.CoordinatesEntity
import com.example.markhetbuyerclient.home.data.local.entity.FarmEntity
import com.example.markhetbuyerclient.home.data.local.entity.FarmerEntity
import com.example.markhetbuyerclient.home.data.local.entity.MetaTagsEntity
import com.example.markhetbuyerclient.home.data.local.entity.TenderCoconutEntity
import com.example.markhetbuyerclient.home.data.remote.dto.CoordinatesDto
import com.example.markhetbuyerclient.home.data.remote.dto.FarmDto
import com.example.markhetbuyerclient.home.data.remote.dto.FarmerDto
import com.example.markhetbuyerclient.home.data.remote.dto.MetaTagsDto
import com.example.markhetbuyerclient.home.data.remote.dto.TenderCoconutDto
import com.example.markhetbuyerclient.home.domain.modal.Coordinates
import com.example.markhetbuyerclient.home.domain.modal.Farmer
import com.example.markhetbuyerclient.home.domain.modal.TenderCoconut

fun TenderCoconutDto.toTenderCoconutEntity(): TenderCoconutEntity {
	return TenderCoconutEntity(
		id = id,
		farm = farm.toFarmEntity(),
		ageOfTree = ageOfTree,
		chutePercentage = chutePercentage,
		cropName = cropName,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		heightOfTree = heightOfTree,
		images = images,
		isOrganic = isOrganic,
		isReadyToHarvest = isReadyToHarvest,
		isVerified = isVerified,
		lastHarvestDate = lastHarvestDate,
		nextHarvestDate = nextHarvestDate,
		numberOfNuts = numberOfNuts,
		numberOfTrees = numberOfTrees,
		nutsFromLastHarvest = nutsFromLastHarvest,
		score = score,
		tenderCoconutVariety = tenderCoconutVariety,
		meta = meta?.map { it.value }
	)
}

fun FarmDto.toFarmEntity(): FarmEntity {
	return FarmEntity(
		farmId = id,
		coordinates = coordinates.toCoordinateEntity(),
		user = user.toFarmerEntity(),
		district = district,
		farmIsVerified = isVerified,
		lastWeatherUpdateAt = lastWeatherUpdateAt,
		taluk = taluk,
		village = village,
		weather = weather
	)
}

fun CoordinatesDto.toCoordinateEntity(): CoordinatesEntity{
	return CoordinatesEntity(
		type = type,
		latitude = coordinates[1],
		longitude = coordinates[0]
	)
}

fun FarmerDto.toFarmerEntity(): FarmerEntity{
	return FarmerEntity(
		farmerId = id,
		cropNames = cropNames?.get(0),
		dailyPrice = dailyPrice,
		deviceId = deviceId,
		farmerDistrict = district,
		fcmToken = fcmToken,
		identity = identity,
		farmerIsVerified = isVerified,
		language = language,
		mobileNumber = mobileNumber,
		name = name,
		pincode = pincode,
		farmerTaluk = taluk,
		farmerVillage = village
	)
}

fun MetaTagsDto.toMetaTagsEntity(): MetaTagsEntity{
	return MetaTagsEntity(
		key = key,
		value = value
	)
}



fun TenderCoconutEntity.toTenderCoconut(): TenderCoconut{
	return TenderCoconut(
		cropId = id,
		ageOfTree = ageOfTree,
		chutePercentage = chutePercentage,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		heightOfTree = heightOfTree,
		images = images,
		isReadyToHarvest = isReadyToHarvest == true,
		isCropVerified = isVerified == true,
		lastHarvestDate = lastHarvestDate,
		nextHarvestDate = nextHarvestDate,
		numberOfNuts = numberOfNuts,
		numberOfTrees = numberOfTrees,
		nutsFromLastHarvest = nutsFromLastHarvest,
		score = score,
		tenderCoconutVariety = tenderCoconutVariety,
		farmer = farm.toFarmer(),
		infoTags = meta
	)
}

fun FarmEntity.toFarmer(): Farmer{
	return Farmer(
		farmId = farmId,
		coordinates = coordinates.toCoordinates(),
		village = village ?: "",
		taluk = taluk ?: "",
		district = district ?: "",
		pincode = user.pincode ?: "",
		isFarmVerified = farmIsVerified == true,
		farmerId = user.farmerId,
		isFarmerVerified = user.farmerIsVerified == true,
		language = user.language,
		farmerName = user.name ?: ""
	)
}

fun CoordinatesEntity.toCoordinates(): Coordinates{
	return Coordinates(
		latitude = latitude,
		longitude = longitude
	)
}