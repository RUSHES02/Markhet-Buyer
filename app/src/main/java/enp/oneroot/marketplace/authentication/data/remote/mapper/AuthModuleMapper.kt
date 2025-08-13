package enp.oneroot.marketplace.authentication.data.remote.mapper

import enp.oneroot.marketplace.authentication.data.remote.dto.AuthenticateDto
import enp.oneroot.marketplace.authentication.data.remote.dto.BuyerDto
import enp.oneroot.marketplace.authentication.data.remote.dto.GetCoordinatesDto
import enp.oneroot.marketplace.authentication.data.remote.dto.PinCodeResponseDto
import enp.oneroot.marketplace.authentication.data.remote.dto.PincodeDto
import enp.oneroot.marketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.marketplace.authentication.data.remote.dto.SendOtpDto
import enp.oneroot.marketplace.authentication.data.remote.request.SignUpRequest
import enp.oneroot.marketplace.authentication.domain.modal.Auth
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.authentication.domain.modal.PincodeInfo
import enp.oneroot.marketplace.authentication.domain.modal.PincodeInfoList
import enp.oneroot.marketplace.authentication.domain.modal.RefreshToken
import enp.oneroot.marketplace.authentication.domain.modal.SendOtp
import enp.oneroot.marketplace.core.presentation.utils.getCropType
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import io.ktor.http.content.PartData
import io.ktor.client.request.forms.*
import io.ktor.http.*

/**
 * Auth remote to domain layer mapper
 */

fun SendOtpDto.toSendOtp(): SendOtp {
	return SendOtp(
		message = message,
		details = data.details
	)
}

fun PinCodeResponseDto.toPinCodeResponse(): PincodeInfoList {
	return PincodeInfoList(
		message = message,
		data = data.map { it.toPincodeInfo() },
		status = status
	)
}

fun PincodeDto.toPincodeInfo(): PincodeInfo {
	return PincodeInfo(
		district = district,
		taluk = taluk,
		state = state,
		pincode = pincode,
		village = village
	)
}

fun AuthenticateDto.toAuth(): Auth {
	return Auth(
		accessToken = data.accessToken,
		message = message,
		refreshToken = data.refreshToken,
		buyer = data.user?.toBuyer() ?: Buyer(),
		status = status
	)
}

fun BuyerDto?.toBuyer(): Buyer {
	this?.let {
		return Buyer(
			id = it.id,
			name = it.name,
			identity = identity,
			mobileNumber = it.mobileNumber,
			district = it.district,
			taluk = it.taluk,
			village = it.village,
			isVerified = it.isVerified,
			language = it.language,
			pincode = it.pincode,
			crops = getCropType(it.cropNames[0])
		)
	}
	return Buyer()
}

fun GetCoordinatesDto.toCoordinates(): Coordinates {
	return Coordinates(
		latitude = data.latitude,
		longitude = data.longitude
	)
}

fun RefreshTokenDto.toRefreshToken(): RefreshToken {
	return RefreshToken(
		accessToken = accessToken,
		refreshToken = refreshToken
	)
}

fun SignUpRequest.toMultipartFormData(): List<PartData> {
	return formData {
		append("name", name)
		append("state", state)
		append("district", district)
		append("taluk", taluk)
		append("village", village)
		append("pincode", pincode)
		append("mobileNumber", mobileNumber)
		append("identity", identity)
		append("language", language)
		cropNames.forEach { crop ->
			append("cropNames", crop)
		}
		append("deviceId", deviceId)
		append("fcmToken", fcmToken)

		profileImage?.let { file ->
			append(
				key = "profileImage",
				value = file.readBytes(),
				headers = Headers.build {
					append(HttpHeaders.ContentType, ContentType.Image.JPEG.toString())
					append(HttpHeaders.ContentDisposition, "filename=\"${file.name}\"")
				}
			)
		}
	}
}
