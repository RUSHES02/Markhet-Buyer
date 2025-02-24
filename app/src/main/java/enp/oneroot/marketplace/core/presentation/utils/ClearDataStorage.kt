package enp.oneroot.marketplace.core.presentation.utils

import android.content.Context
import android.util.Log
import java.io.File

fun clearAppData(context: Context) {
	val dataDir = context.applicationInfo.dataDir
	// Delete databases
	val databaseList = context.databaseList()
	for (database in databaseList) {
		Log.d("ClearAppData", "Deleting database: $database")
		context.deleteDatabase(database)
	}
	// Delete shared preferences
	val sharedPreferencesDir = File(dataDir, "shared_prefs")
	if (sharedPreferencesDir.exists() && sharedPreferencesDir.isDirectory) {
		sharedPreferencesDir.listFiles()?.forEach { it.delete() }
	}
	// Delete files
	val filesDir = File(dataDir, "files")
	if (filesDir.exists() && filesDir.isDirectory) {
		filesDir.listFiles()?.forEach { it.delete() }
	}
	// Delete cache
	val cacheDir = context.cacheDir
	if (cacheDir.exists() && cacheDir.isDirectory) {
		cacheDir.listFiles()?.forEach { it.delete() }
	}
}