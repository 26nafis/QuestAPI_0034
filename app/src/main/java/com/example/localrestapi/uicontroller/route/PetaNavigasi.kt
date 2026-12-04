package com.example.localrestapi.uicontroller.route

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.localrestapi.uicontroller.view.EntrySiswaScreen
import com.example.localrestapi.uicontroller.view.DetailSiswaScreen
import com.example.localrestapi.uicontroller.view.EditSiswaScreen
import com.example.localrestapi.uicontroller.view.HomeScreen

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = {
                    navController.navigate(DestinasiEntry.route)
                },
                navigateToDetail = { id -> navController.navigate(DestinasiDetail.createRoute(id)) }
            )
        }
        composable(
            route = DestinasiDetail.route,
            arguments = listOf(navArgument(DestinasiDetail.idArg) { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt(DestinasiDetail.idArg) ?: return@composable
            DetailSiswaScreen(
                id = id,
                navigateBack = { navController.popBackStack() },
                navigateToEdit = { editId -> navController.navigate(DestinasiEdit.createRoute(editId)) }
            )
        }
        composable(
            route = DestinasiEdit.route,
            arguments = listOf(navArgument(DestinasiEdit.idArg) { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt(DestinasiEdit.idArg) ?: return@composable
            EditSiswaScreen(id = id, navigateBack = { navController.popBackStack() })
        }
        composable(DestinasiEntry.route) {
            EntrySiswaScreen(
                navigateBack = {
                    navController.navigate(DestinasiHome.route)
                }
            )
        }
    }
}