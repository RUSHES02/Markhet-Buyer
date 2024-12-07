package com.example.markhetbuyerclient.profile.di

import com.example.markhetbuyerclient.profile.data.remote.networking.ProfileDataSource
import com.example.markhetbuyerclient.profile.data.repository.ProfileRepositoryImpl
import com.example.markhetbuyerclient.profile.domain.ProfileRepository
import com.example.markhetbuyerclient.profile.presentation.viewModel.ProfileViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val profileModule = module{
	single{ ProfileDataSource(get()) }
	singleOf(::ProfileRepositoryImpl).bind<ProfileRepository>()
	viewModelOf(::ProfileViewModel)
}