package com.example.markhetbuyerclient.home.data.remote.mapper

import com.example.markhetbuyerclient.home.data.remote.dto.BananaDto
import com.example.markhetbuyerclient.home.data.remote.dto.CoordinatesDto
import com.example.markhetbuyerclient.home.data.remote.dto.CropDto
import com.example.markhetbuyerclient.home.data.remote.dto.DryCoconutDto
import com.example.markhetbuyerclient.home.data.remote.dto.FarmDto
import com.example.markhetbuyerclient.home.data.remote.dto.TenderCoconutDto
import com.example.markhetbuyerclient.home.data.remote.dto.TurmericDto
import com.example.markhetbuyerclient.home.domain.modal.Banana
import com.example.markhetbuyerclient.home.domain.modal.Coordinates
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.domain.modal.DryCoconut
import com.example.markhetbuyerclient.home.domain.modal.Farmer
import com.example.markhetbuyerclient.home.domain.modal.TenderCoconut
import com.example.markhetbuyerclient.home.domain.modal.Turmeric

fun TenderCoconutDto.toTenderCoconut(): TenderCoconut{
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
		variety = tenderCoconutVariety,
		farmer = farm.toFarmer(),
		infoTags = meta.map { it.value }
	)
}

fun DryCoconutDto.toDryCoconut(): DryCoconut {
	return DryCoconut(
		cropId = id,
		isReadyToHarvest = isHarvested,
		farmer = farm.toFarmer(),
		score = score,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		images = images,
		isHarvested = isHarvested == true,
		isOnTree = isOnTree == true,
		isVerified = isVerified == true,
		isWithHusk = isWithHusk == true,
		isWithSemiHusk = isWithSemiHusk == true,
		numberOfNutsAvailable = numberOfNutsAvailable,
		numberOfTrees = 0,
		readyToHarvestDate = readyToHarvestDate,
		infoTags = meta.map { it.value }
	)
}

fun BananaDto.toBanana(): Banana {
	return Banana(
		cropId = id,
		isReadyToHarvest = isReadyToHarvest == true,
		variety = bananaVariety,
		farmer = farm.toFarmer(),
		score = score,
		cutCount = cutCount,
		cutType = cutType,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		isVerified = isVerified,
		numberOfTrees = numberOfTrees,
		numberOfTreesRTH = numberOfTreesRTH,
		readyToHarvestDate = readyToHarvestDate,
		tarShape = tarShape,
		tarWeight = tarWeight,
		infoTags = meta.map { it.value }
	)
}

fun TurmericDto.toTurmeric(): Turmeric {
	fun getPolishType(): String{
		return if (isUnpolished == true) "Unpolished"
		else if (isSinglePolished == true) "Single Polished"
		else if (isDoublePolished == true) "Double Polished"
		else if (isRaw == true) "Raw"
		else ""
	}
	
	fun getTurmericType(): String{
		return if (isRegular == true) "Regular"
		else if (isIPM == true) "IPM"
		else if (isOrganic == true) "Organic"
		else ""
	}
	
	return Turmeric(
		cropId = id,
		farmer = farm.toFarmer(),
		variety = turmericVariety,
		isReadyToHarvest = isHarvested,
		score = score,
		bulbQuantity = bulbQuantity,
		fingerQuantity = fingerQuantity,
		totalQuantity = totalQuantity,
		images = images,
		polishType = getPolishType(),
		turmericType = getTurmericType(),
		region = region,
		isVerified = isVerified,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		readyToHarvestDate = readyToHarvestDate,
		infoTags = meta.map { it.value }
	)
}

fun FarmDto.toFarmer(): Farmer{
	return Farmer(
		farmId = id,
		coordinates = coordinates.toCoordinates(),
		village = village ?: "",
		taluk = taluk ?: "",
		district = district ?: "",
		pincode = user?.pincode ?: "",
		isFarmVerified = isVerified == true,
		farmerId = user?.id ?: "",
		isFarmerVerified = user?.isVerified == true,
		language = user?.language,
		farmerName = user?.name ?: "",
		preferredPaymentModes = user?.preferredPaymentModes ?: emptyList<String>(),
		knownLanguages = user?.knownLanguages ?: emptyList<String>(),
	)
}

fun CoordinatesDto.toCoordinates(): Coordinates{
	return Coordinates(
		latitude = coordinates[1],
		longitude = coordinates[0]
	)
}