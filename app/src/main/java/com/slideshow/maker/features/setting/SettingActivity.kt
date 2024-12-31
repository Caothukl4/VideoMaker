package com.slideshow.maker.features.setting

import android.content.Intent
import android.net.ConnectivityManager
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.slideshow.maker.ads.AdsAppListener
import com.slideshow.maker.ads.natip.NativeSmallViewLight
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.features.home.HomeActivity
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.language.LanguageActivity
import com.slideshow.maker.remote.FbRemoteConfig
import com.slideshow.maker.storage.data.StorageLocal
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivitySettingBinding

class SettingActivity : BaseActivity<ActivitySettingBinding, NoneViewModel>() {
    private var nativeSmallViewLight: NativeSmallViewLight? = null

    private fun isNetworkAvailable(): Boolean {
        val connectivityManager = getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
        val activeNetwork = connectivityManager.activeNetworkInfo
        return activeNetwork?.isConnected == true
    }


    override fun initView() {
        // Khởi tạo quảng cáo
        nativeSmallViewLight = NativeSmallViewLight(
            this,
            R.layout.layout_native_preview_light,
            R.layout.layout_native_meta_1
        )
    }


//    override fun onResume() {
//        super.onResume()
//        binding.nativeHomeView2.visibility = View.VISIBLE
//        binding.nativeHomeView2.loadAd()

   // }


        override fun onResume() {
        super.onResume()
//        // Tải quảng cáo
//        if (nativeSmallViewLight != null) {
//            binding.bannerAds.removeAllViews()
//            binding.bannerAds.addView(nativeSmallViewLight)
//            nativeSmallViewLight!!.keyAds = getString(R.string.key_ads_native_setting)
//            nativeSmallViewLight!!.setAdListener(object : AdsAppListener {
//                override fun onLoaded(isLoaded: Boolean) {
//                    if (isLoaded) {
//                        binding.itemLoading.mainAds.visibility = View.GONE
//                    } else {
//                        Log.e("Ads", "Quảng cáo không tải thành công")
//                    }
//                }
//
//
//                override fun onClick() {}
//            })
//            binding.itemLoading.mainAds.visibility = View.VISIBLE
//            Log.d("Ads", "Bắt đầu tải quảng cáo")
//            nativeSmallViewLight?.loadAds()
//        }
    }


    override fun onDestroy() {
        super.onDestroy()
        // Dọn dẹp quảng cáo
        //binding.nativeHomeView2.removeAllViews()

    }

    override fun initData() {
        // Phương thức khởi tạo dữ liệu
    }

    override fun initListener() {
        binding.itemLanguage.setOnClickListener {
            val bundle = Bundle()
            bundle.putBoolean(SettingActivity::class.java.name, true)
            openActivity(LanguageActivity::class.java, bundle)
        }
        binding.itemaboutus.setOnClickListener{
            openUrl("https://www.ichime.dev/en")
        }

        binding.itemPrivacyPolicy.setOnClickListener {
            openUrl("https://sites.google.com/ichime.dev/photovideomaker-privacypolicy/home")
        }
//
//        binding.itemContactUs.setOnClickListener {
//            openUrl("https://sites.google.com/ichime.dev/photovideomaker-privacypolicy/home")
//        }

        binding.back.setOnClickListener {

            val locate = StorageLocal.get<String>("countryLocate")
            if (FbRemoteConfig_v2.IsV1ListCountry.contains(locate.lowercase())) {
                openActivity(
                    HomeActivity::class.java, true
                )
            }else{
                openActivity(
                    HomeActivityV2::class.java, true
                )
            }


//            val intent = Intent(this,HomeActivity::class.java);
//            startActivity(intent)
//            finish()
        }
    }

    private fun openUrl(url: String) {
        val uri = Uri.parse(url)
        val intent = Intent(Intent.ACTION_VIEW, uri)
        startActivity(intent)
    }
}
