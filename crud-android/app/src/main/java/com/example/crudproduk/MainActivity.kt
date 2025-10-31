package com.example.crudproduk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.crudproduk.ui.MainViewModel
import com.example.crudproduk.ui.screens.AppNavHost
import com.example.crudproduk.ui.theme.CrudProdukTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CrudProdukTheme {
                val vm: MainViewModel = viewModel()
                AppNavHost(vm)
            }
        }
    }
}
