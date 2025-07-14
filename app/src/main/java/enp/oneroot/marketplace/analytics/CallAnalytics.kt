package enp.oneroot.marketplace.analytics

import com.amplitude.android.Amplitude
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import org.json.JSONObject

class CallAnalytics(
    private val mixpanel: MixpanelAPI,
    private val cleverTap: CleverTapAPI,
    private val amplitude: Amplitude
){
    enum class CallSource(val value: String) {
        FARM_HOLDER("FarmHolder"),
        MARKETPLACE("Marketplace"),
        SUPPORT("Support"),
        OTHER("Other")
        // Add more as needed
    }

    fun trackCallSource(source: CallSource, farmerId: String) {
        // Mixpanel
        mixpanel.track("Call", JSONObject().apply {
            put("source", source.value)
        })

        // CleverTap
        cleverTap.pushEvent("Call", mapOf(
            "Identity" to "BUYER",
            "source" to source.value,
            "FarmerId" to farmerId
        ))

        // Amplitude
        amplitude.track(
            "Call",
            mutableMapOf(
                "Identity" to "BUYER",
                "source" to source.value,
                "FarmerId" to farmerId
            )
        )
    }
}