package com.fabiana.naildesigner.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fabiana.naildesigner.AppointmentViewModel
import com.fabiana.naildesigner.ui.screens.AddAppointmentScreen
import com.fabiana.naildesigner.ui.screens.HomeScreen
import com.fabiana.naildesigner.ui.screens.DetailsScreen

@Composable
fun AppNavHost(vm: AppointmentViewModel) {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "home") {
        composable("home") { HomeScreen(vm, onAdd = { nav.navigate("add") }, onDetails = { id -> nav.navigate("details/$id") }) }
        composable("add") { AddAppointmentScreen(vm, onBack = { nav.popBackStack() }) }
        composable("details/{id}") { back ->
            val id = back.arguments?.getString("id")?.toLongOrNull() ?: 0L
            DetailsScreen(vm, id, onBack = { nav.popBackStack() })
        }
    }
}
