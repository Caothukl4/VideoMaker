//package com.slideshow.maker.features.video
//
//import android.annotation.SuppressLint
//import android.app.Dialog
//import android.content.Intent
//import android.graphics.drawable.ColorDrawable
//import android.net.Uri
//import android.os.Handler
//import android.os.Looper
//import android.util.Log
//import android.view.ViewTreeObserver
//import android.widget.Button
//import android.widget.MediaController
//import android.widget.SeekBar
//import android.widget.Toast
//import androidx.core.content.FileProvider
//import androidx.lifecycle.ViewModelProvider
//import com.google.android.gms.ads.AdError
//import com.google.android.gms.ads.rewarded.RewardItem
//import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
//import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
//import com.library.ads.code.admanager.AdData
//import com.library.ads.code.admanager.AdShow_RewardCallback
//import com.library.ads.code.admanager_v1_9.RewardNormalAdManager_preloadLiveData
//import com.slideshow.maker.VideoMakerApp
//import com.slideshow.maker.ads.reward.RewardManage
//import com.slideshow.maker.base.BaseActivity
//import com.slideshow.maker.base.WorkingManager
//import com.slideshow.maker.dialog.LoadingDialogApp
//import com.slideshow.maker.dialog.PhotoDiscardDialogV2
//import com.slideshow.maker.ex.getParcelable
//import com.slideshow.maker.features.project.MyProjectActivity
//import com.slideshow.maker.features.project.MyProjectViewModel
//import com.slideshow.maker.features.widget.cropvideoview.MediaPlayerListener
//import com.slideshow.maker.model.VideoModel
//import com.slideshow.maker.remote.FbRemoteConfig.remoteConfig
//import com.slideshow.maker.utils.FileUtils
//import com.triple.photo.video.maker.R
//import com.triple.photo.video.maker.databinding.ActivityFinalVideoBinding
//import io.reactivex.Observable
//import io.reactivex.schedulers.Schedulers
//import java.io.File
//import java.io.IOException
//import java.util.concurrent.TimeUnit
//
//class FinalVideoActivity : BaseActivity<ActivityFinalVideoBinding, MyProjectViewModel>() {
//    private var videoUri: Uri? = null
//    private var video: VideoModel? = null
//private var currentScreen="FinalVideoScreen"
//    private lateinit var projectViewModel: MyProjectViewModel
//    override fun initData() {
//
//    }
//
//    override fun initListener() {
//        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen)
//        binding.back.setOnClickListener {
//            val photoDiscardDialog =
//                PhotoDiscardDialogV2(this)
//            photoDiscardDialog.window?.setBackgroundDrawable(ColorDrawable(0))
//            photoDiscardDialog.setCancelable(false)
//            photoDiscardDialog.show()
////            finish()
//        }
//        binding.share.setOnClickListener {
//            videoUri?.path?.let { path -> shareMore(getString(R.string.app_name_string), path) }
//        }
//        binding.llDownload.setOnClickListener {
//            downloadVideo()
//        }
//
//        binding.delFinalVid.setOnClickListener {
//            val dialog = Dialog(this, R.style.AppDialogTheme)
//            dialog.setContentView(R.layout.dialog_delete_project)
//            dialog.show()
//            val confirmBtn = dialog.findViewById<Button>(R.id.dialogConfirmBtn)
//            val cancelBtn = dialog.findViewById<Button>(R.id.dialogCancelBtn)
//
//            cancelBtn.setOnClickListener {
//                dialog.dismiss()
//            }
//
//            confirmBtn.setOnClickListener {
//                dialog.dismiss()
//                projectViewModel = ViewModelProvider(this).get(MyProjectViewModel::class.java)
//                projectViewModel = MyProjectViewModel()
//                video?.let { it1 ->
//                    projectViewModel.deleteProject(it1) {
//                        val intent = Intent(this, MyProjectActivity::class.java)
//                        intent.putExtra(
//                            "videoDeleted",
//                            true
//                        ) // Optional: Indicate that a video was deleted
//                        startActivity(intent)
//                        finish()
//                    }
//                }
//            }
//        }
//    }
//
//
//    private fun initToLoad() {
//        val loadingDialogApp = LoadingDialogApp()
//        loadingDialogApp.show(supportFragmentManager, LoadingDialogApp::class.java.name)
//        Thread.sleep(300L)
//        val file = video?.pathVideo?.let { path -> File(path) }
//        moveFile(file).subscribe({ _: Boolean ->
//            println(
//                "Download video successfully"
//            )
//            runOnUiThread {
//                Toast.makeText(
//                    applicationContext,
//                    "Download video successfully",
//                    Toast.LENGTH_SHORT
//                ).show()
//                loadingDialogApp.dismissAllowingStateLoss()
//            }
//
//        }, { error: Throwable ->
//            System.err.println(
//                "Download video error" + error.message
//            )
//            runOnUiThread {
//                Toast.makeText(applicationContext, "Download video error", Toast.LENGTH_SHORT)
//                    .show()
//                loadingDialogApp.dismissAllowingStateLoss()
//            }
//        })
//    }
//
//    @SuppressLint("CheckResult")
//    private fun downloadVideo() {
//
//        RewardNormalAdManager_preloadLiveData.showPreloadedAd(
//            this,
//            getString(R.string.save_video_reward_final),
//            object : AdShow_RewardCallback {
//                override fun onAdClicked(adId: String, logClick: AdData.LogAdClick) {
//                    VideoMakerApp.getRoasManager().addAdClick("reward")
//                    VideoMakerApp.getAdEventTracker().logAdClick(logClick.adUnitId,"reward",logClick.adType,currentScreen)
//                 VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
//                }
//
//                override fun onAdDismissed(adId: String, logDissmiss: AdData.LogAdClosed) {
//
//                    initToLoad()
//                }
//
//                override fun onAdFailedToShow(
//                    adId: String,
//                    adError: AdError,
//                    logFailedToShow: AdData.LogAdShowFailure
//
//                ) {
//                    VideoMakerApp.getAdEventTracker().logAdShowFailure(logFailedToShow.adUnitId,"reward",logFailedToShow.adType,currentScreen,logFailedToShow.errorCode,logFailedToShow.errorMessage)
//                     Log.d("RewardActivity", "onAdFailedToShow")
//                    initToLoad()
//                }
//
//                override fun onAdImpression(
//                    adId: String,
//                    logBiddingAuction: AdData.LogBidderPerformance,
//                    logAdImpression: AdData.LogAdImpression
//                ) {
//                    VideoMakerApp.getRoasManager().addAdImpression("reward")
//                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression")
//                    VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.adUnitId,"reward",logAdImpression.revenue,logAdImpression.currency,logAdImpression.adType,currentScreen)
//                }
//
//                override fun onAdShowed(adId: String) {
//                    Log.d("Final", "Movie")
//                }
//
//                override fun onUserEarnedReward(
//                    rewardItem: RewardItem,
//                    logUserEarned: AdData.LogRewardEarned
//                ) {
//                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("conversion")
//                }
//            },
//            true
//        )
//    }
//
//    private fun moveFile(sourceFile: File?): Observable<Boolean> {
//        return Observable.create { emitter ->
//            try {
//                FileUtils.moveFileNew(sourceFile)
//                emitter.onNext(true) // Emit true if move was successful
//                emitter.onComplete()
//            } catch (e: IOException) {
//                emitter.onError(e)
//            }
//        }.subscribeOn(Schedulers.io())
//    }
//
//    override fun initView() {
//        showVideo()
//    }
//
//    private fun showVideo() {
//        video = getParcelable()
//        videoUri = Uri.parse(video?.pathVideo)
//        binding.title.text = video?.nameVideo
//        video?.let {
//            binding.videoView.viewTreeObserver.addOnGlobalLayoutListener(object :
//                ViewTreeObserver.OnGlobalLayoutListener {
//                override fun onGlobalLayout() {
//                    // Get the width of the ImageView after it has been laid out
//                    val widthInPixels = binding.videoView.width
//                    println("Width of the ImageView: $widthInPixels pixels")
//                    // Remove the listener to avoid multiple calls
//                    binding.videoView.viewTreeObserver.removeOnGlobalLayoutListener(this)
//                    updateVideoView(widthInPixels)
//                }
//            })
//        }
//    }
//
//    private fun updateVideoView(widthInPixels: Int) {
//        video?.let {
//
//            val mediaController2 = MediaController(this)
//            mediaController2.setAnchorView(binding.videoView)
//            binding.videoView.setDataSource(video?.pathVideo)
//            binding.videoView.requestFocus()
//            binding.videoView.setListener(object : MediaPlayerListener {
//                override fun onVideoPrepared() {
//                    binding.seekbarVideo.max = binding.videoView.duration
//                    System.out.println("XXXXXX" + binding.videoView.videoWidth + "----" + binding.videoView.videoHeight)
//                }
//
//                override fun onVideoEnd() {
//                    runOnUiThread {
//                        binding.videoView.seekTo(0)
//                        binding.seekbarVideo.progress = 0
//                        binding.playVideo.setImageResource(R.drawable.play_thumb)
//                    }
//                }
//
//                override fun onError(e: Exception?) {
//
//                }
//            })
//
//            binding.seekbarVideo.setOnSeekBarChangeListener(object :
//                SeekBar.OnSeekBarChangeListener {
//                override fun onProgressChanged(
//                    seekBar: SeekBar?, progress: Int, fromUser: Boolean
//                ) {
//                    if (fromUser) {
//                        // If the change is initiated by the user, seek to the selected position
//                        onSeekBarChanged()
//                    }
//                }
//
//                override fun onStartTrackingTouch(seekBar: SeekBar?) {
//                    // Nothing to do here
//                }
//
//                override fun onStopTrackingTouch(seekBar: SeekBar?) {
//                    // Nothing to do here
//                }
//            })
//
//            updateSeekBar()
//
//            binding.playVideo.setOnClickListener {
//                if (binding.videoView.isPlaying) {
//                    pauseMedia()
//                } else {
//                    binding.videoView.play(binding.seekbarVideo.progress)
//                }
//                binding.playVideo.setImageResource(if (binding.videoView.isPlaying) R.drawable.ic_pause_vide else R.drawable.play_thumb)
//            }
//            binding.videoView.play()
//            binding.playVideo.setImageResource(R.drawable.ic_pause_vide)
//        }
//    }
//
//    private val handler = Handler(Looper.getMainLooper())
//
//    @SuppressLint("SetTextI18n", "DefaultLocale")
//    private fun updateSeekBar() {
//        handler.postDelayed({
//            if (binding.videoView.duration != 0) {
//                if (binding.seekbarVideo.progress != binding.videoView.duration) {
//                    runOnUiThread {
//                        val getCurrent = binding.videoView.currentPosition
//                        binding.textDuration.text = String.format(
//                            "%02d:%02d",
//                            TimeUnit.MILLISECONDS.toMinutes(getCurrent.toLong()),
//                            TimeUnit.MILLISECONDS.toSeconds(getCurrent.toLong()) - TimeUnit.MINUTES.toSeconds(
//                                TimeUnit.MILLISECONDS.toMinutes(getCurrent.toLong())
//                            )
//                        )
//
//                        // Cập nhật tổng thời gian video phan nay duoc them vao de cap nhap tong so thoi gian
//                        binding.textAllDuration.text = String.format(
//                            "/" + "%02d:%02d",
//                            TimeUnit.MILLISECONDS.toMinutes(binding.videoView.duration.toLong()),
//                            TimeUnit.MILLISECONDS.toSeconds(binding.videoView.duration.toLong()) - TimeUnit.MINUTES.toSeconds(
//                                TimeUnit.MILLISECONDS.toMinutes(binding.videoView.duration.toLong())
//                            )
//                        )
//
//                        binding.seekbarVideo.progress = getCurrent
//                    }
//                    updateSeekBar()
//                }
//            }
//        }, 1000)
//    }
//
//
//    private fun onSeekBarChanged() {
//        // Seek MediaPlayer to the selected position
//        binding.videoView.seekTo(binding.seekbarVideo.progress)
//    }
//
//    override fun onPause() {
//        super.onPause()
//        pauseMedia()
//        VideoMakerApp.getRoasManager().sendSessionReport();
//
//    }
//
//    private fun pauseMedia() {
//        if (binding.videoView.isPlaying) {
//            binding.videoView.pause()
//            binding.playVideo.setImageResource(R.drawable.play_thumb)
//        }
//    }
//
//    override fun onDestroy() {
//        super.onDestroy()
//        binding.videoView.release()
//    }
//
//
//    private fun shareMore(path: String?, str2: String) {
//        if (path != null) {
//            val intent = Intent(Intent.ACTION_SEND).apply {
//
//                val file = File(str2)
//
//                if (file.exists()) {
//                    // Lấy URI an toàn từ FileProvider
//                    val uri: Uri =
//                        FileProvider.getUriForFile(
//                            applicationContext,
//                            "${applicationContext.packageName}.fileprovider",
//                            file
//                        )
//                    type = "video/*" // Hoặc sử dụng "video/mp4" nếu biết chính xác định dạng
//                    putExtra(Intent.EXTRA_SUBJECT, video?.nameVideo ?: "Sharing Video")
//                    putExtra(Intent.EXTRA_TITLE, str2)
//                    putExtra(Intent.EXTRA_STREAM, uri)
//                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) // Thêm quyền đọc
//                }
//            }
//
//            startActivity(Intent.createChooser(intent, getString(R.string.share_this)))
//        } else {
//            Toast.makeText(this, "Invalid video path", Toast.LENGTH_SHORT)
//                .show() // Thông báo nếu đường dẫn không hợp lệ
//        }
//    }
//
//
//    @SuppressLint("MissingSuperCall")
//    @Deprecated(
//        "Deprecated in Java",
//        ReplaceWith("WorkingManager.goToBackHome()", "com.app.maker.base.WorkingManager")
//    )
//    override fun onBackPressed() {
//        WorkingManager.goToBackHome()
//    }
//
//    override fun onAttachedToWindow() {
//        super.onAttachedToWindow()
//        if (!remoteConfig.isNativeResult) {
//            binding.banner.removeAllViews()
//        }
//        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.SAVE_VIDEO_REWARD).isOn) {
//            RewardManage.getInstance().onReset()
//            RewardManage.getInstance().loadVideoAds(this, getString(R.string.save_video_reward))
//        }
//    }
//
//    override fun onResume() {
//        super.onResume()
//        if (remoteConfig.isNativeResult) {
////            binding.nativeHomeView.loadAd(true)
//        }
//    }
//
//}

package com.slideshow.maker.features.video

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Intent
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.ViewTreeObserver
import android.widget.Button
import android.widget.MediaController
import android.widget.SeekBar
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.rewarded.RewardItem
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdShow_RewardCallback
import com.library.ads.code.admanager_v1_9.RewardNormalAdManager_preloadLiveData
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.ads.reward.RewardManage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.WorkingManager
import com.slideshow.maker.dialog.LoadingDialogApp
import com.slideshow.maker.dialog.PhotoDiscardDialogV2
import com.slideshow.maker.ex.getParcelable
import com.slideshow.maker.features.project.MyProjectActivity
import com.slideshow.maker.features.project.MyProjectViewModel
import com.slideshow.maker.features.project.MyTemplateViewModel
import com.slideshow.maker.Activitie.SelectTemplateActivity
import com.slideshow.maker.features.widget.cropvideoview.MediaPlayerListener
import com.slideshow.maker.model.TemplateModel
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
    private var template: TemplateModel? = null
    private var currentScreen = "FinalVideoScreen"
    private var mediaType: MediaType = MediaType.VIDEO

    private lateinit var projectViewModel: MyProjectViewModel
    private lateinit var templateViewModel: MyTemplateViewModel

    enum class MediaType {
        VIDEO,
        TEMPLATE
    }

    override fun initData() {
        // Initialize ViewModels
        projectViewModel = ViewModelProvider(this)[MyProjectViewModel::class.java]
        templateViewModel = ViewModelProvider(this)[MyTemplateViewModel::class.java]
    }

    override fun initListener() {
        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen)
        binding.back.setOnClickListener {
            val photoDiscardDialog = PhotoDiscardDialogV2(this)
            photoDiscardDialog.window?.setBackgroundDrawable(ColorDrawable(0))
            photoDiscardDialog.setCancelable(false)
            photoDiscardDialog.show()
        }
        binding.share.setOnClickListener {
            getVideoPath()?.let { path -> shareMore(getString(R.string.app_name_string), path) }
        }
        binding.llDownload.setOnClickListener {
            downloadVideo()
        }

        binding.delFinalVid.setOnClickListener {
            showDeleteConfirmationDialog()
        }
    }

    private fun showDeleteConfirmationDialog() {
        val dialog = Dialog(this, R.style.AppDialogTheme)
        dialog.setContentView(R.layout.dialog_delete_project)
        dialog.show()
        val confirmBtn = dialog.findViewById<Button>(R.id.dialogConfirmBtn)
        val cancelBtn = dialog.findViewById<Button>(R.id.dialogCancelBtn)

        cancelBtn.setOnClickListener {
            dialog.dismiss()
        }

        confirmBtn.setOnClickListener {
            dialog.dismiss()
            deleteCurrentMedia()
        }
    }

    private fun deleteCurrentMedia() {
        when (mediaType) {
            MediaType.VIDEO -> {
                video?.let { videoModel ->
                    projectViewModel.deleteProject(videoModel) {
                        navigateToMyProjectActivity()
                    }
                }
            }
            MediaType.TEMPLATE -> {
                template?.let { templateModel ->
                    templateViewModel.deleteTemplate(templateModel) {
                        navigateToSelectedTemplateActivity()
                    }
                }
            }
        }
    }

    private fun navigateToMyProjectActivity() {
        val intent = Intent(this, MyProjectActivity::class.java)
        intent.putExtra("videoDeleted", true)
        startActivity(intent)
        finish()
    }

    private fun navigateToSelectedTemplateActivity() {
        val intent = Intent(this, SelectTemplateActivity::class.java)
        intent.putExtra("templateDeleted", true)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP) // Clear activities on top to return to SelectedTemplateActivity
        startActivity(intent)
        finish()
    }


    private fun getVideoPath(): String? {
        return when (mediaType) {
            MediaType.VIDEO -> video?.pathVideo
            MediaType.TEMPLATE -> template?.templatePath
        }
    }

    private fun getVideoTitle(): String {
        return when (mediaType) {
            MediaType.VIDEO -> video?.nameVideo ?: "Video"
            MediaType.TEMPLATE -> template?.title ?: "Template"
        }
    }

    private fun initToLoad() {
        val loadingDialogApp = LoadingDialogApp()
        loadingDialogApp.show(supportFragmentManager, LoadingDialogApp::class.java.name)
        Thread.sleep(300L)
        val file = getVideoPath()?.let { path -> File(path) }
        moveFile(file).subscribe({ _: Boolean ->
            println("Download video successfully")
            runOnUiThread {
                Toast.makeText(
                    applicationContext,
                    "Download video successfully",
                    Toast.LENGTH_SHORT
                ).show()
                loadingDialogApp.dismissAllowingStateLoss()
            }

        }, { error: Throwable ->
            System.err.println("Download video error" + error.message)
            runOnUiThread {
                Toast.makeText(applicationContext, "Download video error", Toast.LENGTH_SHORT)
                    .show()
                loadingDialogApp.dismissAllowingStateLoss()
            }
        })
    }

    @SuppressLint("CheckResult")
    private fun downloadVideo() {
        RewardNormalAdManager_preloadLiveData.showPreloadedAd(
            this,
            getString(R.string.save_video_reward_final),
            object : AdShow_RewardCallback {
                override fun onAdClicked(adId: String, logClick: AdData.LogAdClick) {
                    VideoMakerApp.getRoasManager().addAdClick("reward")
                    VideoMakerApp.getAdEventTracker().logAdClick(
                        logClick.adUnitId,
                        "reward",
                        logClick.adType,
                        currentScreen
                    )
                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                }

                override fun onAdDismissed(adId: String, logDissmiss: AdData.LogAdClosed) {
                    initToLoad()
                }

                override fun onAdFailedToShow(
                    adId: String,
                    adError: AdError,
                    logFailedToShow: AdData.LogAdShowFailure
                ) {
                    VideoMakerApp.getAdEventTracker().logAdShowFailure(
                        logFailedToShow.adUnitId,
                        "reward",
                        logFailedToShow.adType,
                        currentScreen,
                        logFailedToShow.errorCode,
                        logFailedToShow.errorMessage
                    )
                    Log.d("RewardActivity", "onAdFailedToShow")
                    initToLoad()
                }

                override fun onAdImpression(
                    adId: String,
                    logBiddingAuction: AdData.LogBidderPerformance,
                    logAdImpression: AdData.LogAdImpression
                ) {
                    VideoMakerApp.getRoasManager().addAdImpression("reward")
                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression")
                    VideoMakerApp.getAdEventTracker().logAdImpression(
                        logAdImpression.adUnitId,
                        "reward",
                        logAdImpression.revenue,
                        logAdImpression.currency,
                        logAdImpression.adType,
                        currentScreen
                    )
                }

                override fun onAdShowed(adId: String) {
                    Log.d("Final", "Movie")
                }

                override fun onUserEarnedReward(
                    rewardItem: RewardItem,
                    logUserEarned: AdData.LogRewardEarned
                ) {
                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("conversion")
                }
            },
            true
        )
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

    override fun initView() {
        loadMedia()
        showVideo()
    }

    private fun loadMedia() {
        // Check for VideoModel
        video = getParcelable<VideoModel>()
        if (video != null) {
            mediaType = MediaType.VIDEO
            videoUri = Uri.parse(video?.pathVideo)
            binding.title.text = video?.nameVideo
            return
        }

        // Check for TemplateModel
        template = getParcelable<TemplateModel>()
        if (template != null) {
            mediaType = MediaType.TEMPLATE
            videoUri = Uri.parse(template?.templatePath)
            binding.title.text = template?.title
            return
        }

        // If we get here, no valid media was found
        Toast.makeText(this, "No media found", Toast.LENGTH_SHORT).show()
        finish()
    }

    private fun showVideo() {
        if (videoUri != null) {
            binding.videoView.viewTreeObserver.addOnGlobalLayoutListener(object :
                ViewTreeObserver.OnGlobalLayoutListener {
                override fun onGlobalLayout() {
                    // Get the width of the VideoView after it has been laid out
                    val widthInPixels = binding.videoView.width
                    println("Width of the VideoView: $widthInPixels pixels")
                    // Remove the listener to avoid multiple calls
                    binding.videoView.viewTreeObserver.removeOnGlobalLayoutListener(this)
                    updateVideoView(widthInPixels)
                }
            })
        }
    }

    private fun updateVideoView(widthInPixels: Int) {
        val videoPath = getVideoPath()
        if (videoPath != null) {
            val mediaController = MediaController(this)
            mediaController.setAnchorView(binding.videoView)
            binding.videoView.setDataSource(videoPath)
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
                    // Handle error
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
                binding.playVideo.setImageResource(
                    if (binding.videoView.isPlaying)
                        R.drawable.ic_pause_vide
                    else
                        R.drawable.play_thumb
                )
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

                        // Update total video duration
                        binding.textAllDuration.text = String.format(
                            "/%02d:%02d",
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
        VideoMakerApp.getRoasManager().sendSessionReport()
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

    private fun shareMore(appName: String?, filePath: String) {
        val file = File(filePath)

        if (file.exists()) {
            try {
                // Get safe URI from FileProvider
                val uri: Uri = FileProvider.getUriForFile(
                    applicationContext,
                    "${applicationContext.packageName}.fileprovider",
                    file
                )

                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "video/*" // Or use "video/mp4" if format is known
                    putExtra(Intent.EXTRA_SUBJECT, getVideoTitle())
                    putExtra(Intent.EXTRA_TITLE, filePath)
                    putExtra(Intent.EXTRA_STREAM, uri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) // Add read permission
                }

                startActivity(Intent.createChooser(intent, getString(R.string.share_this)))
            } catch (e: Exception) {
                Toast.makeText(this, "Error sharing video: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Invalid video path", Toast.LENGTH_SHORT).show()
        }
    }

    @SuppressLint("MissingSuperCall")
    @Deprecated(
        "Deprecated in Java",
        ReplaceWith("WorkingManager.goToBackHome()", "com.slideshow.maker.base.WorkingManager")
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
            // Uncomment if native ad implementation is ready
            // binding.nativeHomeView.loadAd(true)
        }
    }
}