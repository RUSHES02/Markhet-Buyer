package com.example.markhetbuyerclient.core.data.local

import android.content.Context
import android.util.Log
import androidx.core.content.edit
import com.example.markhetbuyerclient.core.domain.CropTypes

class CropTypeManager(
	private val context: Context
) {
	
	private val TAG = "CROP TYPE MANAGER"
	private val sharedPreferences = context.getSharedPreferences(
		CROP_TYPE_MANAGER, Context.MODE_PRIVATE
	)
	
	fun getCropType(): CropTypes {
		val cropType = sharedPreferences.getString(CROP_TYPE, null).apply {
			Log.d(TAG, "getCropType: $this")
		}
		return when (cropType) {
			"TENDER_COCONUT" -> CropTypes.TENDER_COCONUT
			"DRY_COCONUT" -> CropTypes.DRY_COCONUT
			"TURMERIC" -> CropTypes.TURMERIC
			"BANANA" -> CropTypes.BANANA
			else -> CropTypes.TENDER_COCONUT
		}
	}
	
	suspend fun saveCropType(
		cropType: CropTypes,
	) {
		sharedPreferences.edit {
			putString(CROP_TYPE, cropType.toString())
		}
	}

	fun clearCropType() {
		sharedPreferences.edit {
			remove(CROP_TYPE)
			
		}
	}
	
	companion object {
		const val CROP_TYPE_MANAGER = "crop_type_manager"
		const val CROP_TYPE = "crop_type"
		
	}
}