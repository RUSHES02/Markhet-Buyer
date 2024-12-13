package com.example.markhetbuyerclient.home.data.local.mapper

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class StringListConverter {
	
	@TypeConverter
	fun fromStringList(value: String): List<String> {
		val listType = object : TypeToken<List<String>>() {}.type
		return Gson().fromJson(value, listType)
	}
	
	@TypeConverter
	fun toStringList(list: List<String>): String {
		return Gson().toJson(list)
	}
}