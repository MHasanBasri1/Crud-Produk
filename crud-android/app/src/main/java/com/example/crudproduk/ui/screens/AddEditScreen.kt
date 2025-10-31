package com.example.crudproduk.ui.screens

import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import com.example.crudproduk.ui.MainViewModel
import java.io.File
import java.io.InputStream
import java.io.FileOutputStream

@Composable
fun AddEditScreen(
    vm: MainViewModel,
    onBack: () -> Unit,
    isEdit: Boolean,
    editId: String? = null
) {
    val ctx = LocalContext.current
    var nama by remember { mutableStateOf("") }
    var harga by remember { mutableStateOf("") }
    var fotoUrl by remember { mutableStateOf<String?>(null) }
    var fotoFile by remember { mutableStateOf<File?>(null) }
    var fotoLama by remember { mutableStateOf("") }
    val produkList by vm.produkList.collectAsState()

    // if edit, fill fields from list
    LaunchedEffect(editId, produkList) {
        if (isEdit && editId != null) {
            val p = produkList.find { it.id == editId }
            p?.let {
                nama = it.nama_produk
                harga = it.harga
                fotoUrl = it.foto_url
                fotoLama = it.foto_produk ?: ""
            }
        }
    }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            // copy to cache as File
            val input: InputStream? = ctx.contentResolver.openInputStream(uri)
            input?.let {
                val file = File(ctx.cacheDir, "upload_${System.currentTimeMillis()}.jpg")
                val output = FileOutputStream(file)
                input.copyTo(output)
                output.close()
                input.close()
                fotoFile = file
                fotoUrl = uri.toString()
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(if (isEdit) "Edit Produk" else "Tambah Produk", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama Produk") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = harga, onValueChange = { harga = it }, label = { Text("Harga") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        if (fotoUrl != null) {
            AsyncImage(model = fotoUrl, contentDescription = null, modifier = Modifier.size(120.dp))
            Spacer(Modifier.height(8.dp))
        }
        Button(onClick = { launcher.launch("image/*") }) { Text("Pilih Foto") }
        Spacer(Modifier.height(16.dp))
        Row {
            Button(onClick = {
                if (isEdit && editId != null) {
                    vm.updateProduk(editId, nama, harga, fotoLama, fotoFile) { success ->
                        if (success) onBack()
                    }
                } else {
                    vm.tambahProduk(nama, harga, fotoFile) { success ->
                        if (success) onBack()
                    }
                }
            }) {
                Text(if (isEdit) "Simpan" else "Tambah")
            }
            Spacer(Modifier.width(8.dp))
            OutlinedButton(onClick = onBack) { Text("Batal") }
        }
    }
}
