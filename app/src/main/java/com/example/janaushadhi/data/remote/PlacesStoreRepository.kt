package com.example.janaushadhi.data.remote

import com.google.android.gms.maps.model.LatLng
import com.example.janaushadhi.BuildConfig
import com.example.janaushadhi.data.Store
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL
import java.net.URLEncoder

object PlacesStoreRepository {
    suspend fun fetchNearbyStores(userLocation: LatLng, radiusKm: Double): List<Store> = withContext(Dispatchers.IO) {
        if (BuildConfig.GOOGLE_MAPS_API_KEY.isBlank() || BuildConfig.GOOGLE_MAPS_API_KEY == "YOUR_API_KEY") {
            return@withContext emptyList()
        }

        runCatching {
            val keyword = URLEncoder.encode("Jan Aushadhi Kendra", "UTF-8")
            val nearbyUrl = "https://maps.googleapis.com/maps/api/place/nearbysearch/json" +
                    "?location=${userLocation.latitude},${userLocation.longitude}" +
                    "&radius=${(radiusKm * 1000).toInt()}" +
                    "&keyword=$keyword" +
                    "&key=${BuildConfig.GOOGLE_MAPS_API_KEY}"

            val response = URL(nearbyUrl).readText()
            val json = JSONObject(response)
            val results = json.getJSONArray("results")
            
            val stores = mutableListOf<Store>()
            for (i in 0 until results.length()) {
                val item = results.getJSONObject(i)
                val geometry = item.getJSONObject("geometry")
                val location = geometry.getJSONObject("location")
                val lat = location.getDouble("lat")
                val lng = location.getDouble("lng")
                
                stores.add(
                    Store(
                        id = item.getString("place_id"),
                        name = item.getString("name"),
                        address = item.optString("vicinity", "No address available"),
                        location = LatLng(lat, lng),
                        rating = item.optDouble("rating", 0.0),
                        userRatingsTotal = item.optInt("user_ratings_total", 0)
                    )
                )
            }
            stores
        }.getOrDefault(emptyList())
    }
}
