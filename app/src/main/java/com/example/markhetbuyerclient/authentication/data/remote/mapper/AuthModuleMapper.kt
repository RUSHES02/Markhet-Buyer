package com.example.markhetbuyerclient.authentication.data.remote.mapper

import com.example.markhetbuyerclient.authentication.data.remote.dto.AuthenticateDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.BuyerDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.GetStreamTokenDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.PinCodeResponseDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.RefreshTokenDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.SendOtpDto
import com.example.markhetbuyerclient.authentication.domain.modal.Auth
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.authentication.domain.modal.BuyerLocation
import com.example.markhetbuyerclient.authentication.domain.modal.RefreshToken
import com.example.markhetbuyerclient.authentication.domain.modal.SendOtp
import com.example.markhetbuyerclient.authentication.domain.modal.StreamToken
import com.example.markhetbuyerclient.core.data.local.mapper.getCropType

fun SendOtpDto.toSendOtp(): SendOtp {
	return SendOtp(
		message = message,
		details = data.details
	)
}

fun PinCodeResponseDto.toPinCodeResponse(): BuyerLocation {
	PostOffice[0].let {
		return BuyerLocation(
			district = it.District,
			taluk = it.Region,
			state = it.State,
			pincode = it.Pincode
		)
	}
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

fun RefreshTokenDto.toRefreshToken(): RefreshToken {
	return RefreshToken(
		accessToken = accessToken,
		refreshToken = refreshToken
	)
}

fun GetStreamTokenDto.toStreamToken(): StreamToken {
	return StreamToken(
		token = data.token
	)
}