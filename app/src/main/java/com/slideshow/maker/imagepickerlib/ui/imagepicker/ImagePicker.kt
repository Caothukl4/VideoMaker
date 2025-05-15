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
        // Nếu ở chế độ camera, sử dụng camera trực tiếp
        intent = Intent(context, CameraActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
    } else {
        // Nếu là Android 13 trở lên, sử dụng Photo Picker
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Sử dụng Photo Picker cho Android 13+ (API >= 33)
            intent = Intent(MediaStore.ACTION_PICK_IMAGES)
            // Giới hạn chỉ cho chọn ảnh, không chọn video
            intent.type = "image/*"
            if (config.isMultipleMode) {
                intent.putExtra(MediaStore.EXTRA_PICK_IMAGES_MAX, 30) // Set maximum number of images
            } else {
                intent.putExtra(MediaStore.EXTRA_PICK_IMAGES_MAX, 1) // Only one image
            }
            return intent
        } else {
            // Cho phiên bản Android cũ hơn
            intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, config.isMultipleMode)
            intent.addCategory(Intent.CATEGORY_OPENABLE)

            // Bọc trong Intent.createChooser để hiển thị dialog chọn ứng dụng
            return Intent.createChooser(intent, "Select Pictures")
        }
    }
    intent.putExtra(Constants.EXTRA_CONFIG, config)
    return intent
}

private fun createImagePickerTemplate(context: Context, config: ImagePickerConfig): Intent {
    val intent: Intent
    if (config.isCameraMode) {
        // Nếu ở chế độ camera, sử dụng camera trực tiếp
        intent = Intent(context, CameraActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
    } else {
        // Calculate required image count based on music duration
        val maxImageCount = config.getRequiredImageCount()

        // Nếu là Android 13 trở lên, sử dụng Photo Picker
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Sử dụng Photo Picker cho Android 13+ (API >= 33)
            intent = Intent(MediaStore.ACTION_PICK_IMAGES)
            // Giới hạn chỉ cho chọn ảnh, không chọn video
            intent.type = "image/*"
            if (config.isMultipleMode) {
                intent.putExtra(MediaStore.EXTRA_PICK_IMAGES_MAX, maxImageCount) // Use calculated image count
            } else {
                intent.putExtra(MediaStore.EXTRA_PICK_IMAGES_MAX, 1) // Only one image
            }
            return intent
        } else {
            // Cho phiên bản Android cũ hơn
            intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, config.isMultipleMode)
            intent.addCategory(Intent.CATEGORY_OPENABLE)

            // Bọc trong Intent.createChooser để hiển thị dialog chọn ứng dụng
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



