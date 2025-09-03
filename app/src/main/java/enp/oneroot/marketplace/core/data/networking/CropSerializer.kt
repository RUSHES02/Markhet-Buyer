package enp.oneroot.marketplace.core.data.networking

import enp.oneroot.marketplace.home.data.remote.dto.BananaDto
import enp.oneroot.marketplace.home.data.remote.dto.CropDto
import enp.oneroot.marketplace.home.data.remote.dto.DryCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.MazeDto
import enp.oneroot.marketplace.home.data.remote.dto.SunflowerDto
import enp.oneroot.marketplace.home.data.remote.dto.TenderCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.TurmericDto
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonEncoder
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

/**
 * A [Json] instance configured for serializing and deserializing different types of [CropDto] subclasses.
 *
 * This `Json` instance is set up with a `SerializersModule` that handles polymorphic serialization for `CropDto`.
 * It can correctly serialize and deserialize the following concrete `CropDto` implementations:
 * - [TenderCoconutDto]
 * - [DryCoconutDto]
 * - [TurmericDto]
 * - [BananaDto]
 *
 * It is also configured to ignore unknown keys during deserialization, meaning that if the incoming JSON
 * contains fields not present in the target data classes, they will be skipped instead of throwing an error.
 *
 * This instance is created lazily, meaning it will only be initialized the first time it is accessed.
 */
val cropJson: Json by lazy {
	Json {
		serializersModule = SerializersModule {
			polymorphic(CropDto::class) {
				subclass(TenderCoconutDto::class, TenderCoconutDto.serializer())
				subclass(DryCoconutDto::class, DryCoconutDto.serializer())
				subclass(TurmericDto::class, TurmericDto.serializer())
				subclass(BananaDto::class, BananaDto.serializer())
			}
		}
		ignoreUnknownKeys = true
	}
}

object CropDtoSerializer : KSerializer<CropDto> {
	override val descriptor: SerialDescriptor = buildClassSerialDescriptor("CropDto")
	
	/**
	 * Deserializes a JSON object into a concrete `CropDto` subclass based on the presence of specific keys.
	 *
	 * This function acts as a custom deserializer for the `CropDto` sealed class hierarchy. It inspects
	 * the incoming JSON object to determine the specific crop type and then uses the appropriate
	 * `serializer()` for that type to perform the actual deserialization. This is implemented so that the
	 * crops retain their polymorphic property of being a subclass of `CropDto`. This will ensure all the crops
	 * can be handled at a single place efficiently and keep things clean.
	 *
	 * The function expects the input to be a `JsonDecoder` and the encoded object to be a JSON object.
	 * It checks for the presence of specific variety keys ("bananaVariety", "tenderCoconutVariety",
	 * "dryCoconutVariety", "turmericVariety") within the JSON object.  Based on the key found, it
	 * determines the correct `CropDto` subclass (BananaDto, TenderCoconutDto, DryCoconutDto, or TurmericDto).
	 *
	 * If none of the expected variety keys are found, it throws a `SerializationException` indicating an
	 * unknown crop type.
	 *
	 * @param decoder The decoder used to deserialize the JSON data. Must be an instance of `JsonDecoder`.
	 * @return The deserialized `CropDto` object, which will be one of its subclasses (BananaDto, TenderCoconutDto, DryCoconutDto, TurmericDto).
	 * @throws SerializationException If the decoder is not a `JsonDecoder` or if the JSON object does not contain any of the expected variety keys.
	 */
	override fun deserialize(decoder: Decoder): CropDto {
		require(decoder is JsonDecoder) // Ensure we are using a JsonDecoder
		val jsonElement = decoder.decodeJsonElement().jsonObject
		
		return when {
			"bananaVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(BananaDto.serializer(), jsonElement)
			}
			"tenderCoconutVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(TenderCoconutDto.serializer(), jsonElement)
			}
			"dryCoconutVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(DryCoconutDto.serializer(), jsonElement)
			}
			"turmericVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(TurmericDto.serializer(), jsonElement)
			}
			"maizeVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(MazeDto.serializer(), jsonElement)
			}
			"sunflowerVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(SunflowerDto.serializer(), jsonElement)
			}
			else -> {
				throw SerializationException("Unknown crop type")
			}
		}
	}
	
	/**
	 * Serializes a `CropDto` object into a JSON element.
	 *
	 * This function is responsible for handling the serialization of different concrete
	 * implementations of the `CropDto` sealed class (e.g., `BananaDto`, `TenderCoconutDto`,
	 * `DryCoconutDto`, `TurmericDto`). It determines the correct serializer based on the
	 * runtime type of the `value` parameter and then encodes it using the associated serializer.
	 *
	 * @param encoder The `Encoder` instance to use for serialization. This function expects
	 *                a `JsonEncoder`. An exception will be thrown if any other type of
	 *                encoder is provided.
	 * @param value   The `CropDto` object to serialize. This can be any of the concrete
	 *                implementations of the `CropDto` sealed class.
	 * @throws SerializationException If an unknown `CropDto` type is encountered or if
	 *                                the encoder is not a `JsonEncoder`.
	 */
	override fun serialize(encoder: Encoder, value: CropDto) {
		require(encoder is JsonEncoder)
		val jsonElement = when (value) {
			is BananaDto -> encoder.json.encodeToJsonElement(BananaDto.serializer(), value)
			is TenderCoconutDto -> encoder.json.encodeToJsonElement(TenderCoconutDto.serializer(), value)
			is DryCoconutDto -> encoder.json.encodeToJsonElement(DryCoconutDto.serializer(), value)
			is TurmericDto -> encoder.json.encodeToJsonElement(TurmericDto.serializer(), value)
			else -> throw SerializationException("Unknown CropDto type for serialization")
		}
		encoder.encodeJsonElement(jsonElement)
	}
}