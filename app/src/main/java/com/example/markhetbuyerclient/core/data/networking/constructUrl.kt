package com.example.markhetbuyerclient.core.data.networking

import android.util.Log
import com.example.markhetbuyerclient.BuildConfig
//
fun constructUrl(url: String): String {
	return when  {
		url.contains(BuildConfig.BASE_URL) -> url
		url.startsWith("/") -> BuildConfig.BASE_URL + url
		else -> BuildConfig.BASE_URL + "/" + url
	}
}