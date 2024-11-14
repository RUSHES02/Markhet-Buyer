package com.example.markhetbuyerclient

import android.app.Application
import com.example.markhetbuyerclient.core.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class MarkhetBuyerApp: Application() {
	override fun onCreate() {
		super.onCreate()
		startKoin{
			androidContext(this@MarkhetBuyerApp)
			androidLogger()
			modules(appModule)
		}
	}
}