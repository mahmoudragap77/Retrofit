package com.training.retrofit.networking

import com.training.retrofit.model.AyahRespone
import retrofit2.http.GET

interface SurahApiService {
    @GET("262/en.asad")
    suspend fun getAyah(): AyahRespone
}