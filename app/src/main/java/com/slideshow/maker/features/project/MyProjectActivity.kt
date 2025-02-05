package com.slideshow.maker.features.project

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.widget.AppCompatImageView
import androidx.lifecycle.Observer
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.nativead.NativeAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.findKeyConfig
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
import com.slideshow.maker.ads.AdsManager.interstitialAdSelectPhoto
import com.slideshow.maker.ads.popup.PopupManage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.dialog.SettingDialog
import com.slideshow.maker.ex.pushBundle
import com.slideshow.maker.features.home.HomeActivity
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.home.adapter.RecentProjectAdapter
import com.slideshow.maker.features.video.FinalVideoActivity
import com.slideshow.maker.helper.ImagePickerHelper
import com.slideshow.maker.imagepickerlib.listener.OnDeleteMode
import com.slideshow.maker.imagepickerlib.ui.imagepicker.registerImagePicker
import com.slideshow.maker.model.VideoModel
import com.slideshow.maker.remotev2.Config_ad
import com.slideshow.maker.storage.data.StorageLocal
import com.slideshow.maker.utils.EmptyUtils
import com.slideshow.maker.utils.RecyclerUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivityMyProjectBinding

class MyProjectActivity : BaseActivity<ActivityMyProjectBinding, MyProjectViewModel>() {

    private lateinit var adapter: RecentProjectAdapter
    private var isDeleteMode = false
    private var listener: OnDeleteMode? = null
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

    private lateinit var ln: LinearLayout
    private lateinit var appC: AppCompatImageView
    private fun changeColor(){
        ln = findViewById(R.id.deleteOption)
        ln.setOnClickListener {
            Toast.makeText(applicationContext,"click",Toast.LENGTH_SHORT).show()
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

    }

    private fun initAdapter() {
        // Cài đặt RecyclerView với adapter
        RecyclerUtils.setLinearLayoutManager(this, binding.recyclerView, recentProjectAdapter)

        // Xử lý click item
        //recentProjectAdapter.setOnClickItemRecyclerView { video, _ -> openVideo(video) }

        // Lấy danh sách dự án từ ViewModel
        viewModel.getListMyProject { projectList ->
            binding.llEmpty.visibility = if (EmptyUtils.isEmpty(projectList)) View.VISIBLE else View.GONE
            recentProjectAdapter.setList(projectList) // Cập nhật danh sách vào adapter

            // Quản lý hiển thị quảng cáo
           // if (recentProjectAdapter.itemCount >= 1) {
//                binding.nativeHomeView.visibility = View.VISIBLE
//            binding.nativeHomeView.setConfig_ad(FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.STUIO_NATIVE))
//                binding.nativeHomeView.loadAds()
          //  } else {
             //   binding.nativeHomeView.visibility = View.GONE
           // }
        }
        binding.llEmpty.visibility = if (recentProjectAdapter.itemCount == 0) View.VISIBLE else View.GONE
        listener = recentProjectAdapter
    }

    override fun onResume() {
        super.onResume()
        //if (recentProjectAdapter.itemCount >= 1) {
        if(FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.STUIO_NATIVE).isOn){
            val adconfig: Config_ad =
                FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.STUIO_NATIVE)

            val nativeAdProperties =
                NativeAdManager.NativeAdProperties(
                    adconfig.ctaColor,
                    adconfig.backGroundColor,
                    adconfig.textContentColor,
                    adconfig.textCTAColor
                )

            val adUnitIdsNative: MutableList<String> = ArrayList()
            if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.STUIO_NATIVE).isOn) {
                if (findKeyConfig(getString(R.string.studio_native))) {
                    adUnitIdsNative.add(getString(R.string.studio_native))
                }


                loadAdNative(
                    this,
                    findViewById(R.id.nativeHomeView),
                    adconfig.layoutTemplate,
                    nativeAdProperties,
                    adUnitIdsNative, object : AdLoad_NativeCallback {
                        override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                        }

                        override fun onAdLoaded() {
                        }

                        override fun onPaidEvent(adValue: AdValue, s: String, nativeAd: NativeAd) {
                        }
                    }
                )
            }

        }else{
binding.nativeHomeView.visibility  = View.GONE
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
            //recentProjectAdapter.toggleDeleteMode() // Chuyển đổi chế độ xóa

            // Thay đổi hình ảnh thùng rác khi nhấn
            if (binding.iconTrash.drawable.constantState == getDrawable(R.drawable.deletestudio)?.constantState) {
                binding.iconTrash.setImageResource(R.drawable.deletestudio2) // Đổi sang hình ảnh mới
            } else {
                binding.iconTrash.setImageResource(R.drawable.deletestudio) // Quay lại hình ảnh thùng rác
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
            val locate = StorageLocal.get<String>("countryLocate")
            if (FbRemoteConfig_v2.IsV1ListCountry.contains(locate.lowercase())) {
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish() // Đóng activity
            }else{
                val intent = Intent(this, HomeActivityV2::class.java)
                startActivity(intent)
                finish() // Đóng activity
            }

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