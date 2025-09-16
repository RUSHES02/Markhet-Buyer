package enp.oneroot.marketplace.authentication.data.remote.mapper

import android.util.Log
import enp.oneroot.marketplace.authentication.data.remote.dto.AuthenticateDto
import enp.oneroot.marketplace.authentication.data.remote.dto.BuyerDto
import enp.oneroot.marketplace.authentication.data.remote.dto.GetCoordinatesDto
import enp.oneroot.marketplace.authentication.data.remote.dto.LocationDto
import enp.oneroot.marketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.marketplace.authentication.data.remote.dto.SendOtpDto
import enp.oneroot.marketplace.authentication.data.remote.request.SignUpRequest
import enp.oneroot.marketplace.authentication.domain.modal.Auth
import enp.oneroot.marketplace.authentication.domain.modal.Location
import enp.oneroot.marketplace.authentication.domain.modal.RefreshToken
import enp.oneroot.marketplace.authentication.domain.modal.SendOtp
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.modal.UserPlan
import enp.oneroot.marketplace.core.presentation.utils.getCropType
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import io.ktor.client.request.forms.formData
import io.ktor.http.ContentType
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.content.PartData

/**
 * Auth remote to domain layer mapper
 */

fun SendOtpDto.toSendOtp(): SendOtp {
	return SendOtp(
		message = message,
		details = data.details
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
            crops = cropNames.map { getCropType(it) },
            userPlan = when (userPlan?.lowercase()) {
                "free" -> UserPlan.FREE
                "premium" -> UserPlan.PREMIUM
                else -> UserPlan.FREE
            },
            profileImage = it.profileImage,
            score = score,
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

fun LocationDto.toLocation(): Location {
    return Location(
        district = district,
        pincode = pincode,
        state = state,
        taluk = taluk,
        village = village
    )
}

fun SignUpRequest.toMultipartFormData(): List<PartData> {
	Log.d("SignUpRequest", "toMultipartFormData: $this")
	return formData {
		append("name", name)
		append("state", state)
		append("district", district)
		append("taluk", taluk)
		append("village", village)
//		append("pincode", pincode)
		append("mobileNumber", "+91$mobileNumber")
		append("identity", identity)
		append("language", language)
//		append("cropNames", cropNames)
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
