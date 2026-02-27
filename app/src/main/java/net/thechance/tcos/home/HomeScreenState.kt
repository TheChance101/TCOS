package net.thechance.tcos.home

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.vector.ImageVector
import net.thechance.tcos.designsystem.component.generic.BottomNavigationBarTab

import net.thechance.tcos.icons.AllPlants
import net.thechance.tcos.icons.Home
import net.thechance.tcos.icons.HomeFilled
import net.thechance.tcos.icons.MyPlants
import net.thechance.tcos.icons.MyPlantsFilled
import net.thechance.tcos.icons.Search
import net.thechance.tcos.icons.SearchFilled
import net.thechance.tcos.icons.Store
import net.thechance.tcos.icons.StoreFilled


data class HomeScreenState(
    val searchQuery: String = "",
    val filters: List<FilterChipState> = listOf(
        FilterChipState("All", AllPlants, isSelected = true),
        FilterChipState("In door"),
        FilterChipState("Out door"),
        FilterChipState("Balcony"),
    ),

    // the following call for getting fake data is just for preview in tutorial, don't get data here ever!
    val plants: List<Plant> = getPlants("All"),

    val tabs: List<BottomNavigationBarTab> = listOf(
        BottomNavigationBarTab(
            name = "Home",
            icon = Home,
            selectedIcon = HomeFilled
        ),
        BottomNavigationBarTab(
            name = "MyPlants",
            icon = MyPlants,
            selectedIcon = MyPlantsFilled
        ),
        BottomNavigationBarTab(
            name = "Search",
            icon = Search,
            selectedIcon = SearchFilled
        ),
        BottomNavigationBarTab(
            name = "Store",
            icon = Store,
            selectedIcon = StoreFilled
        )
    )
) {
    data class FilterChipState(
        val filterName: String,
        val filterIcon: ImageVector? = null,
        val isSelected: Boolean = false,
    )

    data class Plant(
        val id: Int,
        val name: String,
        @DrawableRes val imageResource: Int,
        val placeType: String,
        val requiredTemperature: String,
        val requiredWaterAmount: String,
    )
}

