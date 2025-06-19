/*
 * Copyright (C) 2023 Image Picker
 * Author: Nguyen Hoang Lam <hoanglamvn90@gmail.com>
 */

@file:JvmName("ImagePicker")

package com.slideshow.maker.imagepickerlib.ui.imagepicker

import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.slideshow.maker.imagepickerlib.helper.Constants
import com.slideshow.maker.imagepickerlib.model.Image
import com.slideshow.maker.imagepickerlib.model.ImagePickerConfig
import com.slideshow.maker.imagepickerlib.ui.camera.CameraActivity

typealias ImagePickerCallback = (ArrayList<Image>) -> Unit

class ImagePickerLauncher(
    private val context: () -> Context,
    private val resultLauncher: ActivityResultLauncher<Intent>
) {
    fun launch(config: ImagePickerConfig = ImagePickerConfig()) {
        val intent = createImagePickerIntent(context(), config)
        resultLauncher.launch(intent)
    }
    fun launcher(config: ImagePickerConfig = ImagePickerConfig()) {
        val intent = createImagePickerTemplate(context(), config)
        resultLauncher.launch(intent)
    }

    companion object {
        fun createIntent(
            context: Context,
            config: ImagePickerConfig = ImagePickerConfig()
        ): Intent {
            return createImagePickerIntent(context, config)
        }
    }
}

private fun createImagePickerIntent(context: Context, config: ImagePickerConfig): Intent {
    val intent: Intent
    if (config.isCameraMode) {
        intent = Intent(context, CameraActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
    } else {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent = Intent(MediaStore.ACTION_PICK_IMAGES)
            intent.type = "image/*"
            if (config.isMultipleMode) {
                intent.putExtra(MediaStore.EXTRA_PICK_IMAGES_MAX, 30)
            } else {
                intent.putExtra(MediaStore.EXTRA_PICK_IMAGES_MAX, 1)
            }
            return intent
        } else {
            intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, config.isMultipleMode)
            intent.addCategory(Intent.CATEGORY_OPENABLE)
            return Intent.createChooser(intent, "Select Pictures")
        }
    }
    intent.putExtra(Constants.EXTRA_CONFIG, config)
    return intent
}

private fun createImagePickerTemplate(context: Context, config: ImagePickerConfig): Intent {
    val intent: Intent
    if (config.isCameraMode) {
        intent = Intent(context, CameraActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
    } else {
        val maxImageCount = config.getRequiredImageCount()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent = Intent(MediaStore.ACTION_PICK_IMAGES)
            intent.type = "image/*"
            if (config.isMultipleMode) {
                intent.putExtra(MediaStore.EXTRA_PICK_IMAGES_MAX, maxImageCount)
            } else {
                intent.putExtra(MediaStore.EXTRA_PICK_IMAGES_MAX, 1)
            }
            return intent
        } else {
            intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, config.isMultipleMode)
            intent.addCategory(Intent.CATEGORY_OPENABLE)
            return Intent.createChooser(intent, "Select Pictures")
        }
    }
    intent.putExtra(Constants.EXTRA_CONFIG, config)
    return intent
}

@Suppress("DEPRECATION")
fun getImages(data: Intent?): ArrayList<Image> {
    val images = ArrayList<Image>()

    if (data != null) {
        // Xử lý khi người dùng chọn nhiều ảnh (clipData)
        val clipData = data.clipData
        if (clipData != null) {
            for (i in 0 until clipData.itemCount) {
                val uri = clipData.getItemAt(i).uri
                images.add(Image(
                    uri = uri,
                    name = "",
                    bucketId = 0,
                    bucketName = "",
                    addedDate = 0
                ))
            }
        }
        // Xử lý khi người dùng chỉ chọn một ảnh (data)
        else if (data.data != null) {
            val uri = data.data!!
            images.add(Image(
                uri = uri,
                name = "",
                bucketId = 0,
                bucketName = "",
                addedDate = 0
            ))
        }
    }
    return images
}

@JvmOverloads
fun ComponentActivity.registerImagePicker(
    context: () -> Context = { this },
    callback: ImagePickerCallback
): ImagePickerLauncher {
    return ImagePickerLauncher(context, createLauncher(callback))
}

@JvmOverloads
fun Fragment.registerImagePicker(
    context: () -> Context = { requireContext() },
    callback: ImagePickerCallback
): ImagePickerLauncher {
    return ImagePickerLauncher(context, createLauncher(callback))
}

private fun ComponentActivity.createLauncher(callback: ImagePickerCallback): ActivityResultLauncher<Intent> {
    return registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        val images = getImages(it.data)
        callback(images)
    }
}

private fun Fragment.createLauncher(callback: ImagePickerCallback): ActivityResultLauncher<Intent> {
    return registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        val images = getImages(it.data)
        callback(images)
    }
}



