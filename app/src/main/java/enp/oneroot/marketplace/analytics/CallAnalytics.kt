package enp.oneroot.marketplace.analytics

import com.amplitude.android.Amplitude
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.core.domain.CropTypes
import org.json.JSONObject

class CallAnalytics(
    private val mixpanel: MixpanelAPI,
    private val cleverTap: CleverTapAPI,
    private val amplitude: Amplitude
){
    enum class CallSource(val value: String) {
        FARM_HOLDER("FarmHolder"),
        FARM_PAGE("FarmPage"),
        CALL_LOG("CallLog"),
        CALL_HOLDER("CallHolder"),
        BOOKINGS_DETAILS("BookingDetails"),
        BOOKING_HOLDER("BookingHolder"),
        // Add more as needed
    }

    fun trackCallSource(source: CallSource, farmerId: String, cropType: CropTypes) {
        // Mixpanel
        mixpanel.track("Call", JSONObject().apply {
            put("source", source.value)
            put("CropType", cropType.name)
        })

        // CleverTap
        cleverTap.pushEvent("Call", mapOf(
            "Identity" to "BUYER",
            "source" to source.value,
            "FarmerId" to farmerId,
            "CropType" to cropType
        ))

        // Amplitude
        amplitude.track(
            "Call",
            mutableMapOf(
                "Identity" to "BUYER",
                "source" to source.value,
                "FarmerId" to farmerId,
                "CropType" to cropType
            )
        )
    }

    fun trackCallLogPage() {
        // Mixpanel: no props
        mixpanel.track("CallLogPage")

        // CleverTap: with Identity
        cleverTap.pushEvent("CallLogPage", mapOf(
            "Identity" to "BUYER"
        ))

        // Amplitude: matching CleverTap props
        amplitude.track(
            "CallLogPage",
            mutableMapOf(
                "Identity" to "BUYER"
            )
        )
    }


    enum class CustomerServiceSource(val value: String) {
        CALL_LOG("CallLog"),
        BOOKINGS_DETAILS_SCREEN("BookingsDetailsScreen"),
        CROP_CHANGE("CropChange"),
        PROFILE_PAGE("ProfilePage"),
        ORDERS_PAGE("OrdersPage"),
        // Add more as needed
    }

    fun trackCustomerService(source: CustomerServiceSource) {
        val sourceValue = source.value

        // Mixpanel
        mixpanel.track("CustomerService", JSONObject().apply {
            put("source", sourceValue)
        })

        // CleverTap
        cleverTap.pushEvent("CustomerService", mapOf(
            "Identity" to "BUYER",
            "source" to sourceValue
        ))

        // Amplitude
        amplitude.track(
            "CustomerService",
            mutableMapOf(
                "Identity" to "BUYER",
                "source" to sourceValue
            )
        )
    }

}