package com.example.crudproduk.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.crudproduk.data.Produk
import com.example.crudproduk.ui.MainViewModel

@Composable
fun ListScreen(vm: MainViewModel, onAdd: ()->Unit, onEdit: (String)->Unit) {
    val list by vm.produkList.collectAsState()

    LaunchedEffect(Unit) { vm.loadProduk() }

    Scaffold(floatingActionButton = {
        FloatingActionButton(onClick = onAdd) { Text("+") }
    }) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            items(list) { p ->
                Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable { onEdit(p.id ?: "") }) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(model = p.foto_url ?: "", contentDescription = null, modifier = Modifier.size(64.dp))
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(p.nama_produk, style = MaterialTheme.typography.titleMedium)
                            Text("Rp ${p.harga}")
                        }
                        IconButton(onClick = { vm.hapusProduk(p.id ?: "") {} }) {
                            Icon(Icons.Default.Delete, contentDescription = "Hapus")
                        }
                    }
                }
            }
        }
    }
}
