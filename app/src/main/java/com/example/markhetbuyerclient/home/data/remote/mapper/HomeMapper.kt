package com.example.markhetbuyerclient.home.data.remote.mapper

import com.example.markhetbuyerclient.home.data.local.entity.CoordinatesEntity
import com.example.markhetbuyerclient.home.data.remote.dto.CoordinatesDto
import com.example.markhetbuyerclient.home.data.remote.dto.FarmDto
import com.example.markhetbuyerclient.home.data.remote.dto.TenderCoconutDto
import com.example.markhetbuyerclient.home.domain.modal.Coordinates
import com.example.markhetbuyerclient.home.domain.modal.Farmer
import com.example.markhetbuyerclient.home.domain.modal.TenderCoconut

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
		tenderCoconutVariety = tenderCoconutVariety,
		farmer = farm.toFarmer()
	)
}

fun FarmDto.toFarmer(): Farmer{
	return Farmer(
		farmId = id,
		coordinates = coordinates.toCoordinates(),
		village = village ?: "",
		taluk = taluk ?: "",
		district = district ?: "",
		pincode = user.pincode ?: "",
		isFarmVerified = isVerified == true,
		farmerId = user.id,
		isFarmerVerified = user.isVerified == true,
		language = user.language,
		farmerName = user.name ?: ""
	)
}

fun CoordinatesDto.toCoordinates(): Coordinates{
	return Coordinates(
		latitude = coordinates[0],
		longitude = coordinates[1]
	)
}