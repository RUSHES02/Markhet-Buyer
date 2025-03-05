package enp.oneroot.marketplace.home.presentation.state

import enp.oneroot.marketplace.home.domain.modal.Crop

/**
 * Represents the state of fetching a list of crops.
 *
 * This data class encapsulates the various states that can occur during the process
 * of retrieving a list of crops in pagination, such as loading, success, failure, and pagination.
 *
 * @param crop The type of crop being fetched, constrained by the [Crop] interface/class.
 * @property loading True if the initial data is being loaded, false otherwise.  Deprecated: use `isLoading` instead.
 * @property success True if the data fetching was successful, false otherwise.
 * @property crops The list of crops fetched. It's an empty list if no crops were found or if an error occurred.
 * @property isLoading True if data is currently being loaded (e.g., during pagination), false otherwise.
 * @property error An optional error message that occurred during the fetching process. Null if no error.
 * @property endReached True if the end of the data has been reached, false otherwise. Used for pagination.
 * @property page The current page number. Used for pagination. Starts at 1.
 */
data class GetCropListState<crop: Crop> (
	val loading: Boolean = false,
	val success: Boolean = false,
	val crops: List<crop> = emptyList(),
	val isLoading: Boolean = false,
	val error: String? = null,
	val endReached: Boolean = false,
	val page: Int = 1
)