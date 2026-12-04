package com.example.castbc.data

data class LearnTopic(val title: String, val body: String)

val speciesTopics = listOf(
    LearnTopic(
        "Rainbow Trout",
        "The most stocked fish in Lower Mainland lakes. Look for them near drop-offs and inflows in spring and fall when the water is cool."
    ),
    LearnTopic(
        "Cutthroat Trout",
        "Named for the red slash under the jaw. Found in lakes, streams and estuaries. Often feeds close to shore and around cover."
    ),
    LearnTopic(
        "Coho Salmon",
        "Returns to rivers from late summer into fall. Aggressive biters that often hit spinners and spoons. Check openings before keeping any salmon."
    ),
    LearnTopic(
        "Chum and Pink Salmon",
        "Pinks return in odd-numbered years and chum in the fall. Both are common in the Fraser system and near river mouths."
    ),
    LearnTopic(
        "White Sturgeon",
        "The largest freshwater fish in North America. In the Fraser it is catch and release only and needs heavy gear and careful handling."
    )
)

val techniqueTopics = listOf(
    LearnTopic(
        "Bait under a float",
        "Suspend worms or dough bait under a bobber. Simple and effective for stocked trout from docks and shore."
    ),
    LearnTopic(
        "Spinners and spoons",
        "Cast and retrieve a small spinner or spoon. Vary the speed and depth until fish respond. Works for trout and salmon."
    ),
    LearnTopic(
        "Fly fishing",
        "Use chironomid or leech patterns on lakes in spring. Fish slowly near the bottom and watch the line for small takes."
    ),
    LearnTopic(
        "Catch and release",
        "Use barbless hooks, keep the fish in the water when you can, wet your hands and release it quickly facing into the current."
    )
)

val licenceTopics = listOf(
    LearnTopic(
        "Freshwater licence (provincial)",
        "Needed for lakes, rivers and streams. Bought online from the Province of BC. Retaining salmon in fresh water also needs a conservation surcharge stamp."
    ),
    LearnTopic(
        "Tidal licence (federal)",
        "The BC Tidal Waters Sport Fishing Licence from Fisheries and Oceans Canada is needed for salt water and tidal river sections. Keeping salmon needs a salmon conservation stamp."
    ),
    LearnTopic(
        "Tidal boundaries",
        "Some rivers change from tidal to fresh water at a marked point. The licence you need depends on which side of the boundary you fish. Check the signs and the current regulations."
    )
)
