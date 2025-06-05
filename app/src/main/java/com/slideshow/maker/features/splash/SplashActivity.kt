package com.slideshow.maker.features.splash

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.os.SystemClock
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import com.bumptech.glide.Glide
import com.facebook.appevents.AppEventsLogger
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.appopen.AppOpenAd
import com.google.firebase.ktx.Firebase
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.google.firebase.remoteconfig.ktx.remoteConfig
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_AppOpenCallback
import com.library.ads.code.admanager.AdLoad_BannerCallback
import com.library.ads.code.admanager.BannerAdManager
import com.library.ads.code.admanager.OpenAdManager
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData.preloadBanner
import com.slideshow.maker.AudienceNetworkInitializeHelper
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.ads.AdMobManage
import com.slideshow.maker.ads.AdsConsentManager
import com.slideshow.maker.ads.AppOpenController
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.callback.RemoteConfigListener
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.intro.IntroActivity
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
    private var adRequestTime: Long = 0
    private lateinit var openAdManager: OpenAdManager
    override fun initData() {
        AdsConsentManager.getInstance()
            .init(this@SplashActivity, object : AdsConsentManager.OnReloadAds {
                override fun reloadAds(canRequestAds: Boolean) {
                    initDataX()
                }

                override fun onDismiss() {
                }
            })

    }


    override fun onStop() {
        super.onStop()
        VideoMakerApp.getRoasManager().sendSessionReport()
    }


    @SuppressLint("Range")
    fun initDataX() {
        val isIntro: Boolean? = StorageLocal.get(IntroActivity::class.java.simpleName, false)
        KeyUtils.printHashKey(this)
        AdMobManage.getInstance().onDestroy()
        AudienceNetworkInitializeHelper.initialize(applicationContext, BuildConfig.DEBUG)

        if(!NetworkUtils.isNetworkAvailable(this)){
            gotoMain()
        }else if(isIntro!=true){
            FbRemoteConfig_v2.requestRemoteConfig {}
            var bannerids = getString(R.string.key_ads_banner_splash)
            BannerAdManager().loadBannerAds(this, this, binding.banner, bannerids,
                object : AdLoad_BannerCallback {
                    override fun onAdFailedToLoad(
                        adId: String,
                        adError: LoadAdError,
                        logger: AdData.LogAdLoadFailure
                    ) {
                        showOpenAds()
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
                        showOpenAds()
                    }

                    override fun onRequest(
                        adUnitId: String,
                        logger: AdData.LogAdRequested
                    ) {}


                })

            val nativeAds = mutableListOf<String>()
                    nativeAds.add(getString(R.string.key_ads_banner_language))
                    nativeAds.add(getString(R.string.key_ads_banner_language_dup))
                    nativeAds.add(getString(R.string.key_ads_home_banner))
                    nativeAds.add(getString(R.string.AM_setting_banner))
            loadIntroImagesAndPreloadBanner(nativeAds);
        }else{
            FbRemoteConfig_v2.requestRemoteConfig {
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
                                    showOpenAds()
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
                                    showOpenAds()
                                }

                                override fun onRequest(
                                    adUnitId: String,
                                    logger: AdData.LogAdRequested
                                ) {}

                            })
                    }
                    val isIntro: Boolean? =
                        StorageLocal.get(IntroActivity::class.java.simpleName, false)
                    var nativeads = mutableListOf<String>()
                    if (isIntro != true) {
                        if (find_remoteConfig_ad(AdConfig.NATIVELANGUAGE).isOn) {
                            nativeads.add(getString(R.string.key_ads_banner_language))
                        }
                        if (find_remoteConfig_ad(AdConfig.NATIVELANGUAGE_SELECT).isOn) {
                            nativeads.add(getString(R.string.key_ads_banner_language_dup))
                        }
                        if (find_remoteConfig_ad(AdConfig.HOME_BANNER).isOn) {
                            nativeads.add(getString(R.string.key_ads_home_banner))
                        }
                        if (find_remoteConfig_ad(AdConfig.SETTING_BANNER).isOn) {
                            nativeads.add(getString(R.string.AM_setting_banner))
                        }
                    }else{
                        if (find_remoteConfig_ad(AdConfig.HOME_BANNER).isOn) {
                            nativeads.add(getString(R.string.key_ads_home_banner))
                        }
                    }
                    loadIntroImagesAndPreloadBanner(nativeads);

            }
        }
    }
    private fun loadIntroImagesAndPreloadBanner(nativeads: List<String>) {
            BannerAdManager_preloadLiveData.preloadBanner(
                this,
                AdSize.MEDIUM_RECTANGLE,
                nativeads
            )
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
        } catch (e: Exception) {
            Toast.makeText(this, getString(R.string.show_inter_ad_error), Toast.LENGTH_SHORT).show()
        }
    }

    private fun gotoMain() {
        val isIntro: Boolean? = StorageLocal.get(IntroActivity::class.java.simpleName, false)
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

    fun showOpenAds(){
        val adUnitIds = listOf("ca-app-pub-9407055650066012/4412421719")
        val callback = object : AdLoad_AppOpenCallback {
            override fun onAdFailedToLoad(adError: LoadAdError) {
                gotoMain()
            }
            override fun onAdLoaded() {
                openAdManager.showAdIfAvailable {
                    gotoMain()
                }
            }
            override fun onPaidEvent(adValue: AdValue, adUnitId: String, ad: AppOpenAd) {
            }
        }

        openAdManager = OpenAdManager(this, adUnitIds, callback)
        openAdManager.loadAd {
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        AppOpenController.getInstance().DeleteAdsListener()
    }

    object AppConfig {
        var countdownTime: Long = 0L
    }
}
