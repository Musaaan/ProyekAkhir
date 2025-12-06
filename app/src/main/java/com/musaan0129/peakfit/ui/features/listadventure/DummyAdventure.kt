package com.musaan0129.peakfit.ui.features.listadventure

object DummyAdventure {
    //buat dummy doang request nama gunung boleh
    fun getDummyData(): List<Adventure> {
        return listOf(
            Adventure(1, "Guntur", 2500, "22 Oktober 2025", "3 jam 21 menit","43 menit","50 menit","47 menit","56 menit", 14200, 720,
                AdventureType.CAMP),

        )
    }
}