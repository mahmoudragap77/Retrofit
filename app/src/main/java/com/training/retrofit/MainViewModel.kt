package com.training.retrofit

import androidx.lifecycle.ViewModel
import com.training.retrofit.model.AyahRespone
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainViewModel : ViewModel() {

    init {
        getAyah()
    }

    private fun getAyah() {
        API.apiService.getAyah().enqueue(object : Callback<AyahRespone>{
            override fun onResponse(call: Call<AyahRespone>, response: Response<AyahRespone>) {
                TODO("Not yet implemented")
            }

            override fun onFailure(call: Call<AyahRespone>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })
    }
}