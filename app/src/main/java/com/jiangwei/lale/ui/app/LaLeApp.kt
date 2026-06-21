package com.jiangwei.lale.ui.app

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.jiangwei.lale.ui.history.HistoryScreen
import com.jiangwei.lale.ui.home.HomeScreen
import com.jiangwei.lale.ui.settings.SettingsScreen

@Composable
fun LaLeApp(modifier: Modifier = Modifier) {
    var selectedDestination by rememberSaveable {
        mutableStateOf(TopLevelDestination.Home)
    }

    MainScaffold(
        selectedDestination = selectedDestination,
        onDestinationSelected = { selectedDestination = it },
        modifier = modifier
    )
}

@Composable
fun MainScaffold(
    selectedDestination: TopLevelDestination,
    onDestinationSelected: (TopLevelDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        bottomBar = {
            MainBottomBar(
                selectedDestination = selectedDestination,
                onDestinationSelected = onDestinationSelected
            )
        }
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)
        when (selectedDestination) {
            TopLevelDestination.Home -> HomeScreen(modifier = contentModifier)
            TopLevelDestination.History -> HistoryScreen(modifier = contentModifier)
            TopLevelDestination.Settings -> SettingsScreen(modifier = contentModifier)
        }
    }
}

@Composable
private fun MainBottomBar(
    selectedDestination: TopLevelDestination,
    onDestinationSelected: (TopLevelDestination) -> Unit
) {
    NavigationBar {
        TopLevelDestination.entries.forEach { destination ->
            NavigationBarItem(
                selected = selectedDestination == destination,
                onClick = { onDestinationSelected(destination) },
                icon = { Text(text = destination.iconText) },
                label = { Text(text = destination.label) }
            )
        }
    }
}

enum class TopLevelDestination(
    val label: String,
    val iconText: String
) {
    Home(label = "首页", iconText = "首"),
    History(label = "屎历", iconText = "历"),
    Settings(label = "设置", iconText = "设")
}
