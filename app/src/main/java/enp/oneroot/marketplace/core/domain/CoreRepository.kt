package enp.oneroot.marketplace.core.domain

import enp.oneroot.marketplace.authentication.data.remote.dto.BuyerDto
import enp.oneroot.marketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result

interface CoreRepository{
	
	suspend fun refreshToken(
		refreshToken: String,
		accessToken: String
	): Result<RefreshTokenDto, NetworkError>
	
	suspend fun updateFcmToken(
		deviceId: String? = null,
		fcmToken: String,
		userId: String
	): Result<BuyerDto, NetworkError>
}