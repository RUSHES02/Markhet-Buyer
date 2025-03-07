package enp.oneroot.marketplace.core.presentation.mapper

import android.content.Context
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.home.presentation.modals.CropOptHolderUi
import enp.oneroot.marketplace.home.presentation.modals.MapMarkerUi

/**
 * An interface to transform the domain layer crop to the presentation layer crop.
 * This is made in interface so that the crops retain the polymorphic form.
 * Each crops inherits it and each have the property to transform themselves for the presentation layer.
 */
interface CropTransformer {
	fun toCropOverviewUi(context: Context): CropOverviewUi
	fun toCropHolderUi(context: Context): CropOptHolderUi
	fun toMapMarkerUi(context: Context): MapMarkerUi
}