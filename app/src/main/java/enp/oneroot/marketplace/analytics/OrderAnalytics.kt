package enp.oneroot.marketplace.analytics

import com.amplitude.android.Amplitude
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.core.domain.CropTypes
import org.json.JSONObject

class OrderAnalytics(
    private val mixpanel: MixpanelAPI,
    private val cleverTap: CleverTapAPI,
    private val amplitude: Amplitude
) {

    fun trackOrderListPage() {
        // Mixpanel
        mixpanel.track("OrderListPage")

        // CleverTap
        cleverTap.pushEvent("OrderListPage", mapOf(
            "Identity" to "BUYER"
        ))

        // Amplitude
        amplitude.track(
            "OrderListPage",
            mutableMapOf(
                "Identity" to "BUYER"
            )
        )
    }

    fun trackOrderDetailPage(
        orderId: String,
        cropName: String,
        companyName: String,
    ) {
        // Mixpanel
        mixpanel.track("OrderDetailPage", JSONObject().apply {
            put("orderId", orderId)
            put("cropName", cropName)
            put("companyName", companyName)
        })


        // CleverTap
        cleverTap.pushEvent("OrderDetailPage", mapOf(
            "Identity" to "BUYER"
        ))

        // Amplitude
        amplitude.track(
            "OrderDetailPage",
            mutableMapOf(
                "Identity" to "BUYER"
            )
        )
    }

    fun trackInterestedClicked(
        orderId: String,
        cropName: String,
        companyName: String,
    ) {
        // Mixpanel
        mixpanel.track("InterestedClicked", JSONObject().apply {
            put("orderId", orderId)
            put("cropName", cropName)
            put("companyName", companyName)
        })


        // CleverTap
        cleverTap.pushEvent("InterestedClicked", mapOf(
            "Identity" to "BUYER"
        ))

        // Amplitude
        amplitude.track(
            "InterestedClicked",
            mutableMapOf(
                "Identity" to "BUYER"
            )
        )
    }

    fun trackInterestedSubmitted(
        orderId: String,
        cropName: String,
        companyName: String,
    ) {
        // Mixpanel
        mixpanel.track("InterestedSubmitted", JSONObject().apply {
            put("orderId", orderId)
            put("cropName", cropName)
            put("companyName", companyName)
        })


        // CleverTap
        cleverTap.pushEvent("InterestedSubmitted", mapOf(
            "Identity" to "BUYER"
        ))

        // Amplitude
        amplitude.track(
            "InterestedSubmitted",
            mutableMapOf(
                "Identity" to "BUYER"
            )
        )
    }
}