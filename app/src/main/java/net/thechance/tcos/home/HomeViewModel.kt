package net.thechance.tcos.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import net.thechance.tcos.designsystem.component.generic.BottomNavigationBarTab

class HomeViewModel: ViewModel(), HomeScreenInteractionListener {

    private val _state: MutableStateFlow<HomeScreenState> = MutableStateFlow(HomeScreenState())
    val state: StateFlow<HomeScreenState> = _state

    init {
        updatePlants(getPlants("All"))
    }

    override fun onUpdateSearchText(newValue: String) {
        _state.update {
            it.copy(searchQuery = newValue)
        }
    }

    override fun onClickFilter(filterKeyword: String) {
        _state.update { oldState ->
            oldState.copy(
                filters = oldState.filters.map { it.copy(isSelected = it.filterName == filterKeyword) }
            )
        }
        updatePlants(getPlants(filterKeyword))
    }

    override fun onClickNotification() {

    }

    override fun onClickTab(tab: BottomNavigationBarTab) {

    }

    override fun onClickViewAllPlants() {

    }

    private fun updatePlants(plants: List<HomeScreenState.Plant>){
        _state.update { it.copy(plants = plants) }
    }


}