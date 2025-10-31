package com.example.crudproduk.data

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.*

interface ApiService {
    @GET("get_produk.php")
    fun getProduk(): Call<List<Produk>>

    @Multipart
    @POST("insert_produk.php")
    fun insertProduk(
        @Part("nama_produk") nama: RequestBody,
        @Part("harga") harga: RequestBody,
        @Part foto_produk: MultipartBody.Part?
    ): Call<ApiResponse>

    @Multipart
    @POST("update_produk.php")
    fun updateProduk(
        @Part("id") id: RequestBody,
        @Part("nama_produk") nama: RequestBody,
        @Part("harga") harga: RequestBody,
        @Part("foto_lama") foto_lama: RequestBody,
        @Part foto_produk: MultipartBody.Part?
    ): Call<ApiResponse>

    @FormUrlEncoded
    @POST("delete_produk.php")
    fun deleteProduk(@Field("id") id: String): Call<ApiResponse>
}

data class ApiResponse(val status: String?, val message: String?)
