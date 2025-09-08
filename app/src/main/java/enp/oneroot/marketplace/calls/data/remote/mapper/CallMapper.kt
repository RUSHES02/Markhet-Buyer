package enp.oneroot.marketplace.calls.data.remote.mapper

import enp.oneroot.marketplace.calls.data.remote.dto.CallDto
import enp.oneroot.marketplace.calls.data.remote.dto.CallUserDto
import enp.oneroot.marketplace.calls.domain.modal.Call
import enp.oneroot.marketplace.calls.domain.modal.CallType
import enp.oneroot.marketplace.calls.domain.modal.Caller
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.utils.getCropType
import enp.oneroot.marketplace.home.data.remote.dto.BananaDto
import enp.oneroot.marketplace.home.data.remote.dto.DryCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.MazeDto
import enp.oneroot.marketplace.home.data.remote.dto.OtherCropDto
import enp.oneroot.marketplace.home.data.remote.dto.SunflowerDto
import enp.oneroot.marketplace.home.data.remote.dto.TenderCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.TurmericDto
import enp.oneroot.marketplace.home.data.remote.mapper.toBanana
import enp.oneroot.marketplace.home.data.remote.mapper.toCoordinates
import enp.oneroot.marketplace.home.data.remote.mapper.toDryCoconut
import enp.oneroot.marketplace.home.data.remote.mapper.toTenderCoconut
import enp.oneroot.marketplace.home.data.remote.mapper.toTurmeric
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import enp.oneroot.marketplace.home.domain.modal.Crop

fun CallDto.toCall(): Call<out Crop> {
	
	fun getCallType(): CallType {
		return if (to?.identity.equals("BUYER")){
			if (duration != null) CallType.RECEIVED
			else CallType.MISSED
		} else CallType.DIALED
	}
	
	fun getCropType(): CropTypes {
		return when(crop) {
			is BananaDto -> CropTypes.BANANA
			is DryCoconutDto -> CropTypes.DRY_COCONUT
			is TenderCoconutDto -> CropTypes.TENDER_COCONUT
			is TurmericDto -> CropTypes.TURMERIC
            is MazeDto -> CropTypes.MAIZE
            is SunflowerDto -> CropTypes.SUNFLOWER
			else -> CropTypes.OTHER
        }
	}
	
	fun getBuyer(): Caller {
		return if (to?.identity.equals("BUYER")) to!!.toCaller()
		else from!!.toCaller()
	}
	fun getFarmer(): Caller {
		return if (to?.identity.equals("BUYER")) from!!.toCaller()
		else to!!.toCaller()
	}
	
	return Call(
		farmer = getFarmer(),
		buyer = getBuyer(),
		cropId = crop?.id ?: "",
		cropType = getCropType(crop?.cropName ?: "Tender Coconut"),
		farmCoords = crop?.farm?.coordinates?.toCoordinates() ?: Coordinates(),
		answered = answered == true,
		callId = uuid,
		createdAt = createdAt,
		endStamp = endStamp,
		duration = duration,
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
			else -> null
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

