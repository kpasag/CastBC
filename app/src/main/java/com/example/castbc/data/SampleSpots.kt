package com.example.castbc.data

val sampleSpots = listOf(
    Spot(
        id = 1,
        name = "Green Timbers Lake",
        waterBodyType = WaterBodyType.LAKE,
        waterType = WaterType.FRESH,
        commonSpecies = "Rainbow Trout",
        bestSeasons = "Spring, Fall",
        bestTimeOfDay = "Early morning, Evening",
        isStocked = true,
        tips = "Fish from the docks or shoreline in Green Timbers Urban Forest. Bait under a float works well for stocked trout."
    ),
    Spot(
        id = 2,
        name = "Rice Lake",
        waterBodyType = WaterBodyType.LAKE,
        waterType = WaterType.FRESH,
        commonSpecies = "Rainbow Trout",
        bestSeasons = "Spring, Fall",
        bestTimeOfDay = "Early morning, Evening",
        isStocked = true,
        tips = "Family-friendly lake in the Lower Seymour Conservation Reserve with fishing docks. Arrive early on weekends."
    ),
    Spot(
        id = 3,
        name = "Lafarge Lake",
        waterBodyType = WaterBodyType.LAKE,
        waterType = WaterType.FRESH,
        commonSpecies = "Rainbow Trout",
        bestSeasons = "Spring, Fall",
        bestTimeOfDay = "Early morning, Evening",
        isStocked = true,
        tips = "Urban lake in Town Centre Park, Coquitlam, a short walk from Lafarge Lake-Douglas Station. Try the docks after a stocking."
    ),
    Spot(
        id = 4,
        name = "Ambleside Beach",
        waterBodyType = WaterBodyType.OCEAN,
        waterType = WaterType.TIDAL,
        commonSpecies = "Coho Salmon, Pink Salmon",
        bestSeasons = "Late Summer, Fall",
        bestTimeOfDay = "Early morning, Around high tide",
        isStocked = false,
        tips = "Shore casting near the Capilano River mouth when salmon are returning. Check salmon openings before you go."
    ),
    Spot(
        id = 5,
        name = "Fraser River (Mission)",
        waterBodyType = WaterBodyType.RIVER,
        waterType = WaterType.BOUNDARY,
        commonSpecies = "White Sturgeon, Chum Salmon, Coho Salmon",
        bestSeasons = "Fall",
        bestTimeOfDay = "Early morning, Evening",
        isStocked = false,
        tips = "The tidal boundary on the Fraser is near Mission, so the licence you need depends on where you stand. Sturgeon are catch and release only."
    )
)
