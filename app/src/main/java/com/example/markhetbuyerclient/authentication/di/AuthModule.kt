package com.example.markhetbuyerclient.authentication.di

import com.example.markhetbuyerclient.authentication.data.remote.networking.AuthDataSource
import com.example.markhetbuyerclient.authentication.data.repository.AuthenticationRepositoryImpl
import com.example.markhetbuyerclient.authentication.domain.AuthenticationRepository
import com.example.markhetbuyerclient.authentication.presentation.viewModel.AuthenticationViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val authModule = module{
	single { AuthDataSource(get()) }
	singleOf(::AuthenticationRepositoryImpl).bind<AuthenticationRepository>()
	viewModelOf(::AuthenticationViewModel)
}