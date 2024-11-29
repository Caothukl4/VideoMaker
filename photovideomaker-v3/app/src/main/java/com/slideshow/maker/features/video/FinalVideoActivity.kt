package com.slideshow.maker.features.video

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.ViewTreeObserver
import android.widget.MediaController
import android.widget.SeekBar
import android.widget.Toast
import com.slideshow.maker.ads.reward.RewardManage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.WorkingManager
import com.slideshow.maker.dialog.LoadingDialogApp
import com.slideshow.maker.ex.getParcelable
import com.slideshow.maker.features.project.MyProjectViewModel
import com.slideshow.maker.features.widget.cropvideoview.MediaPlayerListener
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.remote.FbRemoteConfig.remoteConfig
import com.slideshow.maker.utils.FileUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityFinalVideoBinding
import io.reactivex.Observable
import io.reactivex.schedulers.Schedulers
import java.io.File
import java.io.IOException
import java.util.concurrent.TimeUnit

class FinalVideoActivity : BaseActivity<ActivityFinalVideoBinding, MyProjectViewModel>() {
    private var videoUri: Uri? = null
    private var video: VideoModel? = null
    private val handler = Handler(Looper.getMainLooper())
    private var totalDuration: String? = null

    override fun initView() {
        showVideo()
    }

    private fun showVideo() {
        video = getParcelable()
        Log.d("ShowVideo", "Video: $video")
        videoUri = Uri.parse(video?.pathVideo)
        binding.title.text = video?.nameVideo

        video?.let {
            binding.videoView.viewTreeObserver.addOnGlobalLayoutListener(object :
                ViewTreeObserver.OnGlobalLayoutListener {
                override fun onGlobalLayout() {
                    val widthInPixels = binding.videoView.width
                    binding.videoView.viewTreeObserver.removeOnGlobalLayoutListener(this)
                    updateVideoView(widthInPixels)
                }
            })
        }
    }

    private fun updateVideoView(widthInPixels: Int) {
        video?.let {
            val mediaController = MediaController(this)
            mediaController.setAnchorView(binding.videoView)

            // Set data source for video
            binding.videoView.setDataSource(videoUri?.toString())
            binding.videoView.requestFocus()

            // Set up listener for video preparation
            binding.videoView.setListener(object : MediaPlayerListener {
                override fun onVideoPrepared() {
                    val videoDuration = binding.videoView.duration
                    Log.d("VideoPrepared", "Video Duration: $videoDuration")

                    // Check if video duration is greater than 0
                    if (videoDuration > 0) {
                        totalDuration = String.format(
                            "%02d:%02d",
                            TimeUnit.MILLISECONDS.toMinutes(videoDuration.toLong()),
                            TimeUnit.MILLISECONDS.toSeconds(videoDuration.toLong()) -
                                    TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(videoDuration.toLong()))
                        )

                        runOnUiThread {
                            binding.textDuration.text = "00:00 / $totalDuration"
                            binding.textAllDuration.text = totalDuration
                        }
                    } else {
                        Log.e("VideoError", "Unable to get video duration.")
                    }

                    updateSeekBar() // Start updating the SeekBar once video is prepared
                }

                override fun onVideoEnd() {
                    runOnUiThread {
                        binding.videoView.seekTo(0)
                        binding.seekbarVideo.progress = 0
                        binding.playVideo.setImageResource(R.drawable.ic_play_video_view)
                    }
                }

                override fun onError(e: Exception?) {
                    Toast.makeText(this@FinalVideoActivity, "Error playing video", Toast.LENGTH_SHORT).show()
                }
            })

            // Set up SeekBar change listener
            binding.seekbarVideo.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                    if (fromUser) {
                        binding.videoView.seekTo(progress) // Update video position when user moves SeekBar
                    }
                }

                override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            })

            binding.playVideo.setOnClickListener {
                if (binding.videoView.isPlaying) {
                    pauseMedia()
                } else {
                    binding.videoView.play(binding.seekbarVideo.progress)
                }
                binding.playVideo.setImageResource(if (binding.videoView.isPlaying) R.drawable.ic_pause_video else R.drawable.ic_play_video_view)
            }

            binding.videoView.play() // Start playback immediately
            binding.playVideo.setImageResource(R.drawable.ic_pause_video) // Set to pause icon
        }
    }



    private fun updateSeekBar() {
        handler.postDelayed({
            if (binding.videoView.isPlaying) {
                val currentPosition = binding.videoView.currentPosition
                val videoDuration = binding.videoView.duration

                // Kiểm tra giá trị duration của video
                Log.d("SeekBarUpdate", "Current Position: $currentPosition, Duration: $videoDuration")

                if (videoDuration > 0) {
                    val currentDuration = String.format(
                        "%02d:%02d",
                        TimeUnit.MILLISECONDS.toMinutes(currentPosition.toLong()),
                        TimeUnit.MILLISECONDS.toSeconds(currentPosition.toLong()) -
                                TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(currentPosition.toLong()))
                    )

                    runOnUiThread {
                        binding.textDuration.text = "$currentDuration / $totalDuration"
                        binding.seekbarVideo.max = videoDuration
                        binding.seekbarVideo.progress = currentPosition
                    }
                }
                handler.postDelayed({ updateSeekBar() }, 1000) // Update every second
            }
        }, 1000)
    }


    override fun onPause() {
        super.onPause()
        pauseMedia()
    }

    private fun pauseMedia() {
        if (binding.videoView.isPlaying) {
            binding.videoView.pause()
            binding.playVideo.setImageResource(R.drawable.ic_play_video_view)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        binding.videoView.release() // Ensure video resources are released
        handler.removeCallbacksAndMessages(null) // Stop all pending posts of the handler
    }

    private fun shareMore(path: String?, str2: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "video/*"
            putExtra(Intent.EXTRA_SUBJECT, video?.nameVideo)
            putExtra(Intent.EXTRA_TITLE, str2)
            putExtra(Intent.EXTRA_STREAM, Uri.parse(path))
            addFlags(Intent.FLAG_ACTIVITY_NEW_DOCUMENT)
        }
        startActivity(Intent.createChooser(intent, getString(R.string.share_this)))
    }

    @SuppressLint("MissingSuperCall")
    @Deprecated("Deprecated in Java", ReplaceWith("WorkingManager.goToBackHome()", "com.app.maker.base.WorkingManager"))
    override fun onBackPressed() {
        WorkingManager.goToBackHome()
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        if (!remoteConfig.isNativeResult) {
            binding.itemAds.removeAllViews()
        }
        if (remoteConfig.isRewardSaveVideo) {
            RewardManage.getInstance().onReset()
            RewardManage.getInstance().loadVideoAds(this, getString(R.string.key_ads_reward_download))
        }
    }

    override fun onResume() {
        super.onResume()
        if (remoteConfig.isNativeResult) {
            binding.bannerNative.loadAds()
        }
    }
}
