package com.slideshow.maker.model

import android.os.Parcel
import android.os.Parcelable
import androidx.annotation.Keep

@Keep
data class VideoModel(
    var nameVideo: String,
    var timeCreated: Long,
    var pathVideo: String,
    var duration: String,
    var pathImage: String,
    var ratio: Int
) : Parcelable {

    constructor(parcel: Parcel) : this(
        nameVideo = parcel.readString() ?: "",
        timeCreated = parcel.readLong(),
        pathVideo = parcel.readString() ?: "",
        duration = parcel.readString() ?: "",
        pathImage = parcel.readString() ?: "",
        ratio = parcel.readInt()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(nameVideo)
        parcel.writeLong(timeCreated)
        parcel.writeString(pathVideo)
        parcel.writeString(duration)
        parcel.writeString(pathImage)
        parcel.writeInt(ratio)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object {
        @JvmField
        val CREATOR: Parcelable.Creator<VideoModel> = object : Parcelable.Creator<VideoModel> {
            override fun createFromParcel(parcel: Parcel): VideoModel {
                return VideoModel(parcel)
            }

            override fun newArray(size: Int): Array<VideoModel?> {
                return arrayOfNulls(size)
            }
        }
    }
}
