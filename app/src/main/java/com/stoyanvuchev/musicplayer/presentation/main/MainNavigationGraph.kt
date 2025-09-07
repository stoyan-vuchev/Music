package com.stoyanvuchev.musicplayer.presentation.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation

fun NavGraphBuilder.mainNavigationGraph(
    navController: NavHostController
) = navigation<MainNavigation.Graph>(
    startDestination = MainNavigation.Home
) {

    composable<MainNavigation.Home>(
        content = {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "Home",
                    textAlign = TextAlign.Center
                )

            }

        }
    )

    composable<MainNavigation.Library>(
        content = {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "Library",
                    textAlign = TextAlign.Center
                )

            }

        }
    )

    composable<MainNavigation.Settings>(
        content = {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "Settings",
                    textAlign = TextAlign.Center
                )

            }

        }
    )

    composable<MainNavigation.Foo>(
        content = {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "Foo",
                    textAlign = TextAlign.Center
                )

            }

        }
    )

}