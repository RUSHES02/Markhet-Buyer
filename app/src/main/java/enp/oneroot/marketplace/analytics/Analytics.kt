package enp.oneroot.marketplace.analytics

import com.amplitude.android.Amplitude
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI

class Analytics(
    private val mixpanel: MixpanelAPI,
    private val cleverTap: CleverTapAPI,
    private val amplitude: Amplitude
) {
    val auth = AuthAnalytics(mixpanel, cleverTap, amplitude)
    val call = CallAnalytics(mixpanel, cleverTap, amplitude)
    val reservation = ReservationAnalytics(mixpanel, cleverTap, amplitude)
    val farm = FarmAnalytics(mixpanel, cleverTap, amplitude)
    val profile = ProfileAnalytics(mixpanel, cleverTap, amplitude)
    val order = OrderAnalytics(mixpanel, cleverTap, amplitude)
}