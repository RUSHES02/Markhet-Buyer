package com.example.markhetbuyerclient.core.data.networking

//import com.example.markhetbuyerclient.home.data.remote.dto.CropDto
//import com.example.markhetbuyerclient.home.data.remote.dto.TenderCoconutDto
//import kotlinx.serialization.json.Json
//import kotlinx.serialization.modules.SerializersModule
//import kotlinx.serialization.modules.polymorphic

//val cropSerializersModule = SerializersModule {
//	polymorphic(CropDto::class) {
//		subclass(TenderCoconutDto::class, TenderCoconutDto.serializer())
//	}
//}
//
//val cropJson = Json {
//	serializersModule = cropSerializersModule
//	classDiscriminator = "cropName"
//	ignoreUnknownKeys = true
//}
