package enp.oneroot.marketplace.analytics

import com.amplitude.android.Amplitude
import com.amplitude.android.events.Identify
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.core.domain.modal.Buyer
import org.json.JSONObject

class AuthAnalytics(
    private val mixpanel: MixpanelAPI,
    private val cleverTap: CleverTapAPI,
    private val amplitude: Amplitude
)  {
    fun identifyUser(buyer: Buyer) {
        val userId = buyer.id.orEmpty()
        val mappedBuyer = mapOf(
            "UserType" to "BUYER",
//            "UserId" to userId,
            "UserName" to buyer.name,
            "MobileNumber" to buyer.mobileNumber,
            "Village" to buyer.village,
            "Pincode" to buyer.pincode,
            "District" to buyer.district,
            "Taluk" to buyer.taluk,
            "Language" to buyer.language,
            "Crop" to buyer.crops
        )

        mixpanelIdentify(userId, mappedBuyer)
        cleverTapIdentify(mappedBuyer)
        amplitudeIdentify(userId, mappedBuyer)
    }

    private fun mixpanelIdentify(userId: String, profile: Map<String, Any?>) {
        mixpanel.identify(userId, true)
        mixpanel.people.set("name", profile["UserName"])
        mixpanel.people.set("mobileNumber", profile["MobileNumber"])
        mixpanel.people.set("village", profile["Village"])
        mixpanel.people.set("language", profile["Language"])
        mixpanel.people.set("pincode", profile["Pincode"])
        mixpanel.people.set("district", profile["District"])
        mixpanel.people.set("taluk", profile["Taluk"])
        mixpanel.people.set("crops", profile["Crop"])
//        profile.forEach { (key, value) ->
//            mixpanel.people.set(key, value)
//        }
    }

    private fun cleverTapIdentify(profile: Map<String, Any?>) {
        cleverTap.onUserLogin(profile)
    }

    private fun amplitudeIdentify(userId: String, profile: Map<String, Any?>) {
        amplitude.setUserId(userId)

        val identify = Identify()
        profile.forEach { (key, value) ->
            value?.let { identify.set(key, it) } // Only set if value is not null
        }

        amplitude.identify(identify)
    }

    fun registerForNotification(fcmToken: String){
        cleverTap.pushFcmRegistrationId(fcmToken, true)
    }

    fun registrationStatus(success: Boolean, message: String?) {
        val props = mapOf(
            "success" to success,
            "message" to message
        )

        // Mixpanel expects JSONObject
        mixpanel.track("RegistrationPage", JSONObject(props))

        // Amplitude expects MutableMap
        amplitude.track("RegistrationPage", props.toMutableMap())
    }
}