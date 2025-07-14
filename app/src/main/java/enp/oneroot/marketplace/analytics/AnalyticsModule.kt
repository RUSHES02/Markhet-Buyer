package enp.oneroot.marketplace.analytics

import org.koin.dsl.module

val analyticsModule = module {
    single {
        Analytics(
            mixpanel = get(),
            cleverTap = get(),
            amplitude = get()
        )
    }
}