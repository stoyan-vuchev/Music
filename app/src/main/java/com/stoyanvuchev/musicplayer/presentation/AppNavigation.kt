package com.stoyanvuchev.musicplayer.presentation

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import com.stoyanvuchev.musicplayer.presentation.core.ui.ext.Zero
import com.stoyanvuchev.musicplayer.presentation.main.MainNavigation
import com.stoyanvuchev.musicplayer.presentation.main.mainNavigationGraph
import com.stoyanvuchev.musicplayer.presentation.main.topLevelRoutes

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AppNavigation(
    navController: NavHostController
) {


    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.Zero,
        bottomBar = {

            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination by rememberUpdatedState(
                navBackStackEntry?.destination
            )

            val isNavBarVisible by remember(currentDestination) {
                derivedStateOf {
                    topLevelRoutes.any { topLevel ->
                        currentDestination
                            ?.hierarchy
                            ?.any { it.hasRoute(topLevel.route::class) } == true
                    }
                }
            }

            AnimatedVisibility(
                visible = isNavBarVisible,
                enter = fadeIn() + slideInVertically { it * 2 },
                exit = fadeOut() + slideOutVertically { it * 2 }
            ) {

                NavigationBar {

                    topLevelRoutes.forEach { destination ->

                        val selected by remember(currentDestination) {
                            derivedStateOf {
                                currentDestination?.hierarchy?.any {
                                    it.hasRoute(destination.route::class)
                                } == true
                            }
                        }

                        NavigationBarItem(
                            selected = selected,
                            onClick = {

                                if (!selected) {
                                    navController.navigate(destination.route) {
                                        popUpTo<MainNavigation.Home>()
                                        launchSingleTop = true
                                    }
                                }

                            },
                            icon = {

                                Icon(
                                    imageVector = destination.icon,
                                    contentDescription = null
                                )

                            },
                            label = { Text(text = destination.name) }
                        )

                    }

                }

            }

        }
    ) { _ ->

        NavHost(
            modifier = Modifier.fillMaxSize(),
            navController = navController,
            startDestination = MainNavigation.Graph
        ) {

            mainNavigationGraph(navController = navController)

        }

    }

}