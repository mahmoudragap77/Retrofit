package com.training.retrofit

import android.annotation.SuppressLint
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.training.retrofit.model.AyahRespone
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.schedulers.Schedulers
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainViewModel : ViewModel() {

    val ayahRespone = MutableLiveData<AyahRespone>()
    init {
        getAyah()
    }

    @SuppressLint("CheckResult")
    private fun getAyah() {
        API.apiService.getAyah().subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                {
                    ayahRespone.postValue(it)
                },
                {
                })
    }
}