package enp.oneroot.marketplace.orders.di

import enp.oneroot.marketplace.orders.data.remote.networking.OrdersDataSource
import enp.oneroot.marketplace.orders.data.repository.OrdersRepositoryImpl
import enp.oneroot.marketplace.orders.domain.OrdersRepository
import enp.oneroot.marketplace.orders.presentation.viewmodel.OrdersViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val ordersModule = module {
    single { OrdersDataSource(get()) }
    singleOf(::OrdersRepositoryImpl).bind<OrdersRepository>()
    viewModelOf(::OrdersViewModel)
}