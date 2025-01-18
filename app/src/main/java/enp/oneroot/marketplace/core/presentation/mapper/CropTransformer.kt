package enp.oneroot.marketplace.core.presentation.mapper

import android.content.Context
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.home.presentation.modals.FarmOptHolderUi
import enp.oneroot.marketplace.home.presentation.modals.MapMarkerUi

interface CropTransformer {
	fun toCropOverviewUi(context: Context): CropOverviewUi
	fun toCropHolderUi(context: Context): FarmOptHolderUi
	fun toMapMarkerUi(context: Context): MapMarkerUi
}