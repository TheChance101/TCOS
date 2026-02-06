package net.thechance.tcos.home

import net.thechance.tcos.designsystem.component.generic.BottomNavigationBarTab


interface HomeScreenInteractionListener {
    fun onUpdateSearchText(newValue: String)
    fun onClickFilter(filterKeyword: String)
    fun onClickNotification()
    fun onClickTab(tab: BottomNavigationBarTab)
    fun onClickViewAllPlants()
}

val dummyListener: HomeScreenInteractionListener = object : HomeScreenInteractionListener{
    override fun onUpdateSearchText(newValue: String) {

    }

    override fun onClickFilter(filterKeyword: String) {
    }

    override fun onClickNotification() {
        TODO("Not yet implemented")
    }

    override fun onClickTab(tab: BottomNavigationBarTab) {
        TODO("Not yet implemented")
    }

    override fun onClickViewAllPlants() {
        TODO("Not yet implemented")
    }
}