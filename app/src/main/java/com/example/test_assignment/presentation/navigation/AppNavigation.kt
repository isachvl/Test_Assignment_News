package com.example.test_assignment.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.test_assignment.presentation.detail.PublicationUI
import com.example.test_assignment.presentation.list.PublicationListUI

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "publications"
    ) {
        composable("publications") {
            PublicationListUI(
                onPublicationClick = { id ->
                    navController.navigate("publication/$id")
                }
            )
        }

        composable(
            route = "publication/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->

            val id = requireNotNull(backStackEntry.arguments)
                .getLong("id")

            PublicationUI(
                id = id,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
