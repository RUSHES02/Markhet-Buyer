package enp.oneroot.marketplace.core.data.local

import android.content.Context
import android.util.Log
import androidx.core.content.edit
import kotlin.apply

/**
 * TokenManager is a class responsible for managing access, refresh, and FCM tokens.
 * It uses SharedPreferences to store and retrieve these tokens persistently.
 *
 * @property context The application context, required for accessing SharedPreferences.
 */
class TokenManager(
    private val context: Context
) {
    
    private val TAG = "TOKEN MANAGER"
    private val sharedPreferences = context.getSharedPreferences(
        TOKEN_MANAGER_NAME, Context.MODE_PRIVATE
    )

    fun getAccessToken(): String? = sharedPreferences.getString(ACCESS_TOKEN_KEY, null).apply {
        Log.d(TAG, "getAccessToken: $this")
    }
    
    fun getRefreshToken(): String? = sharedPreferences.getString(REFRESH_TOKEN_KEY, null).apply {
        Log.d(TAG, "getRefreshToken: $this")
    }
    
    fun getFcmToken(): String? = sharedPreferences.getString(FCM_TOKEN_KEY, null).apply {
        Log.d(TAG, "getFcmToken: $this")
    }
    
    fun saveAccessTokens(accessToken: String, refreshToken: String) {
        Log.d(TAG, "saveAccessTokens: $accessToken || $refreshToken")
        
        sharedPreferences.edit().apply {
            putString(ACCESS_TOKEN_KEY, accessToken)
            putString(REFRESH_TOKEN_KEY, refreshToken)
            apply() // Apply once to save both at the same time
        }
        
        // Verify tokens are stored correctly
        val testAccessToken = getAccessToken()
        val testRefreshToken = getRefreshToken()
        Log.d(TAG, "Saved Access Token: $testAccessToken")
        Log.d(TAG, "Saved Refresh Token: $testRefreshToken")
    }
    
    
    suspend fun saveFcmToken(
        fcmToken: String
    ){
        Log.d(TAG, "saveFcmToken: $fcmToken")
        sharedPreferences.edit {
            putString(FCM_TOKEN_KEY, fcmToken)
            apply()
        }
    }

    fun clearToken() {
        sharedPreferences.edit {
            // Changed to remove instead of putString with null
            remove(ACCESS_TOKEN_KEY)
            remove(REFRESH_TOKEN_KEY)
            remove(FCM_TOKEN_KEY)
        }
    }

    companion object {
        const val TOKEN_MANAGER_NAME = "token_manager"
        const val ACCESS_TOKEN_KEY = "access_token"
        const val REFRESH_TOKEN_KEY = "refresh_token"
        const val FCM_TOKEN_KEY = "fcm_token"
    }
}