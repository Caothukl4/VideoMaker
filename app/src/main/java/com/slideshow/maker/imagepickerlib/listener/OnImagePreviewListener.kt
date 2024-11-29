/*
 * Copyright (C) 2023 Image Picker
 * Author: Nguyen Hoang Lam <hoanglamvn90@gmail.com>
 */

package com.slideshow.maker.imagepickerlib.listener

import com.slideshow.maker.imagepickerlib.model.Image

interface OnImagePreviewListener {
    fun onShowImagePreview(image: Image)
    fun onHideImagePreview()
}