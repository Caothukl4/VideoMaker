package com.slideshow.maker.features.home

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.lifecycle.Observer
import androidx.work.Data
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequest
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.play.core.review.ReviewManagerFactory
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.karumi.dexter.Dexter
import com.karumi.dexter.MultiplePermissionsReport
import com.karumi.dexter.PermissionToken
import com.karumi.dexter.listener.PermissionRequest
import com.karumi.dexter.listener.multi.MultiplePermissionsListener
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_livedata.NativeAdManager_preloadLiveData
import com.slideshow.maker.Activitie.SelectedPhotoActivity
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
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityHomeV2Binding
import java.util.concurrent.TimeUnit


class HomeActivityV2 : BaseActivity<ActivityHomeV2Binding, HomeViewModel>() {

    private var ratingDialogAppearingTime = 1
    private var locate = ""
    private lateinit var nativeCreateSuccess: NativeVideoCreationView

    private val recentProjectImageAdapter: RecentProjectImageAdapter by lazy {
        RecentProjectImageAdapter(
            this,
            VideoStoreManager.getListVideo().take(3),
            RecentProjectImageAdapter.OnItemClickListener { video ->
                openVideo(video)
            })
    };

//    private val appFeatureAdapter : AppFeatureAdapter by lazy {
//        AppFeatureAdapter(this, getListAppFeature(), AppFeatureAdapter.OnItemClickListener {createNewProject()})
//    }


    private val launcher = registerImagePicker { imageList ->
        if (imageList.isNotEmpty()) {
            ImagePickerHelper.handleReceiveImage(
                SelectedPhotoActivity::class.java,
                imageList,
                this@HomeActivityV2
            )
        }
    }

    private val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) arrayOf(
        "android.permission.READ_MEDIA_IMAGES",
        "android.permission.READ_MEDIA_VIDEO",
        "android.permission.READ_MEDIA_AUDIO"
    ) else arrayOf(
        "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"
    )

//    private fun initReminder(data:Data) {
////        WorkManager.getInstance(this).cancelUniqueWork("video_edit_reminder_editing")
//        val reminderWork: PeriodicWorkRequest = PeriodicWorkRequestBuilder<ReminderWorker>(15, TimeUnit.MINUTES)
//            .setInputData(data)
//            .addTag("case1")
//            .build()
//        Log.d("SplashActivity", "ReminderWorker has been scheduled!")
//        WorkManager.getInstance(this).enqueueUniquePeriodicWork("video_edit_reminder",ExistingPeriodicWorkPolicy.UPDATE,reminderWork)
//    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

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

            val adUnitIdsNative: MutableList<String> = ArrayList()
            if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.HOME_NATIVE).isOn) {
                NativeAdManager_preloadLiveData.showPreloadedAd(
                    this,
                    findViewById(R.id.bannerAds),
                    adconfig.layoutTemplate,
                    nativeAdProperties,
                    getString(R.string.AM_home_native_1), object : AdLoad_NativeCallback {
                        override fun onAdFailedToLoad(loadAdError: LoadAdError) {

                        }

                        override fun onAdLoaded() {

                        }

                        override fun onPaidEvent(adValue: AdValue, s: String, nativeAd: NativeAd) {
                        }
                    }
                )
            }




        }

        Log.d("AdsDebug", "Loading ads in HomeActivity")

        // Các logi khởi tạo khác nếu có
//        initData()
    }


    override fun initData() {
        var data: Data = Data.Builder()
            .putString("reminder_type", "open_app")
            .build()
//        initReminder(data)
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

    fun showLoadingPopUp(){
        val loadingDialogApp2 =
            LoadingDialogAppV2(this,this::createNewProject)
        loadingDialogApp2.show()
        Handler(Looper.getMainLooper()).postDelayed({
            loadingDialogApp2.dismiss()
            createNewProject()
            // Chuyển sang màn hình khác hoặc thực hiện hành động tiếp theo
        }, 3000)
    }
    override fun initListener() {
        binding.ivSetting.setOnClickListener {
            openActivity(SettingActivity::class.java)
        }
        // id bntHome them vao trong home.xml cho imagebutton
        binding.btnHome.setOnClickListener {
            showLoadingPopUp()

        }
        binding.myProject.setOnClickListener {
//            AdMobManage.getInstance().showAdsPopup(
//                interstitialAdSelectPhoto
//            ) {
            showLoadingPopUp()
//            createNewProject()
//            }
        }
        binding.formatVd.setOnClickListener {
            showLoadingPopUp()

        }
        binding.musicEd?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            showLoadingPopUp()
            //            }
        }


        binding.filterVideo?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            showLoadingPopUp()
            //            }
        }
        binding.filterVideoV2?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            showLoadingPopUp()
            //            }
        }
        binding.musicEd1?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            showLoadingPopUp()
            //            }
        }
        binding.duration1?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            showLoadingPopUp()
            //            }
        }

        binding.trendingMain?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            showLoadingPopUp()
            //            }
        }
        binding.trendingFrameMain?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            showLoadingPopUp()
            //            }
        }

        binding.btnCreateProject.setOnClickListener {
            openActivity(MyProjectActivity::class.java)
        }


        RxBus.getDefault().subscribe(this, object : RxBus.Callback<EventBusData>() {
            override fun onEvent(event: EventBusData?) {
                event?.let {
                    if (event.key.equals("MY_PROJECT")) {
                        openActivity(MyProjectActivity::class.java)
                    } else if (event.key.equals("NEW_PROJECT")) {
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
            launcher
        )
    }

    private fun createNewProject() {
        Dexter.withContext(this).withPermissions(*permission)
            .withListener(object : MultiplePermissionsListener {
                override fun onPermissionsChecked(multiplePermissionsReport: MultiplePermissionsReport) {
                    if (multiplePermissionsReport.areAllPermissionsGranted()) {
                        PopupManage.getInstance().countInterHomeClick += 1
//                        if (PopupManage.getInstance().checkShowHomeItemClick()) {
//                            AdMobManage.getInstance().showAdsPopup(AdsManager.interstitialAdHome) {
                        gotoListPhoto()

//                            }
//                        } else {
//                            gotoListPhoto()
//                        }
                    }
                    if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied) {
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