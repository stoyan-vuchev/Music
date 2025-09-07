package com.stoyanvuchev.musicplayer.presentation.main

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Star
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

val topLevelRoutes = listOf(
    TopLevelRoute(
        name = "Home",
        route = MainNavigation.Home,
        icon = Icons.Rounded.Home
    ),
    TopLevelRoute(
        name = "Library",
        route = MainNavigation.Library,
        icon = Icons.Rounded.Star
    ),
    TopLevelRoute(
        name = "Settings",
        route = MainNavigation.Settings,
        icon = Icons.Rounded.Settings
    )
)

data class TopLevelRoute(
    val name: String,
    val route: MainNavigation,
    val icon: ImageVector
)

@Serializable
sealed class MainNavigation() {

    @Serializable
    data object Graph : MainNavigation()

    @Serializable
    data object Home : MainNavigation()

    @Serializable
    data object Library : MainNavigation()

    @Serializable
    data object Settings : MainNavigation()

    @Serializable
    data object Foo : MainNavigation()

}