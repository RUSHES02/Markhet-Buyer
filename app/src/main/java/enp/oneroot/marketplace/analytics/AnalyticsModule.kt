package enp.oneroot.marketplace.analytics

import com.amplitude.android.Amplitude
import com.amplitude.android.Configuration
import com.amplitude.core.ServerZone
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.BuildConfig
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val analyticsModule = module {
    single {
        MixpanelAPI
            .getInstance(androidContext(), BuildConfig.MIXPANEL, true)
//            .setEnableLogging(true)
    }
    single {
        Amplitude(
            Configuration(
                apiKey = BuildConfig.AMPLITUDE,
                context = androidContext(),
                serverZone = ServerZone.US,
                flushIntervalMillis = 10000,
                flushQueueSize = 20,
                flushEventsOnClose = true,
            )
        )
    }
    single {
        CleverTapAPI.setDebugLevel(CleverTapAPI.LogLevel.DEBUG)
        CleverTapAPI.getDefaultInstance(androidContext())
    }
    single {
        Analytics(
            mixpanel = get(),
            cleverTap = get(),
            amplitude = get()
        )
    }
}