package com.slideshow.maker.features.setting

import android.content.Intent
import android.net.ConnectivityManager
import android.net.Uri
import android.os.Bundle
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.nativead.NativeAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_BannerCallback
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.language.LanguageActivity
import com.slideshow.maker.remotev2.Config_ad
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivitySettingBinding

class SettingActivity : BaseActivity<ActivitySettingBinding, NoneViewModel>() {

    private fun isNetworkAvailable(): Boolean {
        val connectivityManager = getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
        val activeNetwork = connectivityManager.activeNetworkInfo
        return activeNetwork?.isConnected == true
    }


    override fun initView() {
    }


        override fun onResume() {
        super.onResume()
    }


    override fun onDestroy() {
        super.onDestroy()

    }

    override fun initData() {
        NativeAdManager_preloadLiveData.loadAdNative(
            this,
            binding.viewPagerAds,
            NativeAdManager.NativeAdType.NORMAL,
            Config_ad.nativeAdPropertiesDefault,
            getString(R.string.permission_native), object : AdLoad_NativeCallback {
                override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                }

                override fun onAdFailedToLoad(
                    adId: String,
                    adError: LoadAdError,
                    logAdLoadFailure: AdData.LogAdLoadFailure
                ) {

                }

                override fun onAdImpression(
                    adId: String,
                    logImpression: AdData.LogAdImpression
                ) {
                }

                override fun onAdLoaded(
                    adId: String,
                    responseInfo: ResponseInfo,
                    logSuccess: AdData.LogAdLoaded
                ) {

                }

                override fun onPaidEvent(
                    adValue: AdValue,
                    adUnitId: String,
                    ad: NativeAd,
                    logPaid: AdData.LogAdRevenue,
                    logBiddingAuction: AdData.LogBiddingAuction
                ) {

                }

                override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {
                }
            }
        )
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
