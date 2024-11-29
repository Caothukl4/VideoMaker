package com.slideshow.maker.features.project

import android.os.Build
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import com.slideshow.maker.Activitie.SelectedPhotoActivity
import com.slideshow.maker.ads.AdMobManage
import com.slideshow.maker.ads.AdsManager
import com.slideshow.maker.ads.popup.PopupManage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.dialog.SettingDialog
import com.slideshow.maker.ex.pushBundle
import com.slideshow.maker.features.home.adapter.RecentProjectAdapter
import com.slideshow.maker.features.setting.SettingActivity
import com.slideshow.maker.features.video.FinalVideoActivity
import com.slideshow.maker.helper.ImagePickerHelper
import com.slideshow.maker.imagepickerlib.ui.imagepicker.registerImagePicker
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.utils.EmptyUtils
import com.slideshow.maker.utils.RecyclerUtils
import com.karumi.dexter.Dexter
import com.karumi.dexter.MultiplePermissionsReport
import com.karumi.dexter.PermissionToken
import com.karumi.dexter.listener.PermissionRequest
import com.karumi.dexter.listener.multi.MultiplePermissionsListener
import com.triple.photo.video.maker.databinding.ActivityMyProjectBinding

class MyProjectActivity : BaseActivity<ActivityMyProjectBinding, MyProjectViewModel>() {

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
        "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"
    )
    private val recentProjectAdapter by lazy { RecentProjectAdapter() }

    override fun initData() {
        initAdapter()
    }

    private fun initAdapter() {

        RecyclerUtils.setLinearLayoutManager(this, binding.recyclerView, recentProjectAdapter)
        recentProjectAdapter.setOnClickItemRecyclerView { video, _->
            openVideo(video)
        }

        viewModel.getListMyProject {
            binding.llEmpty.visibility = if (EmptyUtils.isEmpty(it)) View.VISIBLE else View.GONE
            recentProjectAdapter.setList(it)
//            if (!FbRemoteConfig.remoteConfig.isBanner || EmptyUtils.isEmpty(it)) {
//                binding.itemAds.removeAllViews()
//            } else if (it.size >= 2) {
//                println("ADS_BANNER")
//                binding.banner.loadAd()
//            } else {
//                binding.itemAds.removeAllViews()
//            }

            if (recentProjectAdapter.itemCount >= 1) {
                binding.nativeHomeView.visibility = View.VISIBLE
                binding.nativeHomeView.loadAd(true)
            } else {
                binding.nativeHomeView.visibility = View.GONE
            }
        }

        binding.llEmpty.visibility =
            if (recentProjectAdapter.itemCount == 0) View.VISIBLE else View.GONE
    }

    override fun onResume() {
        super.onResume()
//        if (recentProjectAdapter.itemCount >= 2 && FbRemoteConfig.remoteConfig.isBanner) {
//            binding.banner.loadAd()
//        }
        if (recentProjectAdapter.itemCount >= 1) {
            binding.nativeHomeView.visibility = View.VISIBLE
            binding.nativeHomeView.loadAd(true)
        } else {
            binding.nativeHomeView.visibility = View.GONE
        }
    }

    private fun openVideo(video: VideoModel) {
        //                    Intent intent = new Intent(MovieActivity.this, FinalVideoActivity.class);//FinalActivity
//                    intent.putExtra("VIDEO", Uri.fromFile(file));
//                    MovieActivity.this.startActivity(intent);
        openActivity(FinalVideoActivity::class.java, pushBundle(video))
    }

    override fun initListener() {
        binding.ivSetting.setOnClickListener {
            openActivity(SettingActivity::class.java)
        }

        binding.createNewProject.setOnClickListener {
            createNewProject()
        }

        recentProjectAdapter.event.observe(this, Observer {isProjectListEmpty ->
            if(isProjectListEmpty)
                binding.llEmpty.visibility = View.VISIBLE
        })

        binding.backMyProjectBtn.setOnClickListener {
            finish()
        }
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
                    "Error occurred! ",
                    Toast.LENGTH_SHORT
                ).show()
            }.onSameThread().check()
    }

    private fun gotoListPhoto() {
//        val intent = Intent(
//            this@MyProjectActivity, ListPhotoActivity::class.java
//        )

//        Matisse.from(this@MyProjectActivity).choose(MimeType.ofImage(), false)
//            .showSingleMediaType(true).theme(R.style.Matisse_Dracula).countable(true)
//            .maxSelectable(30).restrictOrientation(
//                ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
//            ).thumbnailScale(0.85f).imageEngine(GlideEngine()).showPreview(false)
//            .forResult(intent, 100)
        ImagePickerHelper.pick(
            this@MyProjectActivity,
            launcher
        )
    }

    override fun initView() {

    }

}