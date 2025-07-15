package enp.oneroot.marketplace.analytics

import com.amplitude.android.Amplitude
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import org.json.JSONObject

class ProfileAnalytics (
    private val mixpanel: MixpanelAPI,
    private val cleverTap: CleverTapAPI,
    private val amplitude: Amplitude
) {
    fun trackDailyPriceChange(
        variety: String,
        price: Int,
        buyerId: String
    ) {
        // Mixpanel
        mixpanel.track("DailyPriceChange", JSONObject().apply {
            put("variety", variety)
            put("price", price)
            put("buyerId", buyerId)
        })

        // CleverTap
        cleverTap.pushEvent("DailyPriceChange", mapOf(
            "Identity" to "BUYER",
            "variety" to variety,
            "price" to price,
            "buyerId" to buyerId
        ))

        // Amplitude
        amplitude.track(
            "DailyPriceChange",
            mutableMapOf(
                "Identity" to "BUYER",
                "variety" to variety,
                "price" to price,
                "buyerId" to buyerId
            )
        )
    }

    fun trackProfilePage() {
        // Mixpanel
        mixpanel.track("ProfilePage")

        // CleverTap
        cleverTap.pushEvent("ProfilePage", mapOf(
            "Identity" to "BUYER"
        ))

        // Amplitude
        amplitude.track(
            "ProfilePage",
            mutableMapOf(
                "Identity" to "BUYER"
            )
        )
    }

}