package enp.oneroot.marketplace.home.domain

interface Paginator<Key, Item> {
	suspend fun loadNextItems()
	fun reset()
}