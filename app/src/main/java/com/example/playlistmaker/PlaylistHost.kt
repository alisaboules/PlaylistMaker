package com.example.playlistmaker

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun PlaylistHost(
    navController: NavHostController,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit
) {

    fun navigateTo(screen: Screen) {
        navController.navigate(screen.name) {
            launchSingleTop = true
        }
    }

    fun navigateToSearch() = navigateTo(Screen.SEARCH)

    fun navigateToSettings() = navigateTo(Screen.SETTINGS)

    fun navigateBack() {
        if (navController.previousBackStackEntry != null) {
            navController.popBackStack()
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.MAIN.name
    ) {
        composable(Screen.MAIN.name) {
            MainScreen(
                onSearchClick = ::navigateToSearch,
                onSettingsClick = ::navigateToSettings
            )
        }
        composable(Screen.SEARCH.name) {
            SearchScreen(onBackClick = ::navigateBack)
        }
        composable(Screen.SETTINGS.name) {
            SettingsScreen(
                darkTheme = darkTheme,
                onDarkThemeChange = onDarkThemeChange
            )
        }
    }
}
