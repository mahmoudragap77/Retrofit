package com.training.retrofit

import com.training.retrofit.model.AyahRespone
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET


object API {
    private val BASE_URL ="https://api.alquran.cloud/v1/ayah/"
    private val retrofit =Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService = retrofit.create(SurahApiService::class.java)

}

interface SurahApiService {
    @GET("262/en.asad")
    fun getAyah(): Call<AyahRespone>
}
