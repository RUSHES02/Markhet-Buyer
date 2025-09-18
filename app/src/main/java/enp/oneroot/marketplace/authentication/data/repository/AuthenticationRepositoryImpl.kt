package enp.oneroot.marketplace.authentication.data.repository

import android.util.Log
import enp.oneroot.marketplace.authentication.data.remote.networking.AuthDataSource
import enp.oneroot.marketplace.authentication.data.remote.request.LoginRequest
import enp.oneroot.marketplace.authentication.data.remote.request.MetaDataRequest
import enp.oneroot.marketplace.authentication.data.remote.request.MetaTag
import enp.oneroot.marketplace.authentication.data.remote.request.SendOtpRequest
import enp.oneroot.marketplace.authentication.data.remote.request.SignUpRequest
import enp.oneroot.marketplace.authentication.data.remote.request.UpdateFcmRequest
import enp.oneroot.marketplace.authentication.domain.AuthenticationRepository
import enp.oneroot.marketplace.authentication.domain.modal.Auth
import enp.oneroot.marketplace.authentication.domain.modal.Location
import enp.oneroot.marketplace.authentication.domain.modal.PincodeInfoList
import enp.oneroot.marketplace.authentication.domain.modal.SendOtp
import enp.oneroot.marketplace.core.data.local.dao.BuyerDao
import enp.oneroot.marketplace.core.data.local.mapper.toBuyerEntity
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.onSuccess
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import java.io.File
import java.net.URLEncoder

/**
 * Implementation of the [AuthenticationRepository] interface.
 *
 * This class is responsible for handling authentication-related operations,
 * such as sending OTPs, logging in users, updating FCM tokens, signing up users,
 * retrieving pincode information, getting coordinates, and saving user data.
 *
 * @property authDataSource The data source for authentication-related network operations.
 * @property buyerDao The DAO (Data Access Object) for interacting with the local buyer database.
 */
class AuthenticationRepositoryImpl(
    private val authDataSource: AuthDataSource,
    private val buyerDao: BuyerDao
) : AuthenticationRepository {

    /**
     * Sends an OTP (One-Time Password) to the specified mobile number.
     *
     * This function interacts with the `authDataSource` to initiate the sending of an OTP.
     * It encodes a predefined template ("MarkhetBuyer") for use in the OTP request.
     *
     * @param mobileNumber The mobile number to which the OTP should be sent.
     *                     This should be a valid mobile number in the appropriate format.
     * @return A [Result] object containing either:
     *         - [SendOtp]: If the OTP request was successful, the result will contain the data related to the OTP sending operation.
     *         - [NetworkError]: If there was an error during the network request or processing, the result will contain details of the error.
     */
    override suspend fun sendOtp(mobileNumber: String): Result<SendOtp, NetworkError> {
        val encodedTemplate = URLEncoder.encode("MarkhetBuyer", "UTF-8")
        val response = authDataSource.sendOtp(
            SendOtpRequest(
                mobileNumber = mobileNumber,
                template = encodedTemplate
            )
        )
        return response
    }

    /**
     * Checks the user's credentials (mobile number and OTP) and device ID for authentication.
     *
     * This function attempts to authenticate a user by sending their mobile number, OTP (One-Time Password),
     * and device ID to the authentication data source.  It uses a suspend function to perform the operation
     * asynchronously, making it suitable for use within Kotlin coroutines.
     *
     * @param mobileNumber The user's mobile phone number (e.g., "9876543210").
     * @param otp The one-time password received by the user.
     * @param deviceId A unique identifier for the user's device.
     * @return A [Result] object that encapsulates the outcome of the authentication attempt.
     *         - If successful, the [Result] will contain an [Auth] object representing the
     *           authenticated user.
     *         - If an error occurs (e.g., invalid credentials, network issue), the [Result] will
     *           contain a [NetworkError] object, providing details about the failure.
     */
    override suspend fun checkUser(
        mobileNumber: String,
        otp: String,
        deviceId: String
    ) : Result<Auth, NetworkError> {
        val response = authDataSource.loginUser(
            LoginRequest(
                mobileNumber = mobileNumber,
                otp = otp,
                deviceId = deviceId
            )
        )
        Log.d("checkUser", "repo $response")
        return response
    }

    /**
     * Updates the FCM (Firebase Cloud Messaging) token associated with a buyer.
     *
     * This function sends a request to the server to update the FCM token for a specific buyer.
     * The updated token can then be used to send push notifications to the buyer's device.
     *
     * @param buyerId The unique identifier of the buyer whose FCM token needs to be updated.
     * @param fcmToken The new FCM token to be associated with the buyer.
     * @return A [Result] object that indicates the success or failure of the operation.
     *         - [Result.Success] with [Unit] if the token was updated successfully.
     *         - [Result.Failure] with a [NetworkError] if the update failed due to a network or server error.
     */
    override suspend fun updateFcmToken(
        buyerId: String,
        fcmToken: String
    ): Result<Unit, NetworkError> {
        val response = authDataSource
            .updateFcmToken(
                id = buyerId,
                request = UpdateFcmRequest(
                    fcmToken = fcmToken
                )
            )
        return response
    }

    /**
     * Signs up a new user with the provided details.
     *
     * This function takes various user details as input and sends a signup request
     * to the authentication data source. It then returns a [Result] object, which
     * either contains the [Auth] object upon successful signup or a [NetworkError]
     * in case of failure.
     *
     * @param deviceId The unique identifier of the user's device.
     * @param district The district of the user's location.
     * @param fcmToken The Firebase Cloud Messaging token for the user's device.
     * @param identity The user's identification document type (e.g., Aadhaar, Voter ID).
     * @param language The user's preferred language.
     * @param mobileNumber The user's mobile number.
     * @param name The user's full name.
     * @param taluk The taluk (sub-district) of the user's location.
     * @param village The village of the user's location.
     * @param pincode The pincode (postal code) of the user's location.
     * @param crops A list of crop names that the user is associated with.
     * @return A [Result] object that either contains an [Auth] object representing the
     *         successfully signed-up user or a [NetworkError] indicating the reason for failure.
     */
    override suspend fun signUpUser(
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
        profileImage: File?,
    ) : Result<Auth, NetworkError> {
        val response = authDataSource.signUpUser(
            SignUpRequest(
                name = name,
                state = state,
                district = district,
                taluk = taluk,
                village = village,
                pincode = pincode,
                mobileNumber = mobileNumber,
                deviceId = deviceId,
                fcmToken = fcmToken,
                identity = identity,
                language = language,
                cropNames = crops,
                profileImage = profileImage,
            )
        )

        return response
    }

    override suspend fun getCoordinates(address: String): Result<Coordinates, NetworkError> {
        val response = authDataSource.getCoordinates(address = address)
        return  response
    }

    /**
     * Saves or updates a [Buyer] in the database.
     *
     * This function takes a [Buyer] object and updates the corresponding
     * entry in the database.
     *
     * @param buyer The [Buyer] object to be saved or updated.
     *
     * @see BuyerDao.updateBuyer
     * @see Buyer.toBuyerEntity
     */
    override suspend fun saveUser(buyer: Buyer) {
        buyerDao.updateBuyer(buyer.toBuyerEntity())
    }

    override suspend fun updateCoordinates(coordinates: Coordinates, id: String): Result<Unit, NetworkError> {
        val response = authDataSource
            .updateCoordinates(
                request = MetaDataRequest(
                    meta = listOf(
                        MetaTag(
                            key = "latitude",
                            value = coordinates.latitude
                        ),
                        MetaTag(
                            key = "longitude",
                            value = coordinates.longitude
                        )
                    )
                ),
                id = id
            )

        return response
    }

    override suspend fun getStates(): Result<List<String>, NetworkError> {
        val response = authDataSource.getStates()
        return response
    }

    override suspend fun getDistricts(state: String): Result<List<String>, NetworkError> {
        val response = authDataSource.getDistricts(state = state)
        return response
    }

    override suspend fun getTaluks(
        state: String,
        district: String
    ): Result<List<String>, NetworkError> {
        val response = authDataSource.getTaluk(state = state, district = district)
        return response
    }

    override suspend fun getVillages(
        state: String,
        district: String,
        taluk: String
    ): Result<List<String>, NetworkError> {
        val response = authDataSource.getVillages(state = state, district = district, taluk = taluk)
        return response
    }

    override suspend fun getPincode(
        state: String,
        district: String,
        taluk: String,
        village: String
    ): Result<String, NetworkError> {
        val response = authDataSource.getPincode(state = state, district = district, taluk = taluk, village = village)
        return response
    }
}