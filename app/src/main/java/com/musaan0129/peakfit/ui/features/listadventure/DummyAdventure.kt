package com.musaan0129.peakfit.ui.features.listadventure

import com.musaan0129.peakfit.navigation.NavRoutes

object DummyAdventure {
    //buat dummy doang request nama gunung boleh
    fun getDummyData(): List<Adventure> {
        return listOf(
            Adventure(1, "Guntur", 2500, "22 Oktober 2025", "6 jam 20 menit", 14200, 720,
                AdventureType.CAMP),
            Adventure(2, "Guntur", 2500, "12 Oktober 2025", "6 jam 20 menit", 14200, 720,
                AdventureType.ONE_DAY),
            Adventure(3, "Manglayang", 2500, "2 Oktober 2025", "6 jam 20 menit", 14200, 720,
                AdventureType.CAMP),
            Adventure(4, "Kerenceng", 2500, "30 Oktober 2025", "6 jam 20 menit", 14200, 720,
                AdventureType.ONE_DAY),
            Adventure(5, "Kerenceng", 2500, "17 Oktober 2025", "6 jam 20 menit", 14200, 720,
                AdventureType.CAMP),
        )
    }
}