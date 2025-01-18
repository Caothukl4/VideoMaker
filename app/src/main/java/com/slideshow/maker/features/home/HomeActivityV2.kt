package com.slideshow.maker.features.home

import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Looper
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.viewbinding.ViewBinding
import com.google.android.play.core.review.ReviewManagerFactory
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.karumi.dexter.Dexter
import com.karumi.dexter.MultiplePermissionsReport
import com.karumi.dexter.PermissionToken
import com.karumi.dexter.listener.PermissionRequest
import com.karumi.dexter.listener.multi.MultiplePermissionsListener
import com.slideshow.maker.Activitie.SelectedPhotoActivity
import com.slideshow.maker.ads.natip.NativeSmallViewLight
import com.slideshow.maker.ads.natip.NativeVideoCreationView
import com.slideshow.maker.ads.nativev2.AdsNativeListener
import com.slideshow.maker.ads.nativev2.NativeUtils_Home
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadOnBoarding1
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadOnBoarding3
import com.slideshow.maker.ads.popup.PopupManage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.dialog.PhotoDiscardDialog
import com.slideshow.maker.dialog.SettingDialog
import com.slideshow.maker.eventbus.EventBusData
import com.slideshow.maker.eventbus.RxBus
import com.slideshow.maker.ex.pushBundle
import com.slideshow.maker.features.home.adapter.RecentProjectImageAdapter
import com.slideshow.maker.features.project.MyProjectActivity
import com.slideshow.maker.features.setting.SettingActivity
import com.slideshow.maker.features.video.FinalVideoActivity
import com.slideshow.maker.helper.ImagePickerHelper
import com.slideshow.maker.imagepickerlib.ui.imagepicker.registerImagePicker
import com.slideshow.maker.listener.RatingDialogListener
import com.slideshow.maker.model.AppFeatureModel
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.storage.VideoStoreManager
import com.slideshow.maker.storage.data.StorageLocal
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityHomeBinding
import com.triple.photo.video.maker.databinding.ActivityHomeV2Binding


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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Chuyển đổi sang binding khác

        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.HOME_NATIVE).isOn) {
            NativeUtils_Home.instance?.showNative(object :
                AdsNativeListener {
                override fun onLoaded(
                    isLoaded: Boolean,
                    nativeCustom: NativeSmallViewLight?
                ) {

                    if (isFinishing || isDestroyed) {
                        return;
                    }
                    if (isLoaded) {
                        if (nativeCustom != null) {
                            if (nativeCustom.parent != null) {
                                (nativeCustom.parent as? ViewGroup)?.removeView(nativeCustom)
                            }
                            binding.bannerAds.removeAllViews()
                            binding.bannerAds.addView(nativeCustom)
                            // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                        }
                    } else {

                        binding.bannerAds.addView(
                            LayoutInflater.from(this@HomeActivityV2).inflate(R.layout.item_loading_native_ads_small_light, null)
                        )
                        binding.bannerAds.visibility = View.VISIBLE
                        NativeUtils_Home.instance?.loadAdsCustomNativeNshow(
                            getString(R.string.AM_home_native_1),
                            getString(R.string.AM_home_native_2),
                            getString(R.string.AM_home_native_3), object :
                                AdsNativeListener {
                                override fun onLoaded(
                                    isLoaded: Boolean,
                                    nativeCustom: NativeSmallViewLight?
                                ) {

                                    if (isFinishing || isDestroyed) {
                                        return;
                                    }
                                    if (isLoaded) {
                                        if (nativeCustom != null) {
                                            if (nativeCustom.parent != null) {
                                                (nativeCustom.parent as? ViewGroup)?.removeView(nativeCustom)
                                            }
                                            binding.bannerAds.removeAllViews()
                                            binding.bannerAds.addView(nativeCustom)
                                            // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                                        }
                                    } else {
                                        if (nativeCustom != null) {
                                            if (nativeCustom.parent != null) {
                                                (nativeCustom.parent as? ViewGroup)?.removeView(nativeCustom)
                                            }
                                            binding.bannerAds.removeAllViews()
                                            // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                                        }
                                        binding.bannerAds.visibility = View.GONE
                                    }

                                }

                                override fun onClick() {

                                }

                            })


                    }

                }

                override fun onClick() {

                }

            })









        }

        Log.d("AdsDebug", "Loading ads in HomeActivity")

        // Các logi khởi tạo khác nếu có
//        initData()
    }


    override fun initData() {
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


    override fun initListener() {
        binding.ivSetting.setOnClickListener {
            openActivity(SettingActivity::class.java)
        }
        // id bntHome them vao trong home.xml cho imagebutton
        binding.btnHome.setOnClickListener {
            createNewProject()
        }
        binding.myProject.setOnClickListener {
//            AdMobManage.getInstance().showAdsPopup(
//                interstitialAdSelectPhoto
//            ) {
            createNewProject()
//            }
        }
        binding.formatVd.setOnClickListener {

            createNewProject()

        }
        binding.musicEd?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            createNewProject()
            //            }
        }


        binding.filterVideo?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            createNewProject()
            //            }
        }
        binding.filterVideoV2?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            createNewProject()
            //            }
        }
        binding.musicEd1?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            createNewProject()
            //            }
        }
        binding.duration1?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            createNewProject()
            //            }
        }

        binding.trendingMain?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            createNewProject()
            //            }
        }
        binding.trendingFrameMain?.setOnClickListener {
            //            AdMobManage.getInstance().showAdsPopup(
            //                interstitialAdSelectPhoto
            //            ) {
            createNewProject()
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
                        createNewProject()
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