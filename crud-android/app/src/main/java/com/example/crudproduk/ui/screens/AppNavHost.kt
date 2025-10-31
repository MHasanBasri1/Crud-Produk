package com.example.crudproduk.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.crudproduk.ui.MainViewModel

@Composable
fun AppNavHost(vm: MainViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            ListScreen(vm, onAdd = { navController.navigate("add") }, onEdit = { id ->
                navController.navigate("edit/$id")
            })
        }
        composable("add") {
            AddEditScreen(vm, onBack = { navController.popBackStack() }, isEdit = false)
        }
        composable("edit/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            AddEditScreen(vm, onBack = { navController.popBackStack() }, isEdit = true, editId = id)
        }
    }
}
