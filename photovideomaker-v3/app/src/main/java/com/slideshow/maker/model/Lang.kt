package com.slideshow.maker.model

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class Lang(
    @SerializedName("code") val code: String = "",
    @SerializedName("name") val name: String = "",
    @SerializedName("flag") val flag: Int = 0,
    @SerializedName("isChecked") var isChecked: Boolean = false
) : Parcelable