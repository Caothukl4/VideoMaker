package com.slideshow.maker.model

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class VideoSampleModel (
    var nameVideo: String,
    var imageRes:Int,
    val videoSource: Int
) : Parcelable