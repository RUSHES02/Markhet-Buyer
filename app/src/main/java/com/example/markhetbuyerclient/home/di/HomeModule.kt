package com.example.markhetbuyerclient.home.di

import androidx.room.Room
import com.example.markhetbuyerclient.home.data.local.dao.TenderCoconutDao
import com.example.markhetbuyerclient.home.data.local.database.CropDatabase
import com.example.markhetbuyerclient.home.data.remote.networking.HomeDataSource
import com.example.markhetbuyerclient.home.data.repository.HomeRepositoryImpl
import com.example.markhetbuyerclient.home.data.repository.cropsPager
import com.example.markhetbuyerclient.home.domain.HomeRepository
import com.example.markhetbuyerclient.home.presentation.viewModel.HomeViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val homeModule = module{
	single{ HomeDataSource(get()) }
	singleOf(::HomeRepositoryImpl).bind<HomeRepository>()
	viewModelOf(::HomeViewModel)
	
	single<CropDatabase>{
		Room.databaseBuilder(
			get(),
			CropDatabase::class.java,
			"crop_database"
		)
		.fallbackToDestructiveMigration()
		.build()
	}
	
	single<TenderCoconutDao> { get<CropDatabase>().tenderCoconutDao }
//	singleOf(::cropsPager)
}