package com.example.markhetbuyerclient.authentication.data.remote.mapper

import com.example.markhetbuyerclient.authentication.data.remote.dto.AuthenticateDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.FarmerDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.GetStreamTokenDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.RefreshTokenDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.SendOtpDto
import com.example.markhetbuyerclient.authentication.domain.Auth
import com.example.markhetbuyerclient.authentication.domain.Farmer
import com.example.markhetbuyerclient.authentication.domain.RefreshToken
import com.example.markhetbuyerclient.authentication.domain.SendOtp
import com.example.markhetbuyerclient.authentication.domain.StreamToken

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
		farmer = data.user?.toFarmer() ?: Farmer(),
		status = status
	)
}


fun FarmerDto?.toFarmer(): Farmer {
	this?.let {
		return Farmer(
			id = it.id,
			name = it.name,
			mobileNumber = it.mobileNumber,
			district = it.district,
			taluk = it.taluk,
			village = it.village,
			identity = it.identity,
			isVerified = it.isVerified,
			language = it.language,
			pincode = it.pincode,
		)
	}
	return Farmer()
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