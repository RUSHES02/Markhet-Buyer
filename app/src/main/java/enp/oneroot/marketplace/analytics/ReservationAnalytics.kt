package enp.oneroot.marketplace.analytics

import com.amplitude.android.Amplitude
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.home.domain.modal.Crop
import org.json.JSONObject

class ReservationAnalytics(
    private val mixpanel: MixpanelAPI,
    private val cleverTap: CleverTapAPI,
    private val amplitude: Amplitude
) {
    enum class ReservationAction(val value: String) {
        INITIATED("Initiated"),
        CONFIRMED("Confirmed"),
        CANCELLED("Cancelled"),
        COMPLETED("Completed")
        // Add more as needed
    }

    fun trackReservation(action: ReservationAction, crop: Crop?) {
        val eventName = "Reservation"

        // Mixpanel
        mixpanel.track(eventName, JSONObject().apply {
            put("action", action.value)
            put("crop", crop)
        })

        // CleverTap
        cleverTap.pushEvent(eventName, mapOf(
            "Identity" to "BUYER",
            "action" to action.value,
            "crop" to crop
        ))

        // Amplitude
        amplitude.track(
            eventName,
            mutableMapOf(
                "Identity" to "BUYER",
                "action" to action.value,
                "crop" to crop
            )
        )
    }


}