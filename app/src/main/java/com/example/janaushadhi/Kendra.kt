package com.example.janaushadhi

import com.google.android.gms.maps.model.LatLng

data class Kendra(
    val id: String,
    val name: String,
    val address: String,
    val location: LatLng,
    val contact: String
)

val mockKendras = listOf(
    Kendra(
        "1",
        "Jan Aushadhi Kendra - Sector 62",
        "Shop No. 5, Ground Floor, Sector 62, Noida, Uttar Pradesh 201309",
        LatLng(28.6210, 77.3639),
        "0120-1234567"
    ),
    Kendra(
        "2",
        "Jan Aushadhi Kendra - Indirapuram",
        "Plot No. 10, Shakti Khand 2, Indirapuram, Ghaziabad, Uttar Pradesh 201014",
        LatLng(28.6365, 77.3598),
        "0120-7654321"
    ),
    Kendra(
        "3",
        "Jan Aushadhi Kendra - Vaishali",
        "Sector 4, Vaishali, Ghaziabad, Uttar Pradesh 201010",
        LatLng(28.6465, 77.3398),
        "0120-9876543"
    ),
    Kendra(
        "4",
        "Jan Aushadhi Kendra - Noida Sector 15",
        "Metro Station Road, Sector 15, Noida, Uttar Pradesh 201301",
        LatLng(28.5833, 77.3167),
        "0120-2223334"
    ),
    Kendra(
        "5",
        "Jan Aushadhi Kendra - Connaught Place",
        "Radial Road 1, Block House, Connaught Place, New Delhi 110001",
        LatLng(28.6304, 77.2177),
        "011-23456789"
    ),
    Kendra(
        "6",
        "Jan Aushadhi Kendra - Laxmi Nagar",
        "Main Vikas Marg, Near Metro Station, Laxmi Nagar, Delhi 110092",
        LatLng(28.6304, 77.2777),
        "011-99887766"
    ),
    Kendra(
        "7",
        "Jan Aushadhi Kendra - Dwarka",
        "Sector 10, Near DDA Market, Dwarka, New Delhi 110075",
        LatLng(28.5815, 77.0594),
        "011-55443322"
    )
)
