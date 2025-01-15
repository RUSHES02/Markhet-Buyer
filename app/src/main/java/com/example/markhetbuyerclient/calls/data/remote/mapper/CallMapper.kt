package com.example.markhetbuyerclient.calls.data.remote.mapper

import com.example.markhetbuyerclient.calls.data.remote.dto.CallDto
import com.example.markhetbuyerclient.calls.data.remote.dto.CallUserDto
import com.example.markhetbuyerclient.calls.domain.modal.Call
import com.example.markhetbuyerclient.calls.domain.modal.CallType
import com.example.markhetbuyerclient.calls.domain.modal.Caller
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.home.data.remote.dto.BananaDto
import com.example.markhetbuyerclient.home.data.remote.dto.DryCoconutDto
import com.example.markhetbuyerclient.home.data.remote.dto.TenderCoconutDto
import com.example.markhetbuyerclient.home.data.remote.dto.TurmericDto
import com.example.markhetbuyerclient.home.data.remote.mapper.toBanana
import com.example.markhetbuyerclient.home.data.remote.mapper.toCoordinates
import com.example.markhetbuyerclient.home.data.remote.mapper.toDryCoconut
import com.example.markhetbuyerclient.home.data.remote.mapper.toTenderCoconut
import com.example.markhetbuyerclient.home.data.remote.mapper.toTurmeric
import com.example.markhetbuyerclient.home.domain.modal.Crop

fun CallDto.toCall(): Call<out Crop> {
	
	fun getCallType(): CallType {
		return if(answered == true){
			if (to?.identity.equals("BUYER")) CallType.DIALED
			else CallType.RECEIVED
		}else CallType.MISSED
	}
	
	fun getCropType(): CropTypes {
		return when(crop) {
			is BananaDto -> CropTypes.BANANA
			is DryCoconutDto -> CropTypes.DRY_COCONUT
			is TenderCoconutDto -> CropTypes.TENDER_COCONUT
			is TurmericDto -> CropTypes.TURMERIC
			null -> CropTypes.TENDER_COCONUT
		}
	}
	return Call(
		from = from!!.toCaller(),
		to = to!!.toCaller(),
		cropId = crop!!.id,
		cropType = getCropType(),
		farmCoords = crop.farm!!.coordinates.toCoordinates(),
		answered = answered == true,
		callId = callId,
		createdAt = createdAt,
		endStamp = endStamp,
		id = id,
		callType = getCallType(),
		crop = when(crop){
			is TenderCoconutDto -> {
				crop.toTenderCoconut()
			}
			is DryCoconutDto -> {
				crop.toDryCoconut()
			}
			
			is TurmericDto -> {
				crop.toTurmeric()
			}
			is BananaDto -> {
				crop.toBanana()
			}
		}
	)
}

fun CallUserDto.toCaller(): Caller {
	return Caller(
		createdAt = createdAt ?: "",
		dailyPrices = dailyPrices,
		id = id ?: "",
		identity = identity ?: "",
		name = name,
		village = village ?: ""
	)
}

