package com.slideshow.maker.features.project

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.view.ViewTreeObserver
import android.widget.MediaController
import android.widget.SeekBar
import android.widget.Toast
import androidx.core.content.FileProvider
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.nativead.NativeAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.karumi.dexter.Dexter
import com.karumi.dexter.MultiplePermissionsReport
import com.karumi.dexter.PermissionToken
import com.karumi.dexter.listener.PermissionRequest
import com.karumi.dexter.listener.multi.MultiplePermissionsListener
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager.NativeAdManager.loadAdNative
import com.slideshow.maker.Activitie.SelectedPhotoActivity
import com.slideshow.maker.ads.AdMobManage
import com.slideshow.maker.ads.AdsManager
import com.slideshow.maker.ads.popup.PopupManage
import com.slideshow.maker.ads.reward.RewardManage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.WorkingManager
import com.slideshow.maker.dialog.SettingDialog
import com.slideshow.maker.ex.getParcelable
import com.slideshow.maker.features.widget.cropvideoview.MediaPlayerListener
import com.slideshow.maker.helper.ImagePickerHelper
import com.slideshow.maker.imagepickerlib.ui.imagepicker.registerImagePicker
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.remote.FbRemoteConfig.remoteConfig
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityDetailSampleVideoBinding
import java.io.File
import java.util.concurrent.TimeUnit

class DetailSampleVideoActivity :
    BaseActivity<ActivityDetailSampleVideoBinding, MyProjectViewModel>() {
    private var videoUri: Uri? = null
    private var video: VideoModel? = null
    private lateinit var projectViewModel: MyProjectViewModel
    private var b: Int = 0
    override fun initData() {
        val videoName = intent.getStringExtra("VIDEO_NAME")?.toString() ?: ""
        b = when (videoName) {
            "A beautiful day" -> R.raw.video1
            "Travel" -> R.raw.video2
            "Love" -> R.raw.video3
            "Nice day" -> R.raw.video4
            else -> R.raw.video1
        }
        binding.title.text = videoName
        val config_ad = find_remoteConfig_ad(AdConfig.SAVE_NATIVE)
        val config: NativeAdManager.NativeAdProperties = NativeAdManager.NativeAdProperties(
            config_ad.ctaColor,
            config_ad.backGroundColor,
            config_ad.textContentColor,
            config_ad.textCTAColor
        )
        val adUnitIds: MutableList<String> = ArrayList()
        if (config_ad.isOn) {
            adUnitIds.add(getString(R.string.AM_Popup_Save_native))
        }
        loadAdNative(
            applicationContext,
            binding.bannerAds,
            NativeAdManager.NativeAdType.SMALL_CTA_RIGHT,
            config,
            adUnitIds,
            object : AdLoad_NativeCallback {
                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                }

                override fun onAdLoaded() {
                }

                override fun onPaidEvent(adValue: AdValue, s: String, nativeAd: NativeAd) {
                }
            })
    }

    override fun initListener() {
        binding.back.setOnClickListener {
            finish()
        }
        binding.share.setOnClickListener {
            createNewProject()
        }

    }

    override fun initView() {
        val videoName = intent.getStringExtra("VIDEO_NAME")?.toString() ?: ""
        b = when (videoName) {
            "A beautiful day" -> R.raw.video1
            "Travel" -> R.raw.video2
            "Love" -> R.raw.video3
            "Nice day" -> R.raw.video4
            else -> R.raw.video1
        }
        if (b != 0) {
            showVideo(b)
        } else {
            showVideo(R.raw.video1)
        }

    }

    private fun showVideo(rawVideoId: Int) {
        video = getParcelable()
//        videoUri = Uri.parse(video?.pathVideo)
//        binding.title.text = video?.nameVideo

        binding.videoView.viewTreeObserver.addOnGlobalLayoutListener(object :
            ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                // Get the width of the ImageView after it has been laid out
                val widthInPixels = binding.videoView.width
                println("Width of the ImageView: $widthInPixels pixels")
                // Remove the listener to avoid multiple calls
                binding.videoView.viewTreeObserver.removeOnGlobalLayoutListener(this)
                updateVideoView(widthInPixels, rawVideoId)
            }
        })

    }

    private fun updateVideoView(widthInPixels: Int, rawVideoId: Int) {


        val mediaController2 = MediaController(this)
        mediaController2.setAnchorView(binding.videoView)
//            binding.videoView.setDataSource(video?.pathVideo)
        binding.videoView.setRawData(rawVideoId)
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
                    binding.playVideo.setImageResource(R.drawable.play_thumb)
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
            binding.playVideo.setImageResource(if (binding.videoView.isPlaying) R.drawable.ic_pause_vide else R.drawable.play_thumb)
        }
        binding.videoView.play()
        binding.playVideo.setImageResource(R.drawable.ic_pause_vide)

    }

    private val handler = Handler(Looper.getMainLooper())

    @SuppressLint("SetTextI18n", "DefaultLocale")
    private fun updateSeekBar() {
        handler.postDelayed({
            if (binding.videoView.duration != 0) {
                if (binding.seekbarVideo.progress != binding.videoView.duration) {
                    runOnUiThread {
                        val getCurrent = binding.videoView.currentPosition
                        binding.textDuration.text = String.format(
                            "%02d:%02d",
                            TimeUnit.MILLISECONDS.toMinutes(getCurrent.toLong()),
                            TimeUnit.MILLISECONDS.toSeconds(getCurrent.toLong()) - TimeUnit.MINUTES.toSeconds(
                                TimeUnit.MILLISECONDS.toMinutes(getCurrent.toLong())
                            )
                        )

                        // Cập nhật tổng thời gian video phan nay duoc them vao de cap nhap tong so thoi gian
                        binding.textAllDuration.text = String.format(
                            "/" + "%02d:%02d",
                            TimeUnit.MILLISECONDS.toMinutes(binding.videoView.duration.toLong()),
                            TimeUnit.MILLISECONDS.toSeconds(binding.videoView.duration.toLong()) - TimeUnit.MINUTES.toSeconds(
                                TimeUnit.MILLISECONDS.toMinutes(binding.videoView.duration.toLong())
                            )
                        )

                        binding.seekbarVideo.progress = getCurrent
                    }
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
            binding.playVideo.setImageResource(R.drawable.play_thumb)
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

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        if (!remoteConfig.isNativeResult) {
            binding.banner.removeAllViews()
        }
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.SAVE_VIDEO_REWARD).isOn) {
            RewardManage.getInstance().onReset()
            RewardManage.getInstance().loadVideoAds(this, getString(R.string.save_video_reward))
        }
    }

    override fun onResume() {
        super.onResume()
        if (remoteConfig.isNativeResult) {
//            binding.nativeHomeView.loadAd(true)
        }
    }

    private fun createNewProject() {
        Dexter.withContext(this).withPermissions(*permission)
            .withListener(object : MultiplePermissionsListener {
                override fun onPermissionsChecked(multiplePermissionsReport: MultiplePermissionsReport) {
                    if (multiplePermissionsReport.areAllPermissionsGranted()) {
                        // Increment the click count
                        PopupManage.getInstance().countInterHomeClick += 1

                        // Always show ads when this function is triggered
                        AdMobManage.getInstance().showAdsPopup(AdsManager.interstitialAdHome) {
                            gotoListPhoto() // Proceed to the next screen after ad is closed
                        }
                    }

                    if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied) {
                        SettingDialog.prewedding_showSettingDialog(this@DetailSampleVideoActivity)
                    }
                }

                override fun onPermissionRationaleShouldBeShown(
                    list: List<PermissionRequest>, permissionToken: PermissionToken
                ) {
                    permissionToken.continuePermissionRequest()
                }
            }).withErrorListener {
                Toast.makeText(
                    this@DetailSampleVideoActivity.applicationContext,
                    "Error occurred!",
                    Toast.LENGTH_SHORT
                ).show()
            }.onSameThread().check()

//        recentProjectAdapter.notifyDataSetChanged()
    }

    private fun gotoListPhoto() {
        ImagePickerHelper.pick(
            this@DetailSampleVideoActivity,
            launcher
        )
//        recentProjectAdapter.notifyDataSetChanged()
    }

    private val launcher = registerImagePicker { imageList ->
        if (imageList.isNotEmpty()) {
            ImagePickerHelper.handleReceiveImage(
                SelectedPhotoActivity::class.java,
                imageList,
                this@DetailSampleVideoActivity
            )

        }
    }
    private val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) arrayOf(
        "android.permission.READ_MEDIA_IMAGES",
        "android.permission.READ_MEDIA_VIDEO",
        "android.permission.READ_MEDIA_AUDIO"
    ) else arrayOf(
        "android.permission.READ_EXTERNAL_STORAGE",
        "android.permission.WRITE_EXTERNAL_STORAGE"
    )
}