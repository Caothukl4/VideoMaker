package com.slideshow.maker.model

import androidx.annotation.Keep
import com.triple.photo.video.maker.databinding.ItemRecentProjectBinding

class BindingModel {
    @Keep
    class Bindings(
        var videoName: String,
        var binding: ItemRecentProjectBinding
    )
}