package com.training.retrofit

import com.training.retrofit.model.AyahRespone
import io.reactivex.rxjava3.core.Single
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET


interface SurahApiService {
    @GET("262/en.asad")
    fun getAyah(): Single<AyahRespone>
}
object API {
    private val BASE_URL ="https://api.alquran.cloud/v1/ayah/"
    private val retrofit =Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
        .build()

    val apiService = retrofit.create(SurahApiService::class.java)

}


