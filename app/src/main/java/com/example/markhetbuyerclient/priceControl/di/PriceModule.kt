package com.example.markhetbuyerclient.priceControl.di

import com.example.markhetbuyerclient.core.data.local.database.AppDatabase
import com.example.markhetbuyerclient.priceControl.data.local.dao.PriceDao
import com.example.markhetbuyerclient.priceControl.data.remote.networking.PriceDataSource
import com.example.markhetbuyerclient.priceControl.data.repository.PriceRepositoryImpl
import com.example.markhetbuyerclient.priceControl.domain.PriceRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val priceModule = module{
	single { PriceDataSource(get()) }
	singleOf(::PriceRepositoryImpl).bind<PriceRepository>()
//	viewModelOf(::AuthenticationViewModel)
	single<PriceDao> { get<AppDatabase>().priceDao }
	
}