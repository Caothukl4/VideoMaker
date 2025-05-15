package com.slideshow.maker.features.splash

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.facebook.appevents.AppEventsLogger
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.firebase.ktx.Firebase
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.google.firebase.remoteconfig.ktx.remoteConfig
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_BannerCallback
import com.library.ads.code.admanager.AdLoad_InterstitialCallback
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.AdLoad_RewardCallback
import com.library.ads.code.admanager.BannerAdManager
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData
import com.library.ads.code.admanager_v1_9.RewardNormalAdManager_preloadLiveData
import com.slideshow.maker.AudienceNetworkInitializeHelper
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.ads.AdMobManage
import com.slideshow.maker.ads.AdsConsentManager
import com.slideshow.maker.ads.AppOpenController
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.intro.AdsIntroUtils
import com.slideshow.maker.features.intro.IntroActivity
import com.slideshow.maker.features.language.LanguageActivity
import com.slideshow.maker.storage.data.StorageLocal
import com.slideshow.maker.utils.KeyUtils
import com.triple.photo.video.maker.BuildConfig
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivitySplashBinding


@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity<ActivitySplashBinding, NoneViewModel>() {
    private var isAlive = true
    private var adRequestTime: Long = 0
    private var currentScreen= "SplashScreen"
    private val remoteConfig = Firebase.remoteConfig
    override fun initData() {


        Handler(Looper.getMainLooper()).postDelayed({
            AdsConsentManager.getInstance()
                .init(this@SplashActivity, object : AdsConsentManager.OnReloadAds {
                    override fun reloadAds(canRequestAds: Boolean) {
                        initDataX()
                    }

                    override fun onDismiss() {
                        initDataX()
                    }
                })
        }, 500)

    }

    @SuppressLint("HardwareIds")
    fun getAndroidID(context: Context): String {
        return Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
    }


    override fun onStop() {
        super.onStop()
        VideoMakerApp.getRoasManager().sendSessionReport()
    }

    @SuppressLint("Range")
    fun initDataX() {
        KeyUtils.printHashKey(this)
        AdMobManage.getInstance().onDestroy()
        AudienceNetworkInitializeHelper.initialize(applicationContext, BuildConfig.DEBUG)
        val configSettings = FirebaseRemoteConfigSettings.Builder()
            .setMinimumFetchIntervalInSeconds(0) // Fetch mỗi lần mở app
            .build()
        remoteConfig.setConfigSettingsAsync(configSettings)
        remoteConfig.fetchAndActivate().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Log.d("RemoteIntro", "Success");
                AppConfig.countdownTime = remoteConfig.getLong("countdown_btn")

            } else {
                Log.d("RemoteIntro", "Fail1");

            }
        }.addOnFailureListener { exception ->
            Log.d("RemoteIntro", "Fail2");

        }
        FbRemoteConfig_v2.requestRemoteConfig {
            AppOpenController.getInstance().init(VideoMakerApp.getInstance())
            AppOpenController.getInstance().SetAdsListener { gotoMain() }
            AppOpenController.getInstance().fetchAdWithId(
                "ca-app-pub-9407055650066012/4412421719",
//                ca-app-pub-9407055650066012/4412421719
            )
            this@SplashActivity.runOnUiThread {
                AppOpenController.getInstance().init(VideoMakerApp.getInstance())
                if (find_remoteConfig_ad(AdConfig.SPLASHBANNER).isOn) {
                    var bannerids = getString(R.string.key_ads_banner_splash)
                    adRequestTime = SystemClock.elapsedRealtime();
                    BannerAdManager().loadBannerAds(this, this, binding.banner, bannerids,
                        object : AdLoad_BannerCallback {


                            override fun onAdFailedToLoad(
                                adId: String,
                                adError: LoadAdError,
                                logger: AdData.LogAdLoadFailure
                            ) {
                            }

                            override fun onAdLoaded(
                                adId: String,
                                responseInfo: ResponseInfo,
                                logger: AdData.LogAdLoaded
                            ) {

                            }

                            override fun onClick(
                                adUnitId: String,
                                ad: AdView,
                                logger: AdData.LogAdClick
                            ) {

                            }

                            override fun onImpression(
                                adUnitId: String,
                                ad: AdView,
                                logger: AdData.LogAdImpression,
                                logger2: AdData.LogBidderPerformance
                            ) {}

                            override fun onPaidEvent(
                                adValue: AdValue,
                                adUnitId: String,
                                ad: AdView,
                                logger: AdData.LogAdRevenue,
                                logger2: AdData.LogBiddingAuction
                            ) {

                            }

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
}

                        })
                }
                val isIntro: Boolean? =
                    StorageLocal.get(IntroActivity::class.java.simpleName, false)
                var nativeads = mutableListOf<String>()
//                var interAds = mutableListOf<String>()
//                var rewaAds = mutableListOf<String>()
//                var bannerAds = mutableListOf<String>()
                Log.d("isIntro", isIntro.toString())
                if (isIntro != true) {
                    if (find_remoteConfig_ad(AdConfig.NATIVELANGUAGE).isOn) {
                        nativeads.add(getString(R.string.key_ads_native_language))
                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVELANGUAGE_SELECT).isOn) {
                        nativeads.add(getString(R.string.key_ads_native_language_dup))
                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1).isOn) {
                        nativeads.add(getString(R.string.key_ads_native_onboard_1_1))
                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn) {
                        nativeads.add(getString(R.string.key_ads_native_onboard_2_1))
                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn) {
                        nativeads.add(getString(R.string.key_ads_native_onboard_3_1))
                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_4).isOn) {
                        nativeads.add(getString(R.string.key_ads_native_onboard_4_1))
                    }
                    if (find_remoteConfig_ad(AdConfig.FULL_SCREEN_ONBOARDING).isOn) {
                        AdsIntroUtils.instance.loadAll()
                    }
                }
                val introImageResIds = listOf(
                    R.drawable.cici,
                    R.drawable.onb2,
                    R.drawable.onb3,
                    R.drawable.onb4
                )
                for (resId in introImageResIds) {
                    Glide.with(this)
                        .load(resId)
                        .preload()
                }
                NativeAdManager_preloadLiveData.preloadAd(
                    this,
                    nativeads,
                    object : AdLoad_NativeCallback {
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

        }
    }

    override fun initListener() {

    }

    override fun initView() {
        try {
            val facebookLogger = AppEventsLogger.newLogger(this)
            val params = Bundle().apply {
                putString("SPLASH", "DONE")
            }
            facebookLogger.logEvent("SPLASH", params)
            Toast.makeText(this, getString(R.string.show_inter_ad), Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(this, getString(R.string.show_inter_ad_error), Toast.LENGTH_SHORT).show()
            Log.e("InitView", "Error logging Facebook event", e) // Ghi log lỗi
        }
    }

    private fun gotoMain() {
        AppOpenController.getInstance().DeleteAdsListener()
        val isIntro: Boolean? = StorageLocal.get(IntroActivity::class.java.simpleName, false)
        val isIntrNew: Boolean? = StorageLocal.get("Key", false)
        //isIntro == true&&isIntrNew==true
        if (isIntro == true) {
            openActivity(
                HomeActivityV2::class.java, true
            )
        } else {
            openActivity(LanguageActivity::class.java, true)
        }
    }

    override fun onResume() {
        super.onResume()
        isAlive = true


    }

    override fun onPause() {
        super.onPause()
        isAlive = false
        VideoMakerApp.getRoasManager().sendSessionReport();
    }

    override fun onDestroy() {
        super.onDestroy()
        AppOpenController.getInstance().DeleteAdsListener()
    }

    object AppConfig {
        var countdownTime: Long = 0L
    }
}