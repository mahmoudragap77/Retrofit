package com.training.retrofit

import android.annotation.SuppressLint
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.training.retrofit.model.AyahRespone
import com.training.retrofit.networking.API
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    val repositery = SurahRepositery()
    val ayahRespone = MutableLiveData<AyahRespone>()
    init {
        getAyah()
    }

    @SuppressLint("CheckResult")
    private fun getAyah() {

        viewModelScope.launch {
            ayahRespone.postValue(repositery.getRandomSurah())
        }
    }
}