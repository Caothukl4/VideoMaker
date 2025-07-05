package com.slideshow.maker.features.splash

import android.annotation.SuppressLint
import android.os.Bundle
import android.os.SystemClock
import android.util.Log
import android.widget.Toast
import com.facebook.appevents.AppEventsLogger
import com.google.android.gms.ads.*
import com.google.android.gms.ads.appopen.AppOpenAd
import com.google.firebase.ktx.Firebase
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.google.firebase.remoteconfig.ktx.remoteConfig
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.library.ads.code.admanager.*
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData
import com.slideshow.maker.AudienceNetworkInitializeHelper
import com.slideshow.maker.ads.AdMobManage
import com.slideshow.maker.ads.AdsConsentManager
import com.slideshow.maker.ads.AppOpenController
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.intro.OnboardingActivity
import com.slideshow.maker.features.language.LanguageActivity
import com.slideshow.maker.storage.data.StorageLocal
import com.slideshow.maker.utils.KeyUtils
import com.slideshow.maker.utils.NetworkUtils
import com.triple.photo.video.maker.BuildConfig
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivitySplashBinding

@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity<ActivitySplashBinding, NoneViewModel>() {
    private var isAlive = true
    private lateinit var openAdManager: OpenAdManager
    private val remoteConfig = Firebase.remoteConfig

    override fun initData() {
            AdsConsentManager.getInstance()
                .init(this@SplashActivity, object : AdsConsentManager.OnReloadAds {
                    override fun reloadAds(canRequestAds: Boolean) {
                        initDataX()
                    }

                    override fun onDismiss() {
                        initDataX()
                    }
                })
    }


    fun initDataX() {
        KeyUtils.printHashKey(this)
        AdMobManage.getInstance().onDestroy()
        fetchRemoteConfig()

        if (!NetworkUtils.isNetworkAvailable(this)) {
            gotoMain()
            return
        }

        val isIntro = StorageLocal.get(OnboardingActivity::class.java.simpleName, false)
        if (isIntro != true) {
            loadBannerSplash {
                showOpenAds()
            }
            preloadIntroNative(getIntroKeys())
        } else {
            FbRemoteConfig_v2.requestRemoteConfig {
                if (find_remoteConfig_ad(AdConfig.SPLASHBANNER).isOn) {
                    loadBannerSplash {
                        showOpenAds()
                    }
                }
                val nativeAds = if (find_remoteConfig_ad(AdConfig.HOME_BANNER).isOn)
                    listOf(getString(R.string.key_ads_home_banner))
                else emptyList()

                preloadBanners(nativeAds)
            }
        }
    }

    private fun fetchRemoteConfig() {
        val configSettings = FirebaseRemoteConfigSettings.Builder()
            .setMinimumFetchIntervalInSeconds(0).build()
        remoteConfig.setConfigSettingsAsync(configSettings)
        remoteConfig.fetchAndActivate().addOnCompleteListener {
            if (it.isSuccessful)
                AppConfig.countdownTime = remoteConfig.getLong("countdown_btn")
            Log.d("RemoteIntro", "Success")
        }.addOnFailureListener {
            Log.d("RemoteIntro", "Fail")
        }
    }

    private fun loadBannerSplash(onPaidEvent: () -> Unit) {
        val bannerId = getString(R.string.key_ads_banner_splash)
        BannerAdManager().loadBannerAds(this, this, binding.banner, bannerId, object : AdLoad_BannerCallback {
            override fun onAdFailedToLoad(adId: String, adError: LoadAdError, logger: AdData.LogAdLoadFailure) {
                onPaidEvent()
            }

            override fun onAdLoaded(adId: String, responseInfo: ResponseInfo, logger: AdData.LogAdLoaded) {}
            override fun onClick(adUnitId: String, ad: AdView, logger: AdData.LogAdClick) {}
            override fun onImpression(adUnitId: String, ad: AdView, logger: AdData.LogAdImpression, logger2: AdData.LogBidderPerformance) {}
            override fun onPaidEvent(adValue: AdValue, adUnitId: String, ad: AdView, logger: AdData.LogAdRevenue, logger2: AdData.LogBiddingAuction) {
                onPaidEvent()
            }

            override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {}
        })
    }

    private fun preloadIntroNative(nativeAds: List<String>) {
//        BannerAdManager_preloadLiveData.preloadBanner(this, AdSize.MEDIUM_RECTANGLE, nativeAds)
        NativeAdManager_preloadLiveData.preloadAd(this, nativeAds)
    }

    private fun preloadBanners(nativeAds: List<String>) {
        BannerAdManager_preloadLiveData.preloadBanner(this, AdSize.MEDIUM_RECTANGLE, nativeAds)
    }


    private fun getIntroKeys() = listOf(
//        getString(R.string.key_ads_banner_language),
//        getString(R.string.key_ads_banner_language_dup),
//        getString(R.string.key_ads_banner_onboard_1),
//        getString(R.string.key_ads_banner_onboard_2),
//        getString(R.string.key_ads_banner_onboard_3),
//        getString(R.string.key_ads_banner_onboard_4),
        getString(R.string.key_ads_native_language_high),
        getString(R.string.key_ads_native_language_dup_high),
        getString(R.string.key_ads_native_onboard_1_high),
        getString(R.string.key_ads_native_onboard_2_high),
        getString(R.string.key_ads_native_onboard_3_high),
        getString(R.string.key_ads_native_onboard_4_high),
        getString(R.string.key_ads_native_language),
        getString(R.string.key_ads_native_language_dup),
        getString(R.string.key_ads_native_onboard_1_1),
        getString(R.string.key_ads_native_onboard_2_1),
        getString(R.string.key_ads_native_onboard_3_1),
        getString(R.string.key_ads_native_onboard_4_1),
    )

    override fun initView() {
        try {
            AppEventsLogger.newLogger(this).logEvent("SPLASH", Bundle().apply {
                putString("SPLASH", "DONE")
            })
        } catch (e: Exception) {
            Toast.makeText(this, getString(R.string.show_inter_ad_error), Toast.LENGTH_SHORT).show()
        }
    }

    private fun gotoMain() {
        val isIntro = StorageLocal.get(OnboardingActivity::class.java.simpleName, false)
        openActivity(
            if (isIntro == true) HomeActivityV2::class.java else LanguageActivity::class.java,
            true
        )
    }

    fun showOpenAds() {
        val adUnitIds = listOf("ca-app-pub-9407055650066012/4412421719")
        val callback = object : AdLoad_AppOpenCallback {
            override fun onAdFailedToLoad(adError: LoadAdError) = gotoMain()
            override fun onAdLoaded() = openAdManager.showAdIfAvailable { gotoMain() }
            override fun onPaidEvent(adValue: AdValue, adUnitId: String, ad: AppOpenAd) {}
        }
        openAdManager = OpenAdManager(this, adUnitIds, callback)
        openAdManager.loadAndShowAds{gotoMain()}
    }

    override fun onResume() {
        super.onResume()
        isAlive = true
    }

    override fun onPause() {
        super.onPause()
        isAlive = false
    }

    override fun onDestroy() {
        super.onDestroy()
        AppOpenController.getInstance().DeleteAdsListener()
    }



    override fun initListener() {}

    object AppConfig {
        var countdownTime: Long = 0L
    }
}
