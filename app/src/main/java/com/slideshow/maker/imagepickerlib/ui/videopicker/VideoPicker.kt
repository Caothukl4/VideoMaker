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
import com.slideshow.maker.imagepickerlib.ui.camera.CameraActivity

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
    return if (config.isCameraMode) {
        Intent(context, CameraActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
            putExtra(Constants.EXTRA_CONFIG, config)
        }
    } else {
        Intent(Intent.ACTION_GET_CONTENT).apply {
            type = "video/*"
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE, false)
            addCategory(Intent.CATEGORY_OPENABLE)
        }.let { Intent.createChooser(it, "Select a Video") }
    }
}


@Suppress("DEPRECATION")
fun getVideos(data: Intent?): ArrayList<Video> {
    val videos = ArrayList<Video>()

    if (data != null) {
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
