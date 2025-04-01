package com.slideshow.maker.features.project

import android.content.Intent
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.SystemClock
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.widget.AppCompatImageView
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.nativead.NativeAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.findKeyConfig
import com.karumi.dexter.Dexter
import com.karumi.dexter.MultiplePermissionsReport
import com.karumi.dexter.PermissionToken
import com.karumi.dexter.listener.PermissionRequest
import com.karumi.dexter.listener.multi.MultiplePermissionsListener
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData
import com.slideshow.maker.Activitie.SelectedPhotoActivity
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.ads.popup.PopupManage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.dialog.PhotoDiscardDialogV2
import com.slideshow.maker.dialog.SettingDialog
import com.slideshow.maker.ex.pushBundle
import com.slideshow.maker.features.home.adapter.RecentProjectAdapter
import com.slideshow.maker.features.project.adapter.OnVideoClickListener
import com.slideshow.maker.features.project.adapter.VideoAdapter
import com.slideshow.maker.features.video.FinalVideoActivity
import com.slideshow.maker.helper.ImagePickerHelper
import com.slideshow.maker.imagepickerlib.listener.OnDeleteMode
import com.slideshow.maker.imagepickerlib.ui.imagepicker.registerImagePicker
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.model.VideoSampleModel
import com.slideshow.maker.remotev2.Config_ad
import com.slideshow.maker.utils.EmptyUtils
import com.slideshow.maker.utils.RecyclerUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityMyProjectBinding

class MyProjectActivity : BaseActivity<ActivityMyProjectBinding, MyProjectViewModel>(),
    OnVideoClickListener {

    private lateinit var adapter: RecentProjectAdapter
    private var isDeleteMode = false
    private var listener: OnDeleteMode? = null
    private lateinit var videoAdapter: VideoAdapter
    private var adRequestTime: Long = 0
    private var adDisplayStartTime: Long = 0
    private var currentScreen="MyProjectScreen"

    /*override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Khởi tạo adapter và RecyclerView
        adapter = RecentProjectAdapter()
        binding.recyclerView.adapter = adapter

        binding.deleteOption.setOnClickListener {
            binding.deleteOption.visibility = View.VISIBLE
        }
        //changeColor()
    }*/
    override fun onVideoClick(video: VideoSampleModel) {


        val intent = Intent(this, DetailSampleVideoActivity::class.java)
        intent.putExtra("VIDEO_NAME", video.nameVideo)
//            intent.putExtra("VIDEO_SOURCE", video.videoSource.toString())
        Log.d("S", video.videoSource.toString())
        startActivity(intent)


    }

    private lateinit var ln: LinearLayout
    private lateinit var appC: AppCompatImageView
    private fun changeColor() {
        ln = findViewById(R.id.deleteOption)
        ln.setOnClickListener {
            Toast.makeText(applicationContext, "click", Toast.LENGTH_SHORT).show()
        }
    }

    private val launcher = registerImagePicker { imageList ->
        if (imageList.isNotEmpty()) {
            ImagePickerHelper.handleReceiveImage(
                SelectedPhotoActivity::class.java,
                imageList,
                this@MyProjectActivity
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

    private val recentProjectAdapter by lazy { RecentProjectAdapter() }


    override fun initData() {
        initAdapter()
        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen)
    }

    private fun initAdapter() {
        // Cài đặt RecyclerView với adapter
        RecyclerUtils.setLinearLayoutManager(this, binding.recyclerView, recentProjectAdapter)
        // Xử lý click item
        //recentProjectAdapter.setOnClickItemRecyclerView { video, _ -> openVideo(video) }


        val videoList = listOf(
            VideoSampleModel("A beautiful day", R.drawable.sample_image1, R.raw.video2),
            VideoSampleModel("Travel", R.drawable.sample_image2, R.raw.video1),
            VideoSampleModel("Love", R.drawable.sample_image3, R.raw.video4),
            VideoSampleModel("Nice day", R.drawable.sample_image4, R.raw.video3)
        )
        videoAdapter = VideoAdapter(videoList, this)
        binding.recyclerView1.layoutManager = GridLayoutManager(this, 2)
        val spacingInPixels = resources.getDimensionPixelSize(R.dimen.space_for_items_rview)
        binding.recyclerView1.addItemDecoration(SpacingItemDecoration(spacingInPixels))
        binding.recyclerView1.adapter = videoAdapter


        // Lấy danh sách dự án từ ViewModel
        viewModel.getListMyProject { projectList ->
            binding.llEmpty.visibility =
                if (EmptyUtils.isEmpty(projectList)) View.VISIBLE else View.GONE
            recentProjectAdapter.setList(projectList) // Cập nhật danh sách vào adapter
        }
        binding.llEmpty.visibility =
            if (recentProjectAdapter.itemCount == 0) View.VISIBLE else View.GONE
        listener = recentProjectAdapter
    }

    override fun onResume() {
        super.onResume()
        //if (recentProjectAdapter.itemCount >= 1) {
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.STUIO_NATIVE).isOn) {
            val adconfig: Config_ad =
                FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.STUIO_NATIVE)

            val nativeAdProperties =
                NativeAdManager.NativeAdProperties(
                    adconfig.ctaColor,
                    adconfig.backGroundColor,
                    adconfig.textContentColor,
                    adconfig.textCTAColor
                )

            if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.STUIO_NATIVE).isOn) {
                adRequestTime = SystemClock.elapsedRealtime()
//                analyticsHelper.logAdRequested(getString(R.string.studio_native), "native");
                NativeAdManager_preloadLiveData.showPreloadedAd(
                    this,
                    findViewById(R.id.nativeHomeView),
                    adconfig.layoutTemplate,
                    nativeAdProperties,
                    getString(R.string.studio_native), object : AdLoad_NativeCallback {


                        override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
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

        } else {
            binding.nativeHomeView.visibility = View.GONE
        }

        //} else {
        // binding.nativeHomeView.visibility = View.GONE
        // }
        recentProjectAdapter.notifyDataSetChanged()
    }

    private fun openVideo(video: VideoModel) {
        // Mở activity xem video
        openActivity(FinalVideoActivity::class.java, pushBundle(video))

    }

    override fun initListener() {
        binding.deleteOption.setOnClickListener {
            listener?.toogleDeleteMode(!isDeleteMode)
            isDeleteMode = !isDeleteMode
            if (binding.iconTrash.drawable.constantState == getDrawable(R.drawable.trashe)?.constantState) {
                binding.iconTrash.setImageResource(R.drawable.deletestudio2) // Đổi sang hình ảnh mới

            } else {
                binding.iconTrash.setImageResource(R.drawable.trashe) // Quay lại hình ảnh thùng rác
            }
        }

        binding.textViewCreate.setOnClickListener {

            createNewProject()

        }

        // Quan sát sự kiện danh sách dự án
        recentProjectAdapter.event.observe(this, Observer { isProjectListEmpty ->
            if (isProjectListEmpty) {
                binding.llEmpty.visibility = View.VISIBLE
            }
        })

        binding.backMyProjectBtn.setOnClickListener {
            //confirm before back
            val photoDiscardDialog =
                PhotoDiscardDialogV2(this)
            photoDiscardDialog.window?.setBackgroundDrawable(ColorDrawable(0))
            photoDiscardDialog.setCancelable(false)
            photoDiscardDialog.show()
//            onBackPressedDispatcher.onBackPressed()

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
//                        AdMobManage.getInstance().showAdsPopup(AdsManager.interstitialAdHome) {
                        gotoListPhoto() // Proceed to the next screen after ad is closed
//                        }
                    }

                    if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied) {
                        SettingDialog.prewedding_showSettingDialog(this@MyProjectActivity)
                    }
                }

                override fun onPermissionRationaleShouldBeShown(
                    list: List<PermissionRequest>, permissionToken: PermissionToken
                ) {
                    permissionToken.continuePermissionRequest()
                }
            }).withErrorListener {
                Toast.makeText(
                    this@MyProjectActivity.applicationContext,
                    "Error occurred!",
                    Toast.LENGTH_SHORT
                ).show()
            }.onSameThread().check()

        recentProjectAdapter.notifyDataSetChanged()
    }

    override fun onPause() {
        super.onPause()
        VideoMakerApp.getRoasManager().sendSessionReport();

    }

    private fun gotoListPhoto() {
        ImagePickerHelper.pick(
            this@MyProjectActivity,
            launcher
        )
        recentProjectAdapter.notifyDataSetChanged()
    }

    override fun initView() {
        // Bạn có thể thêm mã khởi tạo giao diện tại đây nếu cần
    }

}