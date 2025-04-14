package com.slideshow.maker.imagepickerlib.model

import android.net.Uri
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Video(
    var uri: Uri,
    var name: String,
    var bucketId: Long = 0,
    var bucketName: String = "",
    var addedDate: Long = 0
) : Parcelable
