package com.musaan0129.peakfit.ui.features.equipment

// --- DATASET RESMI STANDAR PENDAKIAN (MDPL) ---

// Kategori: Full Camping (Gunung Tinggi/Menginap)
val campingEquipmentList = listOf(
    // SHELTER & TIDUR
    EquipmentItem("1", "Tenda Dome (Double Layer)", true),
    EquipmentItem("2", "Sleeping Bag (Polar/Dacron)", true),
    EquipmentItem("3", "Matras (Alumunium/Spons)", true),
    EquipmentItem("4", "Tas Carrier (Min. 60L)", true),

    // PAKAIAN & SAFETY
    EquipmentItem("5", "Jaket Gunung (Waterproof)", true),
    EquipmentItem("6", "Sepatu Hiking (Sol Kuat)", true),
    EquipmentItem("7", "Jas Hujan / Ponco", true),
    EquipmentItem("8", "Headlamp (+Baterai Cadangan)", true),
    EquipmentItem("9", "P3K Kit & Obat Pribadi", true),

    // LOGISTIK & MASAK
    EquipmentItem("10", "Air Minum (Min. 3 Liter)", true),
    EquipmentItem("11", "Kompor Portable & Gas", true),
    EquipmentItem("12", "Nesting (Alat Masak)", true),
    EquipmentItem("13", "Logistik (Beras/Lauk)", true),
    EquipmentItem("14", "Survival Kit (Peluit, Korek)", true),

    // OPSIONAL
    EquipmentItem("15", "Powerbank", false),
    EquipmentItem("16", "Trekking Pole", false),
    EquipmentItem("17", "Trash Bag (Wajib Bawa Sampah)", true),
    EquipmentItem("18", "Tisu Basah/Kering", false)
)

// Mapping Data (Simulasi Database)
val dummyEquipmentList = mapOf(
    "1" to campingEquipmentList, // ID 1 = Gede
    "5" to campingEquipmentList  // ID lain pakai ini juga
)