package enp.oneroot.marketplace.home.presentation.utils

import com.google.android.gms.maps.model.LatLng
import kotlin.math.cos
import kotlin.random.Random

fun offsetLatLngRandom(base: LatLng, maxDistanceKm: Double = 2.0): LatLng {
    // Random offset in kilometers (-maxDistanceKm..+maxDistanceKm)
    val latOffsetKm = Random.nextDouble(-maxDistanceKm, maxDistanceKm)
    val lngOffsetKm = Random.nextDouble(-maxDistanceKm, maxDistanceKm)

    // Convert km to degrees
    val metersPerDegreeLat = 111_320.0
    val metersPerDegreeLng = 111_320.0 * cos(Math.toRadians(base.latitude))

    val newLat = base.latitude + (latOffsetKm * 1000 / metersPerDegreeLat)
    val newLng = base.longitude + (lngOffsetKm * 1000 / metersPerDegreeLng)

    return LatLng(newLat, newLng)
}
