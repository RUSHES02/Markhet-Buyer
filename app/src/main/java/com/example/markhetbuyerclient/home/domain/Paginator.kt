package com.example.markhetbuyerclient.home.domain

interface Paginator<Key, Item> {
	suspend fun loadNextItems()
	fun reset()
}