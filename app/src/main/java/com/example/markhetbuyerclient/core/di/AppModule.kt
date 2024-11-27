package com.example.markhetbuyerclient.core.di

import com.example.markhetbuyerclient.core.domain.CoreRepository
import com.example.markhetbuyerclient.MarkhetBuyerApp
import com.example.markhetbuyerclient.authentication.data.remote.networking.AuthDataSource
import com.example.markhetbuyerclient.authentication.data.repository.AuthenticationRepositoryImpl
import com.example.markhetbuyerclient.authentication.domain.AuthenticationRepository
import com.example.markhetbuyerclient.authentication.presentation.viewModel.AuthenticationViewModel
import com.example.markhetbuyerclient.core.data.local.TokenManager
import com.example.markhetbuyerclient.core.data.networking.CoreDataSource
import com.example.markhetbuyerclient.core.data.networking.HttpClientFactory
import com.example.markhetbuyerclient.core.data.repository.CoreRepositoryImpl
import io.ktor.client.engine.cio.CIO
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
	factory {
		val app = androidContext().applicationContext as MarkhetBuyerApp
		app.client
	}
	single { TokenManager(androidContext()) }
	single { HttpClientFactory.create(CIO.create(), get()) }
	single { AuthDataSource(get()) }
	single { CoreDataSource(get()) }
	singleOf(::AuthenticationRepositoryImpl).bind<AuthenticationRepository>()
	singleOf(::CoreRepositoryImpl).bind<CoreRepository>()
	viewModelOf(::AuthenticationViewModel)
}
