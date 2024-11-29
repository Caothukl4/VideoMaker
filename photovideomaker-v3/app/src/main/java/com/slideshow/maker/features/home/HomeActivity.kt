package com.slideshow.maker.features.home

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.os.Build
import android.os.Looper
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.GridLayoutManager
import com.slideshow.maker.Activitie.SelectedPhotoActivity
import com.slideshow.maker.ads.AdMobManage
import com.slideshow.maker.ads.AdsManager
import com.slideshow.maker.ads.popup.PopupManage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.dialog.PhotoDiscardDialog
import com.slideshow.maker.dialog.SettingDialog
import com.slideshow.maker.eventbus.EventBusData
import com.slideshow.maker.eventbus.RxBus
import com.slideshow.maker.ex.pushBundle
import com.slideshow.maker.features.home.adapter.AppFeatureAdapter
import com.slideshow.maker.features.home.adapter.RecentProjectImageAdapter
import com.slideshow.maker.features.project.MyProjectActivity
import com.slideshow.maker.features.setting.SettingActivity
import com.slideshow.maker.features.video.FinalVideoActivity
import com.slideshow.maker.helper.ImagePickerHelper
import com.slideshow.maker.imagepickerlib.ui.imagepicker.registerImagePicker
import com.slideshow.maker.listener.RatingDialogListener
import com.slideshow.maker.model.AppFeatureModel
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.remote.FbRemoteConfig
import com.slideshow.maker.storage.VideoStoreManager
import com.google.android.play.core.review.ReviewManagerFactory
import com.karumi.dexter.Dexter
import com.karumi.dexter.MultiplePermissionsReport
import com.karumi.dexter.PermissionToken
import com.karumi.dexter.listener.PermissionRequest
import com.karumi.dexter.listener.multi.MultiplePermissionsListener
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityHomeBinding


class HomeActivity : BaseActivity<ActivityHomeBinding, HomeViewModel>() {

    private var ratingDialogAppearingTime = 0

    private val recentProjectImageAdapter : RecentProjectImageAdapter by lazy {
        RecentProjectImageAdapter(this, VideoStoreManager.getListVideo().take(3), RecentProjectImageAdapter.OnItemClickListener { video ->
            openVideo(video)
        })
    };

    private val appFeatureAdapter : AppFeatureAdapter by lazy {
        AppFeatureAdapter(this, getListAppFeature(), AppFeatureAdapter.OnItemClickListener {createNewProject()})
    }


    private val launcher = registerImagePicker { imageList ->
        if (imageList.isNotEmpty()) {
            ImagePickerHelper.handleReceiveImage(
                SelectedPhotoActivity::class.java,
                imageList,
                this@HomeActivity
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

    override fun initData() {
        initAdapter()
    }

    private fun initAdapter() {
        binding.recyclerView.layoutManager = GridLayoutManager(this, 3)
        binding.recyclerView.adapter = recentProjectImageAdapter

        binding.featureRecyclerView.layoutManager = GridLayoutManager(this, 3)
        binding.featureRecyclerView.adapter = appFeatureAdapter
    }

    private fun openVideo(video: VideoModel) {
        //                    Intent intent = new Intent(MovieActivity.this, FinalVideoActivity.class);//FinalActivity
//                    intent.putExtra("VIDEO", Uri.fromFile(file));
//                    MovieActivity.this.startActivity(intent);
        openActivity(FinalVideoActivity::class.java, pushBundle(video))
    }


    private fun loadVideo() {
        if(VideoStoreManager.getListVideo() == null || VideoStoreManager.getListVideo().isEmpty()) {
            binding.llEmpty.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE
        }
        else{
            binding.llEmpty.visibility = View.GONE
            binding.recyclerView.visibility = View.VISIBLE
        }
        recentProjectImageAdapter.setData(VideoStoreManager.getListVideo().take(3))
    }

    override fun onResume() {
        super.onResume()
        AdsManager.loadInterstitialAdHome()
        loadVideo()
        binding.nativeHomeView.loadAd(FbRemoteConfig.remoteConfig.isNativeHome)
        binding.banner.loadAd(FbRemoteConfig.remoteConfig.isBannerHome)
    }


    override fun initListener() {
        binding.ivSetting.setOnClickListener {
            openActivity(SettingActivity::class.java)
        }

        binding.myProject.setOnClickListener {
            openActivity(MyProjectActivity::class.java)
        }

        binding.createNewProjectBanner.setOnClickListener {
            createNewProject()
        }

        binding.btnCreateProject.setOnClickListener {
            createNewProject()
        }
        RxBus.getDefault().subscribe(this, object : RxBus.Callback<EventBusData>() {
            override fun onEvent(event: EventBusData?) {
                event?.let {
                    if (event.key.equals("MY_PROJECT")) {
                        openActivity(MyProjectActivity::class.java)
                    } else if (event.key.equals("NEW_PROJECT")) {
                        createNewProject()
                    }
                    loadVideo()
                }
            }

        })
        PhotoDiscardDialog.getEvent().observe(this, Observer { isDiscard ->
            if(isDiscard){
                showRatingDialog()
                ratingDialogAppearingTime = 0
            }
        })
    }

    private fun gotoListPhoto() {
//        val intent = Intent(
//            this@HomeActivity, ListPhotoActivity::class.java
//        )

//        Matisse.from(this@HomeActivity).choose(MimeType.ofImage(), false).showSingleMediaType(true)
//            .theme(R.style.Matisse_Dracula).countable(true).maxSelectable(30).restrictOrientation(
//                ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
//            ).thumbnailScale(0.85f).imageEngine(GlideEngine()).showPreview(false)
//            .forResult(intent, 100)

        ImagePickerHelper.pick(
            this@HomeActivity,
            launcher
        )
    }

    private fun createNewProject() {
        Dexter.withContext(this).withPermissions(*permission)
            .withListener(object : MultiplePermissionsListener {
                override fun onPermissionsChecked(multiplePermissionsReport: MultiplePermissionsReport) {
                    if (multiplePermissionsReport.areAllPermissionsGranted()) {
                        PopupManage.getInstance().countInterHomeClick += 1
                        if (PopupManage.getInstance().checkShowHomeItemClick()) {
                            AdMobManage.getInstance().showAdsPopup(AdsManager.interstitialAdHome) {
                                gotoListPhoto()
                            }
                        } else {
                            gotoListPhoto()
                        }
                    }
                    if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied) {
                        SettingDialog.prewedding_showSettingDialog(this@HomeActivity)
                    }
                }

                override fun onPermissionRationaleShouldBeShown(
                    list: List<PermissionRequest>, permissionToken: PermissionToken
                ) {
                    permissionToken.continuePermissionRequest()
                }
            }).withErrorListener {
                Toast.makeText(
                    this@HomeActivity.applicationContext, "Error occurred! ", Toast.LENGTH_SHORT
                ).show()
            }.onSameThread().check()
    }

    override fun initView() {

    }

    @Deprecated("Deprecated in Java", ReplaceWith("finishAffinity()"))
    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        println("Home_Finish")
        finishAffinity()
    }

    fun getListAppFeature() : List<AppFeatureModel> {
        return listOf(
            AppFeatureModel(R.drawable.ic_filter,"Filter Video"),
            AppFeatureModel(R.drawable.ic_format,"Format Video"),
            AppFeatureModel(R.drawable.ic_mp3,"Video MP3"),
            AppFeatureModel(R.drawable.ic_audio,"Add Audio"),
            AppFeatureModel(R.drawable.ic_adjust,"Adjust Video"),
            AppFeatureModel(R.drawable.ic_duration,"Duration Video"),
        )
    }

    private fun showInAppReview(){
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

    private fun showRatingDialog() {
        android.os.Handler(Looper.getMainLooper()).postDelayed({
            val builder = AlertDialog.Builder(this)
            val dialogView = layoutInflater.inflate(R.layout.popup_rating_layout, null)
            builder.setView(dialogView)
            val ratingDialog = builder.create()
            ratingDialog.show()
            val listener = RatingDialogListener()
            listener.initData(ratingDialog)
            listener.getEvent().observe(this, Observer{ isFiveStar ->
                if(isFiveStar)
                    showInAppReview()
            })

            listener.getIsDismiss().observe(this, Observer{isDialogCancel ->
                if(isDialogCancel && ++ratingDialogAppearingTime < FbRemoteConfig.remoteConfig.ratingDialogAppearingTimes)
                    showRatingDialog()
            })
        }, 500)
    }

}