package net.thechance.tcos.home

import net.thechance.tcos.R

fun getPlants(filterKeyword: String): List<HomeScreenState.Plant> {
    return if (filterKeyword == "All") {
        allPlants
    } else {
        allPlants.filter { it.placeType == filterKeyword }
    }
}

private val allPlants: List<HomeScreenState.Plant> = listOf(
    HomeScreenState.Plant(
        id = 1,
        name = "Lemon Tree",
        placeType = "Out door",
        imageResource = R.drawable.lemon,
        requiredTemperature = "24°C",
        requiredWaterAmount = "12 L",
    ),
    HomeScreenState.Plant(
        id = 2,
        name = "Jasmine",
        placeType = "Out door",
        imageResource = R.drawable.jasmine,
        requiredTemperature = "20°C",
        requiredWaterAmount = "1.5 L",
    ),
    HomeScreenState.Plant(
        id = 3,
        name = "Mint",
        placeType = "Out door",
        imageResource = R.drawable.mint,
        requiredTemperature = "30°C",
        requiredWaterAmount = "4 L",
    ),
    HomeScreenState.Plant(
        id = 4,
        name = "Succulents Mix",
        placeType = "Balcony",
        imageResource = R.drawable.succulents_mix,
        requiredTemperature = "33°C",
        requiredWaterAmount = "3 L",
    ),
    HomeScreenState.Plant(
        id = 5,
        name = "Succulents Mix",
        placeType = "Out door",
        imageResource = R.drawable.succulents_mix_2,
        requiredTemperature = "24°C",
        requiredWaterAmount = "3 L",
    ),
    HomeScreenState.Plant(
        id = 6,
        name = "Monstera",
        placeType = "In door",
        imageResource = R.drawable.monstera,
        requiredTemperature = "16°C",
        requiredWaterAmount = "3 L",
    )
)