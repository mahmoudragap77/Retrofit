package com.training.retrofit.model


import com.google.gson.annotations.SerializedName

data class AyahRespone(
    @SerializedName("code")
    val code: Int? = null,
    @SerializedName("data")
    val `data`: Data? = null,
    @SerializedName("status")
    val status: String? = null
)