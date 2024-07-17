package com.training.retrofit

import com.training.retrofit.networking.API

class SurahRepositery {

    suspend fun getRandomSurah() = API.apiService.getAyah()
}