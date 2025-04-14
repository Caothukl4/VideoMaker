@file:JvmName("VideoPicker")

package com.slideshow.maker.imagepickerlib.ui.videopicker

import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.slideshow.maker.imagepickerlib.helper.Constants
import com.slideshow.maker.imagepickerlib.model.Video
import com.slideshow.maker.imagepickerlib.model.VideoPickerConfig

typealias VideoPickerCallback = (ArrayList<Video>) -> Unit

class VideoPickerLauncher(
    private val context: () -> Context,
    private val resultLauncher: ActivityResultLauncher<Intent>
) {
    fun launch(config: VideoPickerConfig = VideoPickerConfig()) {
        val intent = createVideoPickerIntent(context(), config)
        resultLauncher.launch(intent)
    }

    companion object {
        fun createIntent(
            context: Context,
            config: VideoPickerConfig = VideoPickerConfig()
        ): Intent {
            return createVideoPickerIntent(context, config)
        }
    }
}

private fun createVideoPickerIntent(context: Context, config: VideoPickerConfig): Intent {
    val intent: Intent
    if (config.isCameraMode) {
        // Chế độ camera, mở máy ảnh quay video
        intent = Intent(MediaStore.ACTION_VIDEO_CAPTURE)
    } else {
        intent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Android 13+ dùng ACTION_PICK_IMAGES
            Intent(MediaStore.ACTION_PICK_IMAGES).apply {
                type = "video/*"
                // Chỉ cho phép chọn 1 video
                putExtra(MediaStore.EXTRA_PICK_IMAGES_MAX, 1)
            }
        } else {
            // Android < 13 dùng ACTION_PICK
            Intent(Intent.ACTION_PICK, MediaStore.Video.Media.EXTERNAL_CONTENT_URI).apply {
                type = "video/*"
                // Chỉ cho phép chọn 1 video
                putExtra(Intent.EXTRA_ALLOW_MULTIPLE, false)
            }
        }
    }

    intent.putExtra(Constants.EXTRA_CONFIG, config)
    return intent
}

@Suppress("DEPRECATION")
fun getVideos(data: Intent?): ArrayList<Video> {
    val videos = ArrayList<Video>()

    if (data != null) {
        // Chỉ cho phép chọn một video
        data.data?.let { uri ->
            videos.add(Video(
                uri = uri,
                name = "",
                bucketId = 0,
                bucketName = "",
                addedDate = 0
            ))
        }
    }

    return videos
}

@JvmOverloads
fun ComponentActivity.registerVideoPicker(
    context: () -> Context = { this },
    callback: VideoPickerCallback
): VideoPickerLauncher {
    return VideoPickerLauncher(context, createVideoLauncher(callback))
}

@JvmOverloads
fun Fragment.registerVideoPicker(
    context: () -> Context = { requireContext() },
    callback: VideoPickerCallback
): VideoPickerLauncher {
    return VideoPickerLauncher(context, createVideoLauncher(callback))
}

private fun ComponentActivity.createVideoLauncher(callback: VideoPickerCallback): ActivityResultLauncher<Intent> {
    return registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        val videos = getVideos(it.data)
        callback(videos)
    }
}

private fun Fragment.createVideoLauncher(callback: VideoPickerCallback): ActivityResultLauncher<Intent> {
    return registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        val videos = getVideos(it.data)
        callback(videos)
    }
}
