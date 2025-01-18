package enp.oneroot.marketplace.core.data.networking

import android.util.Log
import enp.oneroot.marketplace.BuildConfig
//
fun constructUrl(url: String): String {
	return when  {
		url.contains(BuildConfig.BASE_URL) -> url
		url.startsWith("/") -> BuildConfig.BASE_URL + url
		else -> BuildConfig.BASE_URL + "/" + url
	}
}