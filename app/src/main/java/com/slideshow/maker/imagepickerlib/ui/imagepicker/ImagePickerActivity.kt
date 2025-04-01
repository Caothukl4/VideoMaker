/*
 * Copyright (C) 2023 Image Picker
 * Author: Nguyen Hoang Lam <hoanglamvn90@gmail.com>
 */

package com.slideshow.maker.imagepickerlib.ui.imagepicker

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.Gravity
import android.view.View
import android.view.WindowMetrics
import android.widget.FrameLayout
import android.widget.PopupWindow
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.material.imageview.ShapeableImageView
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_BannerCallback
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.BannerAdManager
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData
import com.slideshow.maker.VideoMakerApp

import com.slideshow.maker.dialog.PhotoDiscardDialogV2
import com.slideshow.maker.imagepickerlib.helper.Constants
import com.slideshow.maker.imagepickerlib.helper.DeviceHelper
import com.slideshow.maker.imagepickerlib.helper.GlideHelper
import com.slideshow.maker.imagepickerlib.helper.ImageHelper
import com.slideshow.maker.imagepickerlib.helper.PermissionHelper
import com.slideshow.maker.imagepickerlib.helper.SelectionState
import com.slideshow.maker.imagepickerlib.helper.ToastHelper
import com.slideshow.maker.imagepickerlib.listener.OnFolderClickListener
import com.slideshow.maker.imagepickerlib.listener.OnImagePreviewListener
import com.slideshow.maker.imagepickerlib.listener.OnImageSelectListener
import com.slideshow.maker.imagepickerlib.model.Folder
import com.slideshow.maker.imagepickerlib.model.Image
import com.slideshow.maker.imagepickerlib.model.ImagePickerConfig
import com.slideshow.maker.imagepickerlib.model.StatusBarContent
import com.slideshow.maker.imagepickerlib.ui.camera.CameraModule
import com.slideshow.maker.imagepickerlib.ui.camera.OnImageReadyListener
import com.slideshow.maker.remotev2.Config_ad
import com.slideshow.maker.utils.Contants
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ImagepickerActivityImagepickerBinding


class ImagePickerActivity : AppCompatActivity(), OnFolderClickListener, OnImageSelectListener,
    OnImagePreviewListener {

    private lateinit var binding: ImagepickerActivityImagepickerBinding
    private lateinit var config: ImagePickerConfig
    private lateinit var viewModel: ImagePickerViewModel
    private var currentScreen="PickImageScreen"
    private val cameraModule = CameraModule()
    private var adRequestTime: Long = 0
    private var adDisplayStartTime: Long = 0
    private val backClickListener = View.OnClickListener {
        //confirm before back
//        FirebaseLogAnalyze.logEvent(
//            applicationContext,
//            Contants.MEDIA,
//            Contants.KEY_MEDIA_CLICK_BACK
//        )
        VideoMakerApp.getAdEventTracker().logButtonClick(R.id.back.toString(),Contants.KEY_MEDIA_CLICK_BACK, Contants.MEDIA)
        val photoDiscardDialog =
            PhotoDiscardDialogV2(this)
        photoDiscardDialog.window?.setBackgroundDrawable(ColorDrawable(0))
        photoDiscardDialog.setCancelable(false)
        photoDiscardDialog.show()
//        handleBackPress()
    }

    private val cameraClickListener = View.OnClickListener { captureImageWithPermission() }
    private val selectAllClickListener = View.OnClickListener { handleSelectAllImages() }
    private val unselectAllClickListener = View.OnClickListener { handleUnselectAllImages() }
    private val doneClickListener = View.OnClickListener { onDone() }
    private var popupWindow: PopupWindow? = null

    private val resultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                cameraModule.saveImage(this@ImagePickerActivity,
                    config,
                    object : OnImageReadyListener {
                        override fun onImageReady(images: ArrayList<Image>) {
                            if (config.isSingleSelectMode || images.isNotEmpty()) {
                                onSingleModeImageSelected(images.first())
                                return
                            }

                            fetchDataWithPermission()
                        }

                        override fun onImageNotReady() {
                            fetchDataWithPermission()
                        }
                    })
            }
        }

    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (intent == null) {
            finish()
            return
        }
VideoMakerApp.getAdEventTracker().logScreenView(currentScreen)
        config = intent.getParcelableExtra(Constants.EXTRA_CONFIG)!!
        config.initDefaultValues(this@ImagePickerActivity)

        // Setup status bar theme
        window.statusBarColor = Color.parseColor(config.customColor!!.statusBar)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars =
            config.statusBarContentMode == StatusBarContent.DARK

        GlideHelper.setConfig(
            config.isImageTransitionEnabled,
            config.customDrawable!!.loadingImagePlaceholder,
            config.customDrawable!!.errorImagePlaceholder
        )

        binding = ImagepickerActivityImagepickerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(
            this, ImagePickerViewModelFactory(this.application)
        )[ImagePickerViewModel::class.java]
        viewModel.apply {
            setConfig(config)
            result.observe(this@ImagePickerActivity) {
                val fragment = getCurrentFragment()
                if (fragment != null && fragment is ImageFragment) {
                    configSelectAllButtons(
                        fragment.getBucketId(), it.images, viewModel.selectedImages.value
                    )
                }
            }
            selectedImages.observe(this@ImagePickerActivity) {
//                binding.toolbar.showDoneButton(config.isAlwaysShowDoneButton || it.isNotEmpty())

                val fragment = getCurrentFragment()
                if (fragment != null && fragment is ImageFragment) {
                    configSelectAllButtons(
                        fragment.getBucketId(), viewModel.result.value?.images, it
                    )
                }
            }
        }
        adRequestTime = SystemClock.elapsedRealtime();

        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ALL_MEDIA_NATIVE).isOn) {
            val adconfig: Config_ad =
                FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ALL_MEDIA_NATIVE)

            val nativeAdProperties =
                NativeAdManager.NativeAdProperties(
                    adconfig.ctaColor,
                    adconfig.backGroundColor,
                    adconfig.textContentColor,
                    adconfig.textCTAColor
                )
            adRequestTime = SystemClock.elapsedRealtime();
            if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ALL_MEDIA_NATIVE).isOn) {
                NativeAdManager_preloadLiveData.showPreloadedAd(
                    this,
                    binding.bannerCollapView,
                    adconfig.layoutTemplate,
                    nativeAdProperties,
                    getString(R.string.AM_all_media_native), object: AdLoad_NativeCallback {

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

        setupViews()

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                handleBackPress()
            }
        })

//        loadAdsSelectPhoto()
    }

    // Get the ad size with screen width.
    private val adSize: AdSize
        get() {
            val displayMetrics = resources.displayMetrics
            val adWidthPixels =
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    val windowMetrics: WindowMetrics = this.windowManager.currentWindowMetrics
                    windowMetrics.bounds.width()
                } else {
                    displayMetrics.widthPixels
                }
            val density = displayMetrics.density
            val adWidth = (adWidthPixels / density).toInt()
            return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(this, adWidth)
        }


    override fun onResume() {
        super.onResume()
        fetchDataWithPermission()
        // Add new ad
//        loadAdsSelectPhoto()
    }

    private fun setupViews() {
//        binding.buttonDoneNew.setOnClickListener(object: OnClickListener {
//            override fun onClick(p0: View?) {
//                onDone()
//            }
//        })

        binding.toolbar.apply {
            setConfig(config)
            setOnBackClickListener(backClickListener)
            setOnCameraClickListener(cameraClickListener)
            setOnSelectAllClickListener(selectAllClickListener)
            setOnUnselectAllClickListener(unselectAllClickListener)
            setOnDoneClickListener(doneClickListener)
        }

        binding.snackbar.config(config)

        // code thêm vào
        //val initialFragment: Fragment = FolderFragment.newInstance(config.folderGridCount)
        // supportFragmentManager.beginTransaction()
        //  .replace(R.id.fragmentContainer, initialFragment)
        // .commit()

        val initialFragment =
            if (config.isFolderMode) FolderFragment.newInstance(config.folderGridCount)
            else ImageFragment.newInstance(config.imageGridCount)

        supportFragmentManager.beginTransaction().replace(R.id.fragmentContainer, initialFragment)
            .commit()


    }

    private fun getCurrentFragment(): Fragment? =
        supportFragmentManager.findFragmentById(R.id.fragmentContainer)


    private fun isFolderFragment(): Boolean {
        val fragment = getCurrentFragment()
        return fragment != null && fragment is FolderFragment
    }

    public fun handleBackPress() {
        if (supportFragmentManager.backStackEntryCount > 0) {
            supportFragmentManager.popBackStackImmediate()
            if (isFolderFragment()) {
                binding.toolbar.setTitle(config.folderTitle)
            }
        } else {
            finishPickImages(config.selectedImages)
        }


        finish()


    }

    private fun fetchDataWithPermission() {
        val readPermission =
            if (DeviceHelper.isMinSdk33) Manifest.permission.READ_MEDIA_IMAGES else Manifest.permission.READ_EXTERNAL_STORAGE

        when (PermissionHelper.checkPermission(this@ImagePickerActivity, readPermission)) {
            PermissionHelper.STATUS.GRANTED -> fetchData()

            PermissionHelper.STATUS.NOT_GRANTED -> PermissionHelper.requestAllPermissions(
                this@ImagePickerActivity, arrayOf(readPermission), Constants.RC_READ_PERMISSION
            )

            PermissionHelper.STATUS.DENIED -> PermissionHelper.requestAllPermissions(
                this@ImagePickerActivity, arrayOf(readPermission), Constants.RC_READ_PERMISSION
            )

            else -> binding.snackbar.show(
                config.customMessage?.noPhotoAccessPermission
            ) {
                PermissionHelper.openAppSettings(this@ImagePickerActivity)
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<String>, grantResults: IntArray
    ) {
        when (requestCode) {
            Constants.RC_READ_PERMISSION -> {
                if (PermissionHelper.hasGranted(grantResults)) {
                    fetchData()
                } else {
                    finish()
                }
            }

            Constants.RC_WRITE_PERMISSION, Constants.RC_CAMERA_PERMISSION -> {
                if (PermissionHelper.hasGranted(grantResults)) {
                    captureImage()
                }
            }

            else -> {
                super.onRequestPermissionsResult(requestCode, permissions, grantResults)
            }
        }
    }

    private fun fetchData() = viewModel.fetchImages()

    private fun onDone() {

//        FirebaseLogAnalyze.logEvent(
//            applicationContext,
//            Contants.MEDIA,
//            Contants.KEY_MEDIA_CLICK_NEXT
//        )
        VideoMakerApp.getAdEventTracker().logButtonClick(R.id.text_toolbar_done.toString(),Contants.KEY_MEDIA_CLICK_NEXT, Contants.MEDIA)
        val selectedImages = viewModel.selectedImages.value
        finishPickImages(selectedImages ?: arrayListOf())
        finish()


    }

    override fun onPause() {
        super.onPause()
        VideoMakerApp.getRoasManager().sendSessionReport();

    }
    private fun handleSelectAllImages() {
        val fragment = getCurrentFragment()
        if (fragment != null && fragment is ImageFragment) {
            fragment.selectAllImages()
        }
    }

    private fun handleUnselectAllImages() {
        val fragment = getCurrentFragment()
        if (fragment != null && fragment is ImageFragment) {
            fragment.unselectAllImages()
        }
    }

    private fun configSelectAllButtons(
        bucketId: Long?, images: ArrayList<Image>?, selectedImages: ArrayList<Image>?
    ) {
        if (config.isSingleSelectMode) return

        val state = ImageHelper.getBucketSelectionState(
            images, selectedImages, bucketId
        )

        when (state) {
            SelectionState.SELECTED -> {
                if (config.isUnselectAllEnabled) {
                    binding.toolbar.hideSelectAllButton()
                    binding.toolbar.showUnselectAllButton()
                } else {
                    binding.toolbar.hideSelectButtons()
                }
            }

            else -> {
                val imagesByBucketCount = ImageHelper.filter(images, bucketId).size
                val selectedImagesCount = selectedImages?.size ?: 0

                if (config.isSelectAllEnabled && config.limitSize >= selectedImagesCount + imagesByBucketCount) {
                    binding.toolbar.showSelectAllButton()
                    binding.toolbar.hideUnselectAllButton()
                } else {
                    binding.toolbar.hideSelectButtons()
                }
            }
        }
    }

    private fun captureImageWithPermission() {
        val isCameraPermissionDeclared = PermissionHelper.isPermissionDeclared(
            this@ImagePickerActivity, Manifest.permission.CAMERA
        )

        if (DeviceHelper.isMinSdk29) {
            if (isCameraPermissionDeclared) {
                val cameraPermission = Manifest.permission.CAMERA
                when (PermissionHelper.checkPermission(
                    this@ImagePickerActivity, cameraPermission
                )) {
                    PermissionHelper.STATUS.GRANTED -> captureImage()

                    PermissionHelper.STATUS.NOT_GRANTED -> PermissionHelper.requestAllPermissions(
                        this@ImagePickerActivity,
                        arrayOf(cameraPermission),
                        Constants.RC_CAMERA_PERMISSION
                    )

                    PermissionHelper.STATUS.DENIED -> PermissionHelper.requestAllPermissions(
                        this@ImagePickerActivity,
                        arrayOf(cameraPermission),
                        Constants.RC_CAMERA_PERMISSION
                    )

                    else -> binding.snackbar.show(
                        config.customMessage!!.noCameraPermission
                    ) {
                        PermissionHelper.openAppSettings(this@ImagePickerActivity)
                    }
                }
            } else {
                captureImage()
            }
        } else {
            if (isCameraPermissionDeclared) {
                val statuses = PermissionHelper.checkPermissions(
                    this@ImagePickerActivity,
                    arrayOf(Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                )

                if (statuses[0] == PermissionHelper.STATUS.GRANTED && statuses[1] == PermissionHelper.STATUS.GRANTED) {
                    captureImage()
                } else if (statuses[0] == PermissionHelper.STATUS.DISABLED && statuses[1] == PermissionHelper.STATUS.DISABLED) {
                    binding.snackbar.show(
                        config.customMessage?.noCameraPermission
                    ) {
                        PermissionHelper.openAppSettings(this@ImagePickerActivity)
                    }
                } else if (statuses[0] == PermissionHelper.STATUS.DISABLED) {
                    binding.snackbar.show(
                        config.customMessage?.noCameraPermission
                    ) {
                        PermissionHelper.openAppSettings(this@ImagePickerActivity)
                    }
                } else if (statuses[1] == PermissionHelper.STATUS.DISABLED) {
                    binding.snackbar.show(
                        config.customMessage?.noPhotoAccessPermission
                    ) {
                        PermissionHelper.openAppSettings(this@ImagePickerActivity)
                    }
                } else {
                    val requestPermissions = ArrayList<String>()
                    for ((index, value) in statuses.withIndex()) {
                        if (value == PermissionHelper.STATUS.NOT_GRANTED || value == PermissionHelper.STATUS.DENIED) {
                            requestPermissions.add(if (index == 0) Manifest.permission.CAMERA else Manifest.permission.WRITE_EXTERNAL_STORAGE)
                        }
                    }

                    PermissionHelper.requestAllPermissions(
                        this@ImagePickerActivity,
                        requestPermissions.toTypedArray(),
                        Constants.RC_CAMERA_PERMISSION
                    )
                }
            } else {
                val writePermission = Manifest.permission.WRITE_EXTERNAL_STORAGE
                when (PermissionHelper.checkPermission(
                    this,
                    writePermission,
                )) {
                    PermissionHelper.STATUS.GRANTED -> captureImage()

                    PermissionHelper.STATUS.NOT_GRANTED -> PermissionHelper.requestAllPermissions(
                        this@ImagePickerActivity,
                        arrayOf(writePermission),
                        Constants.RC_WRITE_PERMISSION
                    )

                    PermissionHelper.STATUS.DENIED -> PermissionHelper.requestAllPermissions(
                        this@ImagePickerActivity,
                        arrayOf(writePermission),
                        Constants.RC_WRITE_PERMISSION
                    )

                    else -> binding.snackbar.show(
                        config.customMessage?.noPhotoAccessPermission
                    ) {
                        PermissionHelper.openAppSettings(this@ImagePickerActivity)
                    }
                }
            }
        }
    }


    private fun captureImage() {
        if (!DeviceHelper.checkCameraAvailability(this)) {
            return
        }

        val intent = cameraModule.getCameraIntent(this@ImagePickerActivity, config)
        if (intent == null) {
            ToastHelper.show(this, getString(R.string.imagepicker_error_camera))
            return
        }

        resultLauncher.launch(intent)
    }

    fun finishPickImages(images: ArrayList<Image>) {
        val data = Intent()
        data.putParcelableArrayListExtra(Constants.EXTRA_IMAGES, images)
        setResult(Activity.RESULT_OK, data)
        finish()
    }


    override fun onFolderClick(folder: Folder) {
        supportFragmentManager.beginTransaction().add(
            R.id.fragmentContainer,
            ImageFragment.newInstance(folder.bucketId, config.imageGridCount)
        ).addToBackStack(null).commit()

        binding.toolbar.setTitle(folder.name)
        configSelectAllButtons(
            folder.bucketId, viewModel.result.value?.images, viewModel.selectedImages.value
        )
    }

    override fun onSelectedImagesChanged(selectedImages: ArrayList<Image>) {
        viewModel.selectedImages.value = selectedImages
    }

    override fun onSingleModeImageSelected(image: Image) {
        finishPickImages(ImageHelper.singleListFromImage(image))
    }

    override fun onShowImagePreview(image: Image) {
        val previewLayout =
            layoutInflater.inflate(R.layout.imagepicker_image_preview, null)
        val imageView = previewLayout.findViewById<ShapeableImageView>(R.id.image)

        popupWindow = PopupWindow(
            previewLayout,
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.MATCH_PARENT
        )
        popupWindow?.animationStyle = R.style.imagepicker_ImagePreviewPopupWindow
        popupWindow?.showAtLocation(previewLayout, Gravity.CENTER, 0, 0)

        GlideHelper.loadPreviewImage(imageView, image.uri)

        Handler(Looper.getMainLooper()).postDelayed({
            binding.overlay.visibility = View.VISIBLE
        }, 100)
    }

    override fun onHideImagePreview() {
        popupWindow?.dismiss()
        binding.overlay.visibility = View.GONE
    }

    // Add new ad

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        if (!FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ALL_MEDIA_BANNER_COLLAB).isOn) {
            binding.itemAds.removeAllViews()
        }

    }

    /* code nguyên bản gốc

    private fun loadAdsSelectPhoto() {
        val context = VideoMakerApp.getInstance().applicationContext
        if (remoteConfig.isNativeSelectPhotoHigh) {
            binding.bannerNative.keyAds =
                context.getString(R.string.key_ads_native_select_photo_view_high)
            println("loadAdsSelectPhoto [HIGH] NativeSmallViewLight_Key:" + binding.bannerNative.keyAds)
            binding.bannerNative.setAdListener(object : AdsAppListener {
                override fun onLoaded(isLoaded: Boolean) {
                    if (!isLoaded) {
                        loadAdsSelectPhotoNormal(context)
                    }
                    binding.bannerNative.setAdListener(null)
                }

                override fun onClick() {

                }
            })
            binding.bannerNative.loadAds()
        } else {
            loadAdsSelectPhotoNormal(context)
        }
    }

    private fun loadAdsSelectPhotoNormal(context: Context) {
        if (remoteConfig.isNativeSelectPhoto) {
            binding.bannerNative.keyAds =
                context.getString(R.string.key_ads_native_select_photo_view)
            println("loadAdsSelectPhoto NativeSmallViewLight_Key:" + binding.bannerNative.keyAds)
            binding.bannerNative.loadAds()
        }
    }

     */
}