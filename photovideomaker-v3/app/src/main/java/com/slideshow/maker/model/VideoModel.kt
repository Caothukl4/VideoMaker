package com.slideshow.maker.model

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class VideoModel(
    var nameVideo: String,
    var timeCreated: Long,
    var pathVideo: String,
    var duration: String,
    var pathImage: String,
    var ratio: Int
) : Parcelable
