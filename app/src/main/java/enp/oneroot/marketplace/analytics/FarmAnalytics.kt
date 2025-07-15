package enp.oneroot.marketplace.analytics

import com.amplitude.android.Amplitude
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import org.json.JSONObject

class FarmAnalytics(
    private val mixpanel: MixpanelAPI,
    private val cleverTap: CleverTapAPI,
    private val amplitude: Amplitude
) {

    enum class FarmDetailSource(val value: String) {
        FARM_HOLDER("FarmHolder"),
        MAP_MARKER("MapMarker"),
    }


    fun trackFarmDetails(
        source: FarmDetailSource,
        cropName: String,
        farmerId: String
    ) {
        val sourceValue = source.value

        // Mixpanel
        mixpanel.track("FarmDetails", JSONObject().apply {
            put("source", sourceValue)
            put("crop", cropName)
        })

        // CleverTap
        cleverTap.pushEvent("FarmDetails", mapOf(
            "Identity" to "BUYER",
            "source" to sourceValue,
            "crop" to cropName,
            "FarmerId" to farmerId
        ))

        // Amplitude
        amplitude.track(
            "FarmDetails",
            mutableMapOf(
                "Identity" to "BUYER",
                "source" to sourceValue,
                "crop" to cropName,
                "FarmerId" to farmerId
            )
        )
    }

    fun trackFiltersPage() {
        // Mixpanel
        mixpanel.track("FiltersPage")

        // CleverTap
        cleverTap.pushEvent("FiltersPage", mapOf(
            "Identity" to "BUYER"
        ))

        // Amplitude
        amplitude.track(
            "FiltersPage",
            mutableMapOf(
                "Identity" to "BUYER"
            )
        )
    }

    fun trackHomePageViewed(isFirstSession: Boolean) {
        // Mixpanel
        mixpanel.track("HomePageViewed", JSONObject().apply {
            put("firstSession", isFirstSession)
        })

        // CleverTap
        cleverTap.pushEvent("HomePage", mapOf(
            "Identity" to "BUYER",
            "firstSession" to isFirstSession
        ))

        // Amplitude
        amplitude.track(
            "HomePageViewed",
            mutableMapOf(
                "Identity" to "BUYER",
                "firstSession" to isFirstSession
            )
        )
    }

    fun trackHomeViewEvent(eventName: String) {
        // Mixpanel
        mixpanel.track(eventName)

        // CleverTap
        cleverTap.pushEvent(eventName, mapOf(
            "Identity" to "BUYER"
        ))

        // Amplitude
        amplitude.track(
            eventName,
            mutableMapOf("Identity" to "BUYER")
        )
    }

    fun trackMarketPricePage() {
        val eventName = "MarketPricePage"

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