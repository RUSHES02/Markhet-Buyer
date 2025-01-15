package com.example.markhetbuyerclient.calls.di

import com.example.markhetbuyerclient.calls.data.remote.networking.CallDataSource
import com.example.markhetbuyerclient.calls.data.repository.CallsRepositoryImpl
import com.example.markhetbuyerclient.calls.domain.CallsRepository
import com.example.markhetbuyerclient.calls.presentation.viewModel.CallsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val callsModule = module {
	single { CallDataSource(get()) }
	singleOf(::CallsRepositoryImpl).bind<CallsRepository>()
	viewModelOf(::CallsViewModel)
}