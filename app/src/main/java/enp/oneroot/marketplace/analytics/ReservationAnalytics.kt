package enp.oneroot.marketplace.analytics

import com.amplitude.android.Amplitude
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.core.domain.CropTypes
import org.json.JSONObject

class ReservationAnalytics(
    private val mixpanel: MixpanelAPI,
    private val cleverTap: CleverTapAPI,
    private val amplitude: Amplitude
) {
    enum class ReservationAction(val value: String) {
        INITIATED("Initiated"),
        CONFIRMED("Confirmed"),
        CANCEL("Cancel"),
        COMPLETED("Completed")
        // Add more as needed
    }

    fun trackReservation(action: ReservationAction, crop: CropTypes) {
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

    fun trackBookingsPage() {
        // Mixpanel
        mixpanel.track("BookingsPage")

        // CleverTap
        cleverTap.pushEvent("BookingsPage", mapOf(
            "Identity" to "BUYER"
        ))

        // Amplitude
        amplitude.track(
            "BookingsPage",
            mutableMapOf(
                "Identity" to "BUYER"
            )
        )
    }


    fun trackBookingDetailsPage() {
        val eventName = "BookingDetailsPage"

        // Mixpanel
        mixpanel.track(eventName)

        // CleverTap
        cleverTap.pushEvent(eventName, mapOf(
            "Identity" to "BUYER"
        ))

        // Amplitude
        amplitude.track(
            eventName,
            mutableMapOf(
                "Identity" to "BUYER"
            )
        )
    }

}