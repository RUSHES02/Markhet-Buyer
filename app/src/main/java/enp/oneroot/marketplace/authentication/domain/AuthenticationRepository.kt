package enp.oneroot.marketplace.authentication.domain

import enp.oneroot.marketplace.authentication.domain.modal.Auth
import enp.oneroot.marketplace.authentication.domain.modal.Location
import enp.oneroot.marketplace.authentication.domain.modal.PincodeInfoList
import enp.oneroot.marketplace.authentication.domain.modal.SendOtp
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import java.io.File

/**
 * Interface for auth layer repository
 */
interface AuthenticationRepository {

    suspend fun sendOtp(
        mobileNumber: String
    ): Result<SendOtp, NetworkError>

    suspend fun checkUser(
        mobileNumber: String,
        otp: String,
        deviceId: String
    ): Result<Auth, NetworkError>

    suspend fun signUpUser(
        deviceId: String,
        state: String,
        district: String,
        taluk: String,
        village: String,
        pincode: String,
        crops: List<String>,
        fcmToken: String,
        identity: String,
        language: String,
        mobileNumber: String,
        name: String,
        coordinates: Coordinates,
        profileImage: File? = null
    ): Result<Auth, NetworkError>

    suspend fun updateFcmToken(buyerId: String, fcmToken: String): Result<Unit, NetworkError>

    suspend fun getCoordinates(address: String): Result<Coordinates, NetworkError>

    suspend fun saveUser(buyer: Buyer)

    suspend fun updateCoordinates(coordinates: Coordinates, id: String): Result<Unit, NetworkError>

    suspend fun getStates(): Result<List<String>, NetworkError>

    suspend fun getDistricts(state: String): Result<List<String>, NetworkError>

    suspend fun getTaluks(state: String, district: String): Result<List<String>, NetworkError>

    suspend fun getVillages(state: String, district: String, taluk: String): Result<List<String>, NetworkError>

    suspend fun getPincode(state: String, district: String, taluk: String, village: String): Result<String, NetworkError>
}