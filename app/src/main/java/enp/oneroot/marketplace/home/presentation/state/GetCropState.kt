package enp.oneroot.marketplace.home.presentation.state

import enp.oneroot.marketplace.home.domain.modal.Crop

/**
 * Represents the state of fetching a specific crop.
 *
 * This data class encapsulates the different states that can occur during the process of retrieving
 * single crop information. It includes flags to indicate whether the fetch operation is in progress,
 * whether it was successful, and the retrieved crop data itself.
 *
 * @param crop The type of crop being fetched. Must conform to the [Crop] interface or class.
 * @property loading A boolean flag indicating whether the crop data is currently being loaded.
 *                    `true` if the operation is in progress, `false` otherwise. Defaults to `false`.
 * @property success A boolean flag indicating whether the crop data was successfully retrieved.
 *                    `true` if the operation was successful, `false` otherwise. Defaults to `false`.
 * @property crop The retrieved crop data. It will be non-null if `success` is `true` and
 *                 the operation was successful, otherwise it will be `null`. Defaults to `null`.
 */
data class GetCropState<crop: Crop> (
	val loading: Boolean = false,
	val success: Boolean = false,
	val crop: crop? = null
)