package com.slideshow.maker.model

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable
import kotlinx.serialization.Serializer

@Keep
@Parcelize

data class VideoSampleModel  (
    var nameVideo: String,
    var imageRes:Int,
    val videoSource: Int
) : Parcelable