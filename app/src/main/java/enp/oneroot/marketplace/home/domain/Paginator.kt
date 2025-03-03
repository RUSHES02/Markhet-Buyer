package enp.oneroot.marketplace.home.domain

/**
 * Interface for managing paginated data loading.
 *
 * This interface defines the basic operations for a paginator, allowing to load the next set of items
 * and to reset the pagination state.
 *
 * @param Key The type of the key used for pagination. This could be an index, a cursor, or any other
 *            identifier that determines the starting point of the next page.
 * @param Item The type of the data item being paginated.
 */
interface Paginator<Key, Item> {
	suspend fun loadNextItems()
	fun reset()
}