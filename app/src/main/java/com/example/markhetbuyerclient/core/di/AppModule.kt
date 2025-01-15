package com.example.markhetbuyerclient.core.di

import android.content.Context
import androidx.room.Room
import com.example.markhetbuyerclient.BuildConfig
import com.example.markhetbuyerclient.MarkhetBuyerApp
import com.example.markhetbuyerclient.core.data.local.BuyerCoordinateManager
import com.example.markhetbuyerclient.core.data.local.LastSessionManager
import com.example.markhetbuyerclient.core.data.local.CropTypeManager
import com.example.markhetbuyerclient.core.data.local.TokenManager
import com.example.markhetbuyerclient.core.data.local.dao.BuyerDao
import com.example.markhetbuyerclient.core.data.local.database.AppDatabase
import com.example.markhetbuyerclient.core.data.networking.CoreDataSource
import com.example.markhetbuyerclient.core.data.networking.HttpClientFactory
import com.example.markhetbuyerclient.core.data.repository.CoreRepositoryImpl
import com.example.markhetbuyerclient.core.domain.CoreRepository
import com.example.markhetbuyerclient.core.presentation.utils.NetworkMonitor
import com.mixpanel.android.mpmetrics.MixpanelAPI
import io.ktor.client.engine.cio.CIO
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
	single { (context: Context) ->
		MixpanelAPI.getInstance(context, BuildConfig.MIXPANEL, false)
	}
	singleOf(::TokenManager)
	singleOf(::CropTypeManager)
	singleOf(::LastSessionManager)
	singleOf(::BuyerCoordinateManager)
	single { HttpClientFactory.create(CIO.create(), get()) }
	single { CoreDataSource(get()) }
	singleOf(::CoreRepositoryImpl).bind<CoreRepository>()
	singleOf(::NetworkMonitor)
	single<AppDatabase>{
		Room.databaseBuilder(
			get(),
			AppDatabase::class.java,
			"app_database"
		)
		.fallbackToDestructiveMigration()
		.build()
	}
	single<BuyerDao> { get<AppDatabase>().buyerDao }
}
