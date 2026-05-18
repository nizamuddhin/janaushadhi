package com.example.janaushadhi.data

import com.google.android.gms.maps.model.LatLng

data class Store(
    val id: String,
    val name: String,
    val address: String,
    val location: LatLng,
    val rating: Double = 0.0,
    val userRatingsTotal: Int = 0
)
