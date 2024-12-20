package com.slideshow.maker.features.video

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.view.ViewTreeObserver
import android.widget.LinearLayout
import android.widget.MediaController
import android.widget.SeekBar
import android.widget.Toast
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.slideshow.maker.ads.reward.RewardManage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.WorkingManager
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.dialog.LoadingDialogApp
import com.slideshow.maker.ex.getParcelable
import com.slideshow.maker.features.widget.cropvideoview.MediaPlayerListener
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.remote.FbRemoteConfig.remoteConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad

import com.slideshow.maker.utils.FileUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityDownloadVideoBinding
import io.reactivex.Observable
import io.reactivex.schedulers.Schedulers
import java.io.File
import java.io.IOException
import java.util.concurrent.TimeUnit


class DownloadVideoActivity : BaseActivity<ActivityDownloadVideoBinding, NoneViewModel>() {
    private var videoUri: Uri? = null
    private var video: VideoModel? = null

    override fun initData() {
        video = getParcelable()
        binding.title.text = video?.nameVideo ?: ""
    }


    private fun moveFile(sourceFile: File?): Observable<Boolean> {
        return Observable.create { emitter ->
            try {
                FileUtils.moveFileNew(sourceFile)
                emitter.onNext(true) // Emit true if move was successful
                emitter.onComplete()
            } catch (e: IOException) {
                emitter.onError(e)
            }
        }.subscribeOn(Schedulers.io())
    }

    @SuppressLint("CheckResult")
    override fun initListener() {
        binding.back.setOnClickListener { finish() }
        binding.llDownload.setOnClickListener {

            RewardManage.getInstance().showVideoAdsRewarded(this) {
                val loadingDialogApp = LoadingDialogApp()
                loadingDialogApp.show(supportFragmentManager, LoadingDialogApp::class.java.name)
                Thread.sleep(300L)
                val file = video?.pathVideo?.let { path -> File(path) }
                moveFile(file).subscribe({ _: Boolean ->
                    println(
                        "Download video successfully"
                    )
                    runOnUiThread {
                        Toast.makeText(this, "Download video successfully", Toast.LENGTH_SHORT)
                            .show()
                        loadingDialogApp.dismissAllowingStateLoss()
                    }

                }, { error: Throwable ->
                    System.err.println(
                        "Download video error" + error.message
                    )
                    runOnUiThread {
                        Toast.makeText(this, "Download video error", Toast.LENGTH_SHORT).show()
                        loadingDialogApp.dismissAllowingStateLoss()
                    }
                })
            }
        }
        binding.share.setOnClickListener {
            video?.pathVideo?.let { path -> shareMore(getString(R.string.app_name_string), path) }
        }
//        "com.google.android.gm", // Gmail
//        "com.facebook.orca", // Facebook Messenger
//        "com.facebook.katana", // Facebook
//        "com.instagram.android", // Instagram
//        "com.twitter.android" // Twitter
        binding.shareFace.setOnClickListener {
            shareVideo("com.facebook.orca")
        }

        binding.shareMail.setOnClickListener {
            shareVideo("com.google.android.gm")
        }
        binding.shareInstagram.setOnClickListener {
            shareVideo("com.instagram.android")
        }
        binding.shareTwitter.setOnClickListener {
            shareVideo("com.twitter.android")
        }
        binding.shareFaceBook.setOnClickListener {
            shareVideo("com.facebook.katana")
        }
    }

    private fun shareVideo(pathPackage: String) {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            // Set the MIME type of the content to be shared
            type = "video/*"
            // Set the URI of the video to be shared
            putExtra(Intent.EXTRA_STREAM, Uri.parse(video?.pathVideo))
            // Add flags to grant read permission to the receiver of the intent
            flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
        }

        // Specify the list of packages to which you want to share the video
        val targetPackages = listOf(
            pathPackage
        )


        // Filter out only the packages that are installed on the device
        val validPackages = targetPackages.filter {
            packageManager.getLaunchIntentForPackage(it) != null
        }

        // Create chooser dialog to let user select the desired app to share the video
        val chooserIntent = Intent.createChooser(shareIntent, "Share Video")

        // Add intents for specific apps
        validPackages.forEach { packageName ->
            val packageIntent = Intent(shareIntent).apply {
                setPackage(packageName)
            }
            chooserIntent.putExtra(Intent.EXTRA_INITIAL_INTENTS, arrayOf(packageIntent))
        }

        // Start the chooser dialog
        startActivity(chooserIntent)
    }

    private fun shareMore(path: String?, str2: String) {
        val intent = Intent("android.intent.action.SEND")
        intent.setType("video/*")
        intent.putExtra("android.intent.extra.SUBJECT", video?.nameVideo)
        intent.putExtra("android.intent.extra.TITLE", str2)
        intent.putExtra("android.intent.extra.STREAM", Uri.parse(path))
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_DOCUMENT)
        startActivity(
            Intent.createChooser(
                intent, getString(R.string.share_this)
            )
        )
    }

    override fun initView() {
        showVideo()
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        if (!remoteConfig.isNativeResult) {
            binding.itemAds.removeAllViews()
        }
        if (find_remoteConfig_ad(AdConfig.REWARD_SAVE_VIDEO).isOn) {
            RewardManage.getInstance().onReset()
//            RewardManage.getInstance().loadVideoAds(this, getString(R.string.key_ads_reward_download))
        }
    }

    override fun onResume() {
        super.onResume()
        if (remoteConfig.isNativeResult) {
//            binding.bannerNative.loadAds()
        }
    }

    private fun showVideo() {
        video = getParcelable()
        videoUri = Uri.parse(video?.pathVideo)
        binding.title.text = video?.nameVideo
        video?.let {
            binding.videoView.viewTreeObserver.addOnGlobalLayoutListener(object :
                ViewTreeObserver.OnGlobalLayoutListener {
                override fun onGlobalLayout() {
                    // Get the width of the ImageView after it has been laid out
                    val widthInPixels = binding.videoView.width
                    println("Width of the ImageView: $widthInPixels pixels")
                    // Remove the listener to avoid multiple calls
                    binding.videoView.viewTreeObserver.removeOnGlobalLayoutListener(this)
                    updateVideoView(widthInPixels)
                }
            })
        }
    }

    private fun updateVideoView(widthInPixels: Int) {
        video?.let {
            when (it.ratio) {
                11 -> {
                    val layoutParams = LinearLayout.LayoutParams(widthInPixels, widthInPixels)
                    binding.videoView.layoutParams = layoutParams
                }

                34 -> {
                    val layoutParams =
                        LinearLayout.LayoutParams(widthInPixels, widthInPixels * 4 / 3)
                    binding.videoView.layoutParams = layoutParams
                }

                43 -> {
                    val layoutParams =
                        LinearLayout.LayoutParams(widthInPixels, widthInPixels * 3 / 4)
                    binding.videoView.layoutParams = layoutParams
                }

                169 -> {
                    val layoutParams =
                        LinearLayout.LayoutParams(widthInPixels, widthInPixels * 9 / 16)
                    binding.videoView.layoutParams = layoutParams
                }

                916 -> {
                    val layoutParams =
                        LinearLayout.LayoutParams(widthInPixels, widthInPixels * 9 / 16)
                    binding.videoView.layoutParams = layoutParams
                }
            }
            val mediaController2 = MediaController(this)
            mediaController2.setAnchorView(binding.videoView)
            binding.videoView.setDataSource(video?.pathVideo)
            binding.videoView.requestFocus()
            binding.videoView.setListener(object : MediaPlayerListener {
                override fun onVideoPrepared() {
                    binding.seekbarVideo.max = binding.videoView.duration
                    System.out.println("XXXXXX" + binding.videoView.videoWidth + "----" + binding.videoView.videoHeight)
                }

                override fun onVideoEnd() {
                    runOnUiThread {
                        binding.videoView.seekTo(0)
                        binding.seekbarVideo.progress = 0
                        binding.playVideo.setImageResource(R.drawable.ic_play_video_view)
                    }
                }

                override fun onError(e: Exception?) {

                }
            })

            binding.seekbarVideo.setOnSeekBarChangeListener(object :
                SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(
                    seekBar: SeekBar?, progress: Int, fromUser: Boolean
                ) {
                    if (fromUser) {
                        // If the change is initiated by the user, seek to the selected position
                        onSeekBarChanged()
                    }
                }

                override fun onStartTrackingTouch(seekBar: SeekBar?) {
                    // Nothing to do here
                }

                override fun onStopTrackingTouch(seekBar: SeekBar?) {
                    // Nothing to do here
                }
            })

            updateSeekBar()

            binding.playVideo.setOnClickListener {
                if (binding.videoView.isPlaying) {
                    pauseMedia()
                } else {
                    binding.videoView.play(binding.seekbarVideo.progress)
                }
                binding.playVideo.setImageResource(if (binding.videoView.isPlaying) R.drawable.ic_pause_vide else R.drawable.ic_play_video_view)
            }
            binding.videoView.play()
            binding.playVideo.setImageResource(R.drawable.ic_pause_vide)
        }
    }

    private val handler = Handler(Looper.getMainLooper())

    @SuppressLint("SetTextI18n", "DefaultLocale")
    private fun updateSeekBar() {
        handler.postDelayed({
            if (binding.videoView.duration != 0) {
                // Check if MediaPlayer is playing before updating the SeekBar
                if (binding.seekbarVideo.progress != binding.videoView.duration) {
                    // Set the progress of SeekBar based on the current position of MediaPlayer
                    runOnUiThread {
                        val getCurrent = binding.videoView.currentPosition
                        binding.textDuration.text = String.format(
                            "%02d:%02d",
                            TimeUnit.MILLISECONDS.toMinutes(getCurrent.toLong()),
                            TimeUnit.MILLISECONDS.toSeconds(getCurrent.toLong()) - TimeUnit.MINUTES.toSeconds(
                                TimeUnit.MILLISECONDS.toMinutes(getCurrent.toLong())
                            )
                        ) + "/" + video?.duration
                        binding.seekbarVideo.progress = getCurrent
                    }
                    // Continue updating SeekBar
                    updateSeekBar()
                }
            }
        }, 1000)
    }

    private fun onSeekBarChanged() {
        // Seek MediaPlayer to the selected position
        binding.videoView.seekTo(binding.seekbarVideo.progress)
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
        binding.videoView.release()
    }

    @SuppressLint("MissingSuperCall")
    @Deprecated(
        "Deprecated in Java",
        ReplaceWith("WorkingManager.goToBackHome()", "com.app.maker.base.WorkingManager")
    )
    override fun onBackPressed() {
        WorkingManager.goToBackHome()
    }

}