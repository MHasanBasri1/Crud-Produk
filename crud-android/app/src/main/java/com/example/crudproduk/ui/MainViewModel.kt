package com.example.crudproduk.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.crudproduk.data.ApiResponse
import com.example.crudproduk.data.Produk
import com.example.crudproduk.data.RetrofitClient
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

class MainViewModel : ViewModel() {

    private val _produkList = MutableStateFlow<List<Produk>>(emptyList())
    val produkList: StateFlow<List<Produk>> = _produkList.asStateFlow()

    private val api = RetrofitClient.instance

    init {
        // 🚀 Auto-refresh data setiap 5 detik
        viewModelScope.launch {
            while (true) {
                loadProduk()
                delay(5000) // refresh setiap 5 detik
            }
        }
    }

    fun loadProduk() {
        viewModelScope.launch {
            api.getProduk().enqueue(object : retrofit2.Callback<List<Produk>> {
                override fun onResponse(
                    call: retrofit2.Call<List<Produk>>,
                    response: retrofit2.Response<List<Produk>>
                ) {
                    if (response.isSuccessful) {
                        _produkList.value = response.body() ?: emptyList()
                    } else {
                        Log.e("API", "getProduk failed: ${response.errorBody()}")
                    }
                }

                override fun onFailure(call: retrofit2.Call<List<Produk>>, t: Throwable) {
                    Log.e("API", "getProduk onFailure: ${t.message}")
                }
            })
        }
    }

    fun tambahProduk(nama: String, harga: String, imageFile: File?, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val namaRB = RequestBody.create("text/plain".toMediaTypeOrNull(), nama)
            val hargaRB = RequestBody.create("text/plain".toMediaTypeOrNull(), harga)
            val imagePart = imageFile?.let {
                val reqFile = it.asRequestBody("image/*".toMediaTypeOrNull())
                MultipartBody.Part.createFormData("foto_produk", it.name, reqFile)
            }

            api.insertProduk(namaRB, hargaRB, imagePart)
                .enqueue(object : retrofit2.Callback<ApiResponse> {
                    override fun onResponse(
                        call: retrofit2.Call<ApiResponse>,
                        response: retrofit2.Response<ApiResponse>
                    ) {
                        onResult(response.isSuccessful && response.body()?.status == "success")
                        loadProduk() // refresh setelah tambah
                    }

                    override fun onFailure(call: retrofit2.Call<ApiResponse>, t: Throwable) {
                        onResult(false)
                    }
                })
        }
    }

    fun updateProduk(
        id: String,
        nama: String,
        harga: String,
        fotoLama: String,
        imageFile: File?,
        onResult: (Boolean) -> Unit
    ) {
        viewModelScope.launch {
            val idRB = RequestBody.create("text/plain".toMediaTypeOrNull(), id)
            val namaRB = RequestBody.create("text/plain".toMediaTypeOrNull(), nama)
            val hargaRB = RequestBody.create("text/plain".toMediaTypeOrNull(), harga)
            val fotoLamaRB = RequestBody.create("text/plain".toMediaTypeOrNull(), fotoLama)
            val imagePart = imageFile?.let {
                val reqFile = it.asRequestBody("image/*".toMediaTypeOrNull())
                MultipartBody.Part.createFormData("foto_produk", it.name, reqFile)
            }

            api.updateProduk(idRB, namaRB, hargaRB, fotoLamaRB, imagePart)
                .enqueue(object : retrofit2.Callback<ApiResponse> {
                    override fun onResponse(
                        call: retrofit2.Call<ApiResponse>,
                        response: retrofit2.Response<ApiResponse>
                    ) {
                        onResult(response.isSuccessful && response.body()?.status == "success")
                        loadProduk() // refresh setelah update
                    }

                    override fun onFailure(call: retrofit2.Call<ApiResponse>, t: Throwable) {
                        onResult(false)
                    }
                })
        }
    }

    fun hapusProduk(id: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            api.deleteProduk(id).enqueue(object : retrofit2.Callback<ApiResponse> {
                override fun onResponse(
                    call: retrofit2.Call<ApiResponse>,
                    response: retrofit2.Response<ApiResponse>
                ) {
                    onResult(response.isSuccessful && response.body()?.status == "success")
                    loadProduk() // refresh setelah hapus
                }

                override fun onFailure(call: retrofit2.Call<ApiResponse>, t: Throwable) {
                    onResult(false)
                }
            })
        }
    }
}
