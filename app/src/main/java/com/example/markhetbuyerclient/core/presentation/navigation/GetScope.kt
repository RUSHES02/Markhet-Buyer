package com.example.markhetbuyerclient.core.presentation.navigation

import androidx.navigation.NavHostController
import org.koin.core.context.GlobalContext
import org.koin.core.qualifier.named
import org.koin.core.scope.Scope

fun NavHostController.getOrCreateScope(scopeName: String): Scope {
	val koin = GlobalContext.get()
	return koin.getScopeOrNull(scopeName) ?: koin.createScope(scopeName, named(scopeName))
}