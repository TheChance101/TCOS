package net.thechance.tcos.home

import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import net.thechance.tcos.R
import net.thechance.tcos.designsystem.component.ScreenSkeleton
import net.thechance.tcos.designsystem.component.card.CardItem
import net.thechance.tcos.designsystem.component.chips.Chip
import net.thechance.tcos.designsystem.component.generic.BottomNavigationBar
import net.thechance.tcos.designsystem.component.generic.SectionHeader
import net.thechance.tcos.designsystem.component.generic.TopBar
import net.thechance.tcos.designsystem.component.text.TextField
import net.thechance.tcos.designsystem.semanticToken.defaultDarkColors
import net.thechance.tcos.designsystem.semanticToken.defaultLightColors
import net.thechance.tcos.designsystem.theme.TCOSTheme
import net.thechance.tcos.designsystem.theme.Theme
import net.thechance.tcos.icons.Notification
import net.thechance.tcos.icons.PlantTemp
import net.thechance.tcos.icons.Search
import net.thechance.tcos.icons.WaterDrop

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel()
) {
    val state: HomeScreenState by viewModel.state.collectAsStateWithLifecycle()
    HomeContent(state, viewModel)
}

@Composable
private fun HomeContent(
    state: HomeScreenState,
    listener: HomeScreenInteractionListener
){
    ScreenSkeleton(
        topBar = {
            TopBar(
                title = "Plantina",
                subtitle = "Life in greener live",
                logo = painterResource(R.drawable.app_logo),
                trailingButtonIcon = Notification,
                onClickTrailingButton = listener::onClickNotification
            )
        },
        bottomBar = {
            BottomNavigationBar(
                tabs = state.tabs,
                onTabChange = listener::onClickTab
            )
        }
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(Theme.space.huge),
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(Theme.space.huge),
            horizontalArrangement = Arrangement.spacedBy(Theme.space.medium)
        ) {
            item (span = { GridItemSpan(maxLineSpan)}){
                TextField(
                    text = state.searchQuery,
                    onTextChange = listener::onUpdateSearchText,
                    hint = "Search plants...",
                    leadingIcon = rememberVectorPainter(Search)
                )
            }

            item (span = { GridItemSpan(maxLineSpan)}){
                SectionHeader(
                    sectionTitle = "My plants",
                    buttonCaption = "All",
                    onClickButton = listener::onClickViewAllPlants
                )
            }

            item (span = { GridItemSpan(maxLineSpan)}){
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Theme.space.medium)
                ) {
                    items(state.filters){ filter ->
                        Chip(
                            caption = filter.filterName,
                            icon = filter.filterIcon?.let {  rememberVectorPainter(it) },
                            isSelected = filter.isSelected,
                            onClick = {listener.onClickFilter(filter.filterName)}
                        )
                    }
                }
            }

            items(
                items = state.plants,
                key = { it.id }
            ) { plant ->
                CardItem(
                    image = painterResource(plant.imageResource),
                    title = plant.name,
                    mainLabel = plant.placeType,
                    tag1Text = plant.requiredTemperature,
                    tag1Icon = rememberVectorPainter(PlantTemp),
                    tag2Text = plant.requiredWaterAmount,
                    tag2Icon = rememberVectorPainter(WaterDrop),
                    modifier = Modifier.animateItem()
                )
            }
        }
    }
}


@Preview
@Composable
private fun HomeScreenPreview() {
    TCOSTheme(defaultLightColors) {
        HomeContent(
            state = HomeScreenState(),
            listener = dummyListener
        )
    }
}