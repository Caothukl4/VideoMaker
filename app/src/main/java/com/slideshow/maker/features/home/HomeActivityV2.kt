package com.slideshow.maker.features.home

import android.Manifest
import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.work.Data
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequest
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.play.core.review.ReviewManagerFactory
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.karumi.dexter.Dexter
import com.karumi.dexter.MultiplePermissionsReport
import com.karumi.dexter.PermissionToken
import com.karumi.dexter.listener.PermissionRequest
import com.karumi.dexter.listener.multi.MultiplePermissionsListener
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdData.LogAdClick
import com.library.ads.code.admanager.AdData.LogAdClosed
import com.library.ads.code.admanager.AdData.LogAdImpression
import com.library.ads.code.admanager.AdData.LogAdShowFailure
import com.library.ads.code.admanager.AdData.LogBidderPerformance
import com.library.ads.code.admanager.AdLoad_InterstitialCallback
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.AdShow_InterstitialCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData.showPreloadedAd
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData
import com.slideshow.maker.Activitie.SelectTemplateActivity
import com.slideshow.maker.Activitie.SelectedPhotoActivity
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.ads.natip.NativeVideoCreationView
import com.slideshow.maker.ads.popup.PopupManage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.dialog.LoadingDialogAppV2
import com.slideshow.maker.dialog.PhotoDiscardDialog
import com.slideshow.maker.dialog.SettingDialog
import com.slideshow.maker.eventbus.EventBusData
import com.slideshow.maker.eventbus.RxBus
import com.slideshow.maker.ex.pushBundle
import com.slideshow.maker.features.home.adapter.RecentProjectImageAdapter
import com.slideshow.maker.features.project.MyProjectActivity
import com.slideshow.maker.features.reminder.ReminderWorker
import com.slideshow.maker.features.setting.SettingActivity
import com.slideshow.maker.features.video.FinalVideoActivity
import com.slideshow.maker.helper.ImagePickerHelper
import com.slideshow.maker.imagepickerlib.ui.imagepicker.registerImagePicker
import com.slideshow.maker.listener.RatingDialogListener
import com.slideshow.maker.model.AppFeatureModel
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.remotev2.Config_ad
import com.slideshow.maker.storage.VideoStoreManager
import com.slideshow.maker.utils.Contants
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityHomeV2Binding
import java.util.concurrent.TimeUnit


class HomeActivityV2 : BaseActivity<ActivityHomeV2Binding, HomeViewModel>() {
    private var adRequestTime: Long = 0
    private var adDisplayStartTime: Long = 0
    private var ratingDialogAppearingTime = 1
    private var locate = ""
    val NOTIFICATION_PERMISSION_CODE: Int = 1001
    private lateinit var nativeCreateSuccess: NativeVideoCreationView
    private var currentScreen="HomeScreen"
    private val recentProjectImageAdapter: RecentProjectImageAdapter by lazy {
        RecentProjectImageAdapter(
            this,
            VideoStoreManager.getListVideo().take(3),
            RecentProjectImageAdapter.OnItemClickListener { video ->
                openVideo(video)
            })
    };



    private val launcher = registerImagePicker { imageList ->
        if (imageList.isNotEmpty()) {
            ImagePickerHelper.handleReceiveImage(
                SelectedPhotoActivity::class.java,
                imageList,
                this@HomeActivityV2
            )
        }
    }

//    private val launcherVd = registerVideoPicker { videoList ->
//        if (videoList.isNotEmpty()) {
//            VideoPickerHelper.handleReceiveVideo(
//                VideoEditActivity::class.java,
//                videoList,
//                this@HomeActivityV2
//            )
//        }
//    }

    private val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) arrayOf(
        "android.permission.READ_MEDIA_AUDIO",
//        "android.permission.POST_NOTIFICATIONS"
    ) else arrayOf(
        "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"
    )

    private fun initReminder(data:Data) {
        val reminderWork: PeriodicWorkRequest = PeriodicWorkRequestBuilder<ReminderWorker>(3, TimeUnit.HOURS)
            .setInputData(data)
            .setInitialDelay(15,TimeUnit.MINUTES)
            .addTag("case1")
            .build()
        Log.d("SplashActivity", "ReminderWorker has been scheduled!")
        WorkManager.getInstance(this).enqueueUniquePeriodicWork("video_edit_reminder",ExistingPeriodicWorkPolicy.REPLACE,reminderWork)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState);
        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen)
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.HOME_NATIVE).isOn) {
            val adconfig: Config_ad =
                FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.HOME_NATIVE)

            val nativeAdProperties =
                NativeAdManager.NativeAdProperties(
                    adconfig.ctaColor,
                    adconfig.backGroundColor,
                    adconfig.textContentColor,
                    adconfig.textCTAColor
                )
            adRequestTime = SystemClock.elapsedRealtime();
            val adUnitIdsNative: MutableList<String> = ArrayList()
            if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.HOME_NATIVE).isOn) {
                NativeAdManager_preloadLiveData.showPreloadedAd(
                    this,
                    findViewById(R.id.bannerAds),
                    adconfig.layoutTemplate,
                    nativeAdProperties,
                    getString(R.string.AM_home_native_1), object: AdLoad_NativeCallback {

                        override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                            VideoMakerApp.getRoasManager().addAdClick("native")
                            VideoMakerApp.getAdEventTracker().logAdClick(logImpression.adUnitId,"native",logImpression.adType,currentScreen)
                        }

                        override fun onAdFailedToLoad(
                            adId: String,
                            adError: LoadAdError,
                            logAdLoadFailure: AdData.LogAdLoadFailure
                        ) {
                            VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.adUnitId,"native",logAdLoadFailure.adType,currentScreen,logAdLoadFailure.errorCode,logAdLoadFailure.errorMessage)

                        }

                        override fun onAdImpression(
                            adId: String,
                            logImpression: AdData.LogAdImpression
                        ) {

                            VideoMakerApp.getRoasManager().addAdImpression("native")
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression")
                            VideoMakerApp.getAdEventTracker().logAdImpression(logImpression.adUnitId,"native",logImpression.revenue,logImpression.currency,logImpression.adType,currentScreen)

                        }

                        override fun onAdLoaded(
                            adId: String,
                            responseInfo: ResponseInfo,
                            logSuccess: AdData.LogAdLoaded
                        ) {

                            VideoMakerApp.getAdEventTracker().logAdLoaded(logSuccess.adUnitId,"native",logSuccess.adType,currentScreen)


                        }

                        override fun onPaidEvent(
                            adValue: AdValue,
                            adUnitId: String,
                            ad: NativeAd,
                            logPaid: AdData.LogAdRevenue,
                            logBiddingAuction: AdData.LogBiddingAuction
                        ) {
                            VideoMakerApp.getRoasManager()
                                .addAdRevenue("native", logPaid.revenue)

                            VideoMakerApp.getAdEventTracker().logOnPaidEvent(logPaid.adUnitId,"native",logPaid.revenue,logPaid.currency,logPaid.adType,currentScreen)
                        }

                        override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {

                            VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)

                        }

                    }
                )
            }
        }
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.HOME_NATIVE2).isOn) {
            val adconfig: Config_ad =
                FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.HOME_NATIVE2)

            val nativeAdProperties =
                NativeAdManager.NativeAdProperties(
                    adconfig.ctaColor,
                    adconfig.backGroundColor,
                    adconfig.textContentColor,
                    adconfig.textCTAColor
                )
            adRequestTime = SystemClock.elapsedRealtime();
            if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.HOME_NATIVE2).isOn) {
                NativeAdManager_preloadLiveData.showPreloadedAd(
                    this,
                    binding.bannerCollapView,
                    adconfig.layoutTemplate,
                    nativeAdProperties,
                    getString(R.string.AM_home_native2), object: AdLoad_NativeCallback {

                        override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                            VideoMakerApp.getRoasManager().addAdClick("native")
                            VideoMakerApp.getAdEventTracker().logAdClick(logImpression.adUnitId,"native",logImpression.adType,currentScreen)
                        }

                        override fun onAdFailedToLoad(
                            adId: String,
                            adError: LoadAdError,
                            logAdLoadFailure: AdData.LogAdLoadFailure
                        ) {
                            VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.adUnitId,"native",logAdLoadFailure.adType,currentScreen,logAdLoadFailure.errorCode,logAdLoadFailure.errorMessage)

                        }

                        override fun onAdImpression(
                            adId: String,
                            logImpression: AdData.LogAdImpression
                        ) {

                            VideoMakerApp.getRoasManager().addAdImpression("native")
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression")
                            VideoMakerApp.getAdEventTracker().logAdImpression(logImpression.adUnitId,"native",logImpression.revenue,logImpression.currency,logImpression.adType,currentScreen)

                        }

                        override fun onAdLoaded(
                            adId: String,
                            responseInfo: ResponseInfo,
                            logSuccess: AdData.LogAdLoaded
                        ) {

                            VideoMakerApp.getAdEventTracker().logAdLoaded(logSuccess.adUnitId,"native",logSuccess.adType,currentScreen)


                        }

                        override fun onPaidEvent(
                            adValue: AdValue,
                            adUnitId: String,
                            ad: NativeAd,
                            logPaid: AdData.LogAdRevenue,
                            logBiddingAuction: AdData.LogBiddingAuction
                        ) {
                            VideoMakerApp.getRoasManager().addAdRevenue("native",logPaid.revenue)

                            VideoMakerApp.getAdEventTracker().logOnPaidEvent(logPaid.adUnitId,"native",logPaid.revenue,logPaid.currency,logPaid.adType,currentScreen)
                        }

                        override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {

                            VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)

                        }

                    }
                )
            }
        }

        var nativeads = mutableListOf<String>()
        var interAds = mutableListOf<String>()
        if (find_remoteConfig_ad(AdConfig.HOME_NATIVE).isOn) {
            nativeads.add(getString(R.string.AM_home_native_1))
        }
        if (find_remoteConfig_ad(AdConfig.POP_UP_DISCARD).isOn) {
            nativeads.add(getString(R.string.pop_up_discard))
        }
        if (find_remoteConfig_ad(AdConfig.POP_UP_LOADING).isOn) {
            nativeads.add(getString(R.string.pop_up_loading))
        }
        if (find_remoteConfig_ad(AdConfig.INTER_CREATE).isOn) {
            interAds.add(getString(R.string.AM_create_inter))
        }

        InterAdManager_preloadLiveData.preloadAd(
            this,
            interAds,
            object : AdLoad_InterstitialCallback {
                override fun onAdFailedToLoad(
                    id: String,
                    adError: LoadAdError,
                    logFalse: AdData.LogAdLoadFailure
                ) {
                    VideoMakerApp.getAdEventTracker().logAdFailed(logFalse.adUnitId,"interstitial",logFalse.adType,currentScreen,logFalse.errorCode,logFalse.errorMessage)
                }

                override fun onAdLoaded(
                    id: String,
                    responseInfo: ResponseInfo,
                    logSuccess: AdData.LogAdLoaded
                ) {
                    VideoMakerApp.getAdEventTracker().logAdLoaded(logSuccess.adUnitId,"interstitial",logSuccess.adType,currentScreen)
                }

                override fun onPaidEvent(
                    adValue: AdValue,
                    adUnitId: String,
                    ad: InterstitialAd,
                    logPaid: AdData.LogAdRevenue,
                    logBiddingAuction: AdData.LogBiddingAuction
                ) {
                    VideoMakerApp.getRoasManager().addAdRevenue("interstitial",logPaid.revenue)
                    VideoMakerApp.getAdEventTracker().logOnPaidEvent(logPaid.adUnitId,"interstitial",logPaid.revenue,logPaid.currency,logPaid.adType,currentScreen)
                }

                override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {
                    VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"interstitial",logger.adType,currentScreen)
                }
            }
        )

        NativeAdManager_preloadLiveData.preloadAd(
            this,
            nativeads,
            object : AdLoad_NativeCallback {
                override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {

                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                    VideoMakerApp.getRoasManager().addAdClick("native")
                    VideoMakerApp.getAdEventTracker().logAdClick(logImpression.adUnitId,"native",logImpression.adType,currentScreen)
                }

                override fun onAdFailedToLoad(
                    adId: String,
                    adError: LoadAdError,
                    logAdLoadFailure: AdData.LogAdLoadFailure
                ) {
                    VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.adUnitId,"native",logAdLoadFailure.adType,currentScreen,logAdLoadFailure.errorCode,logAdLoadFailure.errorMessage)
                }

                override fun onAdImpression(
                    adId: String,
                    logImpression: AdData.LogAdImpression
                ) {
                    VideoMakerApp.getRoasManager().addAdImpression("native")
                    VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression")
                    VideoMakerApp.getAdEventTracker().logAdImpression(logImpression.adUnitId,"native",logImpression.revenue,logImpression.currency,logImpression.adType,currentScreen)

                }

                override fun onAdLoaded(
                    adId: String,
                    responseInfo: ResponseInfo,
                    logSuccess: AdData.LogAdLoaded
                ) {
                    VideoMakerApp.getAdEventTracker().logAdLoaded(logSuccess.adUnitId,"native",logSuccess.adType,currentScreen)

                }

                override fun onPaidEvent(
                    adValue: AdValue,
                    adUnitId: String,
                    ad: NativeAd,
                    logPaid: AdData.LogAdRevenue,
                    logBiddingAuction: AdData.LogBiddingAuction
                ) {
                    VideoMakerApp.getAdEventTracker().logOnPaidEvent(logPaid.adUnitId,"native",logPaid.revenue,logPaid.currency,logPaid.adType,currentScreen)
                }

                override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {

                    VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)

                }
            }
        )

        Log.d("AdsDebug", "Loading ads in HomeActivity")

        // Các logic khởi tạo khác nếu có
//        initData()
    }


    override fun initData() {
        var data: Data = Data.Builder()
            .putString("reminder_type", "open_app")
            .build()
        initReminder(data)
        initAdapter()
    }

    private fun initAdapter() {

    }

    private fun openVideo(video: VideoModel) {

        openActivity(FinalVideoActivity::class.java, pushBundle(video))
    }


    override fun onResume() {
        super.onResume()
//        AdsManager.loadInterstitialAdHome()
//        loadVideo()

    }

    override fun onPause() {
        super.onPause()
        VideoMakerApp.getRoasManager().sendSessionReport();
    }
    fun showLoadingPopUp(){
        val loadingDialogApp2 =
            LoadingDialogAppV2(this,this::createNewProject)
        loadingDialogApp2.show()
        Handler(Looper.getMainLooper()).postDelayed({
            if (loadingDialogApp2.isShowing && !isFinishing && !isDestroyed) {
                loadingDialogApp2.dismiss()
            }
            createNewProject()
            // Chuyển sang màn hình khác hoặc thực hiện hành động tiếp theo
        }, 3000)
    }
    //    fun showLoadingPopUpVd(){
//        val loadingDialogApp2 =
//            LoadingDialogAppV2(this,this::createNewProject)
//        loadingDialogApp2.show()
//        Handler(Looper.getMainLooper()).postDelayed({
//            loadingDialogApp2.dismiss()
//            createNewProjectVd()
//            // Chuyển sang màn hình khác hoặc thực hiện hành động tiếp theo
//        }, 3000)
//    }
    override fun initListener() {

        // id bntHome them vao trong home.xml cho imagebutton
        binding.btnHome.setOnClickListener {
//            FirebaseLogAnalyze.logEvent(this,Contants.HOME,Contants.KEY_HOME_CLICK_CREATE)
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.btn_home.toString(),Contants.KEY_HOME_CLICK_CREATE,Contants.HOME)
            showLoadingPopUp()

        }
        binding.myProject.setOnClickListener {

            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.myProject.toString(),Contants.KEY_HOME_CLICK_CREATE,Contants.HOME)

            showLoadingPopUp()
        }
        binding.filterVideo?.setOnClickListener {
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.filterVideo.toString(),Contants.KEY_HOME_CLICK_VIDEO,Contants.HOME)

            showLoadingPopUp()
        }
        binding.mystudio.setOnClickListener {
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.mystudio.toString(),Contants.KEY_HOME_CLICK_STUDIO,Contants.HOME)

            openActivity(MyProjectActivity::class.java)
        }
        binding.filterVideoV2?.setOnClickListener {
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.filter_Video_v2.toString(),Contants.KEY_HOME_CLICK_VIDEO,Contants.HOME)


            showLoadingPopUp()
        }
        binding.formatVd.setOnClickListener {
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.formatVd.toString(),Contants.KEY_HOME_CLICK_FORMAT,Contants.HOME)
            showLoadingPopUp()

        }
        binding.musicEd?.setOnClickListener {
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.musicEd.toString(),Contants.KEY_HOME_CLICK_MUSIC,Contants.HOME)
            showLoadingPopUp()
        }
        binding.musicEd1?.setOnClickListener {
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.music_Ed_1.toString(),Contants.KEY_HOME_CLICK_ADJUST,Contants.HOME)
            showLoadingPopUp()
        }
        binding.duration1?.setOnClickListener {
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.duration_1.toString(),Contants.KEY_HOME_CLICK_DURATION,Contants.HOME)
            showLoadingPopUp()
        }

        binding.trendingMain?.setOnClickListener {
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.trending_main.toString(),Contants.KEY_HOME_CLICK_FILTER_TREND,Contants.HOME)
            showLoadingPopUp()
        }
        binding.trendingFrameMain?.setOnClickListener {
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.trendingFrame_main.toString(),Contants.KEY_HOME_CLICK_FRAME_TREND,Contants.HOME)
            showLoadingPopUp()
        }
        binding.ivSetting.setOnClickListener {
            openActivity(SettingActivity::class.java)
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.ivSetting.toString(),Contants.KEY_HOME_CLICK_SETTING,Contants.HOME)
        }
        binding.btnTemp.setOnClickListener {
            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.btnTemp.toString(),Contants.KEY_HOME_CLICK_TEMPLATE,Contants.HOME)
            openActivity(SelectTemplateActivity::class.java)
        }

//        binding.trimVd.setOnClickListener {
//            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.trimVd.toString(),Contants.KEY_HOME_CLICK_TRIM,Contants.HOME)
//            showLoadingPopUpVd()
//        }
//
//        binding.compressVd.setOnClickListener {
//            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.compressVd.toString(),Contants.KEY_HOME_CLICK_COMPRESS,Contants.HOME)
//            showLoadingPopUpVd()
//        }
//
//        binding.VideotoMp3.setOnClickListener {
//            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.VideotoMp3.toString(),Contants.KEY_HOME_CLICK_MP3,Contants.HOME)
//            showLoadingPopUpVd()
//        }
//        binding.CropVd.setOnClickListener {
//            VideoMakerApp.getAdEventTracker().logButtonClick(R.id.CropVd.toString(),Contants.KEY_HOME_CLICK_CROP,Contants.HOME)
//            showLoadingPopUpVd()
//        }



        RxBus.getDefault().subscribe(this, object : RxBus.Callback<EventBusData>() {
            override fun onEvent(event: EventBusData?) {
                event?.let {
                    if (event.key.equals("MY_PROJECT")) {
//                        FirebaseLogAnalyze.logEvent(applicationContext,Contants.HOME,Contants.KEY_HOME_CLICK_STUDIO)
                        openActivity(MyProjectActivity::class.java)
                    } else if (event.key.equals("NEW_PROJECT")) {
//                        FirebaseLogAnalyze.logEvent(applicationContext,Contants.HOME,Contants.KEY_HOME_CLICK_CREATE)
                        showLoadingPopUp()
//                        createNewProject()
                    }
//                    loadVideo()
                }
            }

        })
        PhotoDiscardDialog.getEvent().observe(this, Observer { isDiscard ->
            if (isDiscard) {
                showRatingDialog()
                ratingDialogAppearingTime = 0
            }
        })
    }

    override fun initView() {
    }

    private fun gotoListPhoto() {
        ImagePickerHelper.pick(
            this@HomeActivityV2,
            launcher,
        )
    }

//    private fun gotoVideo() {
//        VideoPickerHelper.pick(
//            this@HomeActivityV2,
//            launcherVd
//        )
//    }


    private fun createNewProject() {
        if (find_remoteConfig_ad(AdConfig.INTER_CREATE).isOn) {
            // Load và hiển thị quảng cáo trước
            showPreloadedAd(
                this,
                getString(R.string.AM_create_inter),
                object : AdShow_InterstitialCallback {
                    override fun onAdClicked(s: String, logAdClick: LogAdClick) {}

                    override fun onAdDismissed(s: String, logAdClosed: LogAdClosed) {
                        // Sau khi quảng cáo tắt, tiến hành xin quyền
                        requestPermissions()
                        requestPermission()
                    }

                    override fun onAdFailedToShow(
                        s: String,
                        adError: AdError,
                        logAdShowFailure: LogAdShowFailure
                    ) {
                        // Nếu quảng cáo lỗi, vẫn tiếp tục xin quyền
                        requestPermissions()
                        requestPermission()
                    }

                    override fun onAdImpression(
                        s: String,
                        logAdImpression: LogAdImpression,
                        logBidderPerformance: LogBidderPerformance
                    ) {}

                    override fun onAdShowed(s: String) {}
                },
                true
            )
        } else {
            // Không có quảng cáo, tiếp tục xin quyền luôn
            requestPermissions()
            requestPermission()
        }
    }

    // Hàm xử lý xin quyền
    private fun requestPermissions() {
        Dexter.withContext(this).withPermissions(*permission)
            .withListener(object : MultiplePermissionsListener {
                override fun onPermissionsChecked(multiplePermissionsReport: MultiplePermissionsReport) {
                    if (multiplePermissionsReport.areAllPermissionsGranted()) {
                        PopupManage.getInstance().countInterHomeClick += 1
                        gotoListPhoto()
                    } else if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied) {
                        SettingDialog.prewedding_showSettingDialog(this@HomeActivityV2)
                    }
                }

                override fun onPermissionRationaleShouldBeShown(
                    list: List<PermissionRequest>, permissionToken: PermissionToken
                ) {
                    permissionToken.continuePermissionRequest()
                }
            }).withErrorListener {
            }.onSameThread().check()
    }
    fun requestPermission() {
        Log.d("PermissionCheck", "Checking Android version: ${Build.VERSION.SDK_INT}")
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Log.d("PermissionCheck", "Requesting notification permission")
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    NOTIFICATION_PERMISSION_CODE
                )
            } else {
                Log.d("PermissionCheck", "Permission already granted")
            }
        } else {
            Log.d("PermissionCheck", "Android version < 13, no need to request permission")
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == NOTIFICATION_PERMISSION_CODE) {
            if (grantResults.size > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Người dùng đã cấp quyền
                Log.d("HOME", "Notification permission granted!")
            } else {
                // Người dùng từ chối quyền
                Log.d("HOME", "Notification permission denied!")
            }
        }
    }



//    private fun createNewProjectVd() {
//        Dexter.withContext(this).withPermissions(*permission)
//            .withListener(object : MultiplePermissionsListener {
//                override fun onPermissionsChecked(multiplePermissionsReport: MultiplePermissionsReport) {
//                    if (multiplePermissionsReport.areAllPermissionsGranted()) {
//                        PopupManage.getInstance().countInterHomeClick += 1
//                        gotoVideo()
//                    }
//                    if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied) {
//                        SettingDialog.prewedding_showSettingDialog(this@HomeActivityV2)
//                    }
//                }
//
//                override fun onPermissionRationaleShouldBeShown(
//                    list: List<PermissionRequest>, permissionToken: PermissionToken
//                ) {
//                    permissionToken.continuePermissionRequest()
//                }
//            }).withErrorListener {
//            }.onSameThread().check()
//    }

//    override fun initView() {
//
//    }

    @Deprecated("Deprecated in Java", ReplaceWith("finishAffinity()"))
    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        println("Home_Finish")
        finishAffinity()
    }


    fun getListAppFeature(): List<AppFeatureModel> {
        return listOf(
            AppFeatureModel(R.drawable.ic_filter, getString(R.string.filter_video)),
            AppFeatureModel(R.drawable.ic_format, getString(R.string.format_video)),
            AppFeatureModel(R.drawable.ic_mp3, getString(R.string.video_mp3)),
            AppFeatureModel(R.drawable.ic_audio, getString(R.string.add_audio)),
            AppFeatureModel(R.drawable.ic_adjust, getString(R.string.adjust_video)),
            AppFeatureModel(R.drawable.ic_duration, getString(R.string.duration_video)),
        )
    }

    private fun showInAppReview() {
        val manager = ReviewManagerFactory.create(this)
        manager.requestReviewFlow()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val reviewInfo = task.result
                    task.result
                    manager.launchReviewFlow(this, reviewInfo)
                    Log.e("InAppReview", "opening")
                }
            }
    }

    private var dialogShown = false  // Cờ kiểm tra xem dialog đã hiển thị hay chưa

    private fun showRatingDialog() {
        if (!dialogShown) {  // Kiểm tra nếu dialog chưa được hiển thị
            android.os.Handler(Looper.getMainLooper()).postDelayed({
                val builder = AlertDialog.Builder(this)
                val dialogView = layoutInflater.inflate(R.layout.popup_rating_layout, null)
                builder.setView(dialogView)
                val ratingDialog = builder.create()
                ratingDialog.show()

                val listener = RatingDialogListener()
                listener.initData(ratingDialog)

                listener.getEvent().observe(this, Observer { isFiveStar ->
                    if (isFiveStar) showInAppReview()
                })

                listener.getIsDismiss().observe(this, Observer { isDialogCancel ->
                    if (isDialogCancel) {
                        dialogShown = true  // Đặt cờ thành true sau lần hiển thị đầu tiên
                        ratingDialog.dismiss()
                    }
                })
            }, 500)
        }
    }

}