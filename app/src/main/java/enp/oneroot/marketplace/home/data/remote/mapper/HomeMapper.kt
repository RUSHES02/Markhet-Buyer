package enp.oneroot.marketplace.home.data.remote.mapper

import enp.oneroot.marketplace.home.data.remote.dto.BananaDto
import enp.oneroot.marketplace.home.data.remote.dto.CoordinatesDto
import enp.oneroot.marketplace.home.data.remote.dto.DryCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.FarmDto
import enp.oneroot.marketplace.home.data.remote.dto.MaizeDto
import enp.oneroot.marketplace.home.data.remote.dto.OtherCropDto
import enp.oneroot.marketplace.home.data.remote.dto.SunflowerDto
import enp.oneroot.marketplace.home.data.remote.dto.TenderCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.TurmericDto
import enp.oneroot.marketplace.home.domain.modal.Banana
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import enp.oneroot.marketplace.home.domain.modal.CropReportedType
import enp.oneroot.marketplace.home.domain.modal.DryCoconut
import enp.oneroot.marketplace.home.domain.modal.Farmer
import enp.oneroot.marketplace.home.domain.modal.Maize
import enp.oneroot.marketplace.home.domain.modal.OtherCrop
import enp.oneroot.marketplace.home.domain.modal.Sunflower
import enp.oneroot.marketplace.home.domain.modal.TenderCoconut
import enp.oneroot.marketplace.home.domain.modal.Turmeric

// Mapper functions for converting home module DTOs to domain models

fun TenderCoconutDto.toTenderCoconut(): TenderCoconut{
	return TenderCoconut(
        cropId = id,
        ageOfTree = ageOfTree,
        chutePercentage = chutePercentage,
        generalHarvestCycleInDays = generalHarvestCycleInDays,
        heightOfTree = heightOfTree,
        images = images ?: emptyList(),
        isReadyToHarvest = isReadyToHarvest == true,
        isVerified = this@toTenderCoconut.isVerified == true,
        lastHarvestDate = lastHarvestDate,
        nextHarvestDate = nextHarvestDate,
        numberOfNuts = numberOfNuts,
        numberOfTrees = numberOfTrees,
        nutsFromLastHarvest = nutsFromLastHarvest,
        score = score ?: 0,
        variety = tenderCoconutVariety ?: if (otherVarietySelected == true) otherVarietyName else null,
        farmer = farm.toFarmer(),
        infoTags = meta.map { it.value },
        isPremium = isPremium == true,
        measure = measure,
        price = price,
        quantity = quantity,
        cropCoordinates = cropCoordinates?.toCoordinates(),
        cropReportedType = when (cropStatus?.lowercase()) {
			"farmer reported" -> CropReportedType.FARMER_REPORTED
			"maybe ready" -> CropReportedType.MAYBE_READY
			"pakka ready" -> CropReportedType.PAKKA_READY
			else -> null
		},
        hasSpots = hasSpots,
        isImageVarified = isImageVarified == true,
		createdAt = createdAt,
    )
}

fun DryCoconutDto.toDryCoconut(): DryCoconut {
	return DryCoconut(
		cropId = id,
		isReadyToHarvest = isHarvested == true,
		farmer = farm.toFarmer(),
		score = score ?: 0,
		variety = dryCoconutVariety ?: if (otherVarietySelected == true) otherVarietyName else null,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		images = images ?: emptyList(),
		isImageVarified = isImageVarified == true,
		isHarvested = isHarvested == true,
		isOnTree = isOnTree == true,
		isVerified = isVerified == true,
		isWithHusk = isWithHusk == true,
		isWithSemiHusk = isWithSemiHusk == true,
		numberOfNutsAvailable = numberOfNutsAvailable,
		numberOfTrees = 0,
		nextHarvestDate = nextHarvestDate,
		infoTags = meta.map { it.value },
		isPremium = isPremium == true,
		measure = measure,
		price = price,
		quantity = quantity,
		cropCoordinates = cropCoordinates?.toCoordinates(),
		cropReportedType = when (cropStatus?.lowercase()) {
			"farmer reported" -> CropReportedType.FARMER_REPORTED
			"maybe ready" -> CropReportedType.MAYBE_READY
			"pakka ready" -> CropReportedType.PAKKA_READY
			else -> null
		},
		createdAt = createdAt,
	)
}

fun BananaDto.toBanana(): Banana {
	return Banana(
		cropId = id,
		isReadyToHarvest = isReadyToHarvest == true,
		variety = bananaVariety ?: if (otherVarietySelected == true) otherVarietyName else null,
		farmer = farm.toFarmer(),
		score = score ?: 0,
		cutCount = cutCount,
		cutType = cutType,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		isVerified = isVerified == true,
		numberOfTrees = numberOfTrees,
		numberOfTreesRTH = numberOfTreesRTH,
		tarShape = tarShape,
		tarWeight = tarWeight,
		infoTags = meta.map { it.value },
		isPremium = isPremium == true,
		measure = measure,
		price = price,
		quantity = quantity,
		cropCoordinates = cropCoordinates?.toCoordinates(),
		cropReportedType = when (cropStatus?.lowercase()) {
			"farmer reported" -> CropReportedType.FARMER_REPORTED
			"maybe ready" -> CropReportedType.MAYBE_READY
			"pakka ready" -> CropReportedType.PAKKA_READY
			else -> null
		},
		createdAt = createdAt,
		images = images ?: emptyList(),
		isImageVarified = isImageVarified == true,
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
		variety = turmericVariety ?: if (otherVarietySelected == true) otherVarietyName else null,
		isReadyToHarvest = isHarvested == true,
		score = score ?: 0,
		bulbQuantity = bulbQuantity,
		fingerQuantity = fingerQuantity,
		totalQuantity = totalQuantity,
		images = images?: emptyList(),
		isImageVarified = isImageVarified == true,
		polishType = getPolishType(),
		turmericType = getTurmericType(),
		region = region,
		isVerified = isVerified == true,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		infoTags = meta.map { it.value },
		isPremium = isPremium == true,
		measure = measure,
		price = price,
		quantity = quantity,
		cropCoordinates = cropCoordinates?.toCoordinates(),
		cropReportedType = when (cropStatus?.lowercase()) {
			"farmer reported" -> CropReportedType.FARMER_REPORTED
			"maybe ready" -> CropReportedType.MAYBE_READY
			"pakka ready" -> CropReportedType.PAKKA_READY
			else -> null
		},
		createdAt = createdAt,
	)
}

fun MaizeDto.toMaize(): Maize {
	return Maize(
        cropId = id,
        isReadyToHarvest = isReadyToHarvest == true,
        variety = maizeVariety ?: if (otherVarietySelected == true) otherVarietyName else null,
        farmer = farm.toFarmer(),
        score = score ?: 0,
        isPremium = isPremium == true,
        measure = measure,
        price = price,
        quantity = quantity,
        cropCoordinates = cropCoordinates?.toCoordinates(),
        cropReportedType = when (cropStatus?.lowercase()) {
			"farmer reported" -> CropReportedType.FARMER_REPORTED
			"maybe ready" -> CropReportedType.MAYBE_READY
			"pakka ready" -> CropReportedType.PAKKA_READY
            else -> null
        },
        createdAt = createdAt,
        isVerified = isVerified == true,
        images = images ?: emptyList(),
		isImageVarified = isImageVarified == true,
        infoTags = meta.map { it.value },
		willYouDryIt = willYouDryIt,
        moisturePercent = moisturePercent,
    )
}

fun SunflowerDto.toSunflower(): Sunflower {
	return Sunflower(
		cropId = id,
		isReadyToHarvest = isReadyToHarvest == true,
		variety = sunflowerVariety ?: if (otherVarietySelected == true) otherVarietyName else null,
		farmer = farm.toFarmer(),
		score = score ?: 0,
		isPremium = isPremium == true,
		measure = measure,
		price = price,
		quantity = quantity,
		cropCoordinates = cropCoordinates?.toCoordinates(),
		cropReportedType = when (cropStatus?.lowercase()) {
			"farmer reported" -> CropReportedType.FARMER_REPORTED
			"maybe ready" -> CropReportedType.MAYBE_READY
			"pakka ready" -> CropReportedType.PAKKA_READY
			else -> null
		},
		createdAt = createdAt,
		isVerified = isVerified == true,
		images = images ?: emptyList(),
		isImageVarified = isImageVarified == true,
		infoTags = meta.map { it.value },
	)
}

fun OtherCropDto.toOtherCrop(): OtherCrop {
	return OtherCrop(
		cropId = id,
		isReadyToHarvest = isReadyToHarvest == true,
		variety = null,
		farmer = farm.toFarmer(),
		score = score ?: 0,
		isPremium = isPremium == true,
		measure = measure,
		price = price,
		quantity = quantity,
		cropCoordinates = cropCoordinates?.toCoordinates(),
		cropReportedType = when (cropStatus?.lowercase()) {
			"farmer reported" -> CropReportedType.FARMER_REPORTED
			"maybe ready" -> CropReportedType.MAYBE_READY
			"pakka ready" -> CropReportedType.PAKKA_READY
			else -> null
		},
		createdAt = createdAt,
		isVerified = isVerified == true,
		images = images ?: emptyList(),
		isImageVarified = isImageVarified == true,
		infoTags = meta.map { it.value },
	)
}

fun FarmDto.toFarmer(): Farmer{
	return Farmer(
        farmId = id,
        coordinates = coordinates.toCoordinates(),
        actualCoordinates = actualCordinates?.toCoordinates(),
        village = village ?: "",
        taluk = taluk ?: "",
        district = district ?: "",
        pincode = user?.pincode ?: "",
        isFarmVerified = isVerified == true,
        farmerId = user?.id ?: "",
        isFarmerVerified = user?.isVerified == true,
        language = user?.language,
        farmerName = user?.name ?: "",
        preferredPaymentModes = user?.preferredPaymentModes ?: emptyList(),
        knownLanguages = user?.knownLanguages ?: emptyList())
}

fun CoordinatesDto.toCoordinates(): Coordinates{
	return Coordinates(
		latitude = coordinates[1],
		longitude = coordinates[0]
	)
}