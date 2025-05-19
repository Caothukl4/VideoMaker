package com.slideshow.maker.features.setting

import android.content.Intent
import android.net.ConnectivityManager
import android.net.Uri
import android.os.Bundle
import com.google.android.gms.ads.AdSize
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.library.ads.code.admanager.AdLoad_BannerCallback
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.language.LanguageActivity
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivitySettingBinding

class SettingActivity : BaseActivity<ActivitySettingBinding, NoneViewModel>() {

    private fun isNetworkAvailable(): Boolean {
        val connectivityManager = getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
        val activeNetwork = connectivityManager.activeNetworkInfo
        return activeNetwork?.isConnected == true
    }


    override fun initView() {
        var nativeads = mutableListOf<String>()
        nativeads.add(getString(R.string.AM_setting_banner))
        if (find_remoteConfig_ad(AdConfig.SETTING_BANNER).isOn) {
            BannerAdManager_preloadLiveData.preloadBanner(this, AdSize.MEDIUM_RECTANGLE,nativeads)

        }
        if (find_remoteConfig_ad(AdConfig.SETTING_BANNER).isOn) {
            BannerAdManager_preloadLiveData.showPreload(
                this,
                getString(R.string.AM_setting_banner),
                AdSize.MEDIUM_RECTANGLE,
                binding.viewPagerAds,false
            )
        }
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
            onBackPressed()
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
        startActivity(Intent(this, HomeActivityV2::class.java))
    }
    private fun openUrl(url: String) {
        var webpage = Uri.parse(url)

        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            webpage = Uri.parse("http://$url")
        }

        val intent = Intent(Intent.ACTION_VIEW, webpage)
        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
        }
    }
    private fun openUrl2(url: String) {

        val uri = Uri.parse(url)
        val intent = Intent(Intent.ACTION_VIEW, uri)
        startActivity(intent)
    }
}
