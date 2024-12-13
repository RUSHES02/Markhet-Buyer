package com.example.markhetbuyerclient.home.data.local.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tenderCoconut")
data class TenderCoconutEntity(
	@PrimaryKey(autoGenerate = true)
	override val serial: Int = 0,
	 val id: String,
	@Embedded val farm: FarmEntity,
	val ageOfTree: Int? = null,
	val chutePercentage: Int? = null,
	val cropName: String,
	val generalHarvestCycleInDays: Int? = null,
	val heightOfTree: Int? = null,
	val images: List<String> = emptyList<String>(),
	val isOrganic: Boolean? = null,
	val isReadyToHarvest: Boolean? = false,
	val isVerified: Boolean? = null,
	val lastHarvestDate: String? = null,
	val nextHarvestDate: String? = null,
	val numberOfNuts: Int? = null,
	val numberOfTrees: Int? = null,
	val nutsFromLastHarvest: Int? = null,
	val score: Int,
	val tenderCoconutVariety: String? = null,
	val meta: List<String>? = null
): CropEntity()
