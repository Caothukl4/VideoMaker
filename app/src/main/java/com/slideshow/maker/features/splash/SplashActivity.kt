package com.slideshow.maker.features.splash

//import com.inmobi.sdk.InMobiSdk
//import com.inmobi.sdk.SdkInitializationListener
//import com.vungle.ads.InitializationListener
//import com.vungle.ads.VungleAds
//import com.vungle.ads.VungleError

import android.annotation.SuppressLint
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import com.facebook.appevents.AppEventsLogger
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.ump.ConsentInformation
import com.google.android.ump.UserMessagingPlatform
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.findKeyConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.inmobi.sdk.InMobiSdk
import com.inmobi.sdk.SdkInitializationListener
import com.library.ads.code.admanager.AdLoad_BannerCallback
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.BannerAdManager
import com.library.ads.code.admanager.NativeAdManager
import com.slideshow.maker.AudienceNetworkInitializeHelper
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.ads.AdMobManage
import com.slideshow.maker.ads.AdsConsentManager
import com.slideshow.maker.ads.AppOpenController

import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.features.home.HomeActivity
import com.slideshow.maker.features.home.HomeActivityV2
import com.slideshow.maker.features.intro.AdsIntroUtils
import com.slideshow.maker.features.intro.IntroActivity
import com.slideshow.maker.features.language.LanguageActivity
import com.slideshow.maker.storage.data.StorageLocal
import com.slideshow.maker.utils.KeyUtils
import com.triple.photo.video.maker.BuildConfig
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivitySplashBinding
import io.reactivex.rxjava3.disposables.Disposable
import org.json.JSONException
import org.json.JSONObject
import java.util.Objects


@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity<ActivitySplashBinding, NoneViewModel>() {
    private var isAlive = true
    private var disposable: Disposable? = null
    private var countTimeSplash = 0

    private var loadAdsInterHighFail = false
    private var loadAdsInterFail = false

    companion object {
        private const val MAX_TIME_SPLASH = 30L
        private const val MIN_TIME_SPLASH = 10L
    }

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


    @SuppressLint("Range")
    fun initDataX() {
        KeyUtils.printHashKey(this)
        AdMobManage.getInstance().onDestroy()
        AudienceNetworkInitializeHelper.initialize(applicationContext, BuildConfig.DEBUG)

        FbRemoteConfig_v2.requestRemoteConfig {
            AppOpenController.getInstance().init(VideoMakerApp.getInstance())
            AppOpenController.getInstance().SetAdsListener { gotoMain()}
            AppOpenController.getInstance().fetchAdWithId(
                "ca-app-pub-9407055650066012/9234007168",
                "ca-app-pub-9407055650066012/6824402025",
                "ca-app-pub-9407055650066012/8217374747"
            )
            this@SplashActivity.runOnUiThread {
//                Appodeal.initialize(this, getString(R.string.appodeal_id), Appodeal.INTERSTITIAL or Appodeal.REWARDED_VIDEO or Appodeal.NATIVE  or Appodeal.MREC
//                ) {
//                    // Appodeal initialization finished
//                }
                AppOpenController.getInstance().init(VideoMakerApp.getInstance())

                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.SPLASHBANNER).isOn) {
                    var bannerids = getString(R.string.key_ads_banner_splash_3)
                    if(FbRemoteConfig_v2.findKeyConfig(getString(R.string.key_ads_banner_splash_2))){
                        bannerids = getString(R.string.key_ads_banner_splash_2)
                    }
                    if(FbRemoteConfig_v2.findKeyConfig(getString(R.string.key_ads_banner_splash))){
                        bannerids = getString(R.string.key_ads_banner_splash)
                    }
                    BannerAdManager().loadBannerAds(this,this,binding.banner,bannerids,
                        object : AdLoad_BannerCallback {
                            override fun onAdFailedToLoad(adError: LoadAdError) {
                            }

                            override fun onAdLoaded() {
                            }

                            override fun onPaidEvent(
                                adValue: AdValue,
                                adUnitId: String,
                                ad: AdView
                            ) {
                            }

                        })
//                    if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.OPEN_APP1).isOn) {
//                        PopupSplashManage.getInstance().loadPopupAds(
//                            getString(R.string.splash_app_open_1)
//                        ) { isAds ->
//                            if (!isAds) {
//                                loadAdsInterFail = true
//                            }
//                        }
//                    }
//                    if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.OPEN_APP2).isOn) {
//                        PopupSplashManage.getInstance().loadPopupAds(
//                            getString(R.string.splash_app_open_2)
//                        ) { isAds ->
//                            if (!isAds) {
//                                loadAdsInterFail = true
//                            }
//                        }
//                    }
//                    if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.OPEN_APP3).isOn) {
//                        PopupSplashManage.getInstance().loadPopupAds(
//                            getString(R.string.splash_app_open_3)
//                        ) { isAds ->
//                            if (!isAds) {
//                                loadAdsInterFail = true
//                            }
//                        }
//                    }
                }

                val isIntro: Boolean? =
                    StorageLocal.get(IntroActivity::class.java.simpleName, false)
                var nativeads = mutableListOf<String>()
                if (isIntro != true) {

                    if (find_remoteConfig_ad(AdConfig.NATIVELANGUAGE).isOn) {
                        if(findKeyConfig(getString(R.string.key_ads_native_language))){
                            nativeads.add(getString(R.string.key_ads_native_language))
                        }
                        if(findKeyConfig(getString(R.string.key_ads_native_language2))){
                            nativeads.add(getString(R.string.key_ads_native_language2))
                        }
                        if (findKeyConfig(getString(R.string.key_ads_native_language3))) {
                            nativeads.add(getString(R.string.key_ads_native_language3))
                        }

                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVELANGUAGE_SELECT).isOn) {

                        if(findKeyConfig(getString(R.string.key_ads_native_language_dup))){
                            nativeads.add(getString(R.string.key_ads_native_language_dup))
                        }
                        if(findKeyConfig(getString(R.string.key_ads_native_language_dup2))){
                            nativeads.add(getString(R.string.key_ads_native_language_dup2))
                        }
                        if (findKeyConfig(getString(R.string.key_ads_native_language_dup3))) {
                            nativeads.add(getString(R.string.key_ads_native_language_dup3))
                        }


                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1).isOn) {


                        if(findKeyConfig(getString(R.string.key_ads_native_onboard_1_1))){
                            nativeads.add(getString(R.string.key_ads_native_onboard_1_1))
                        }
                        if(findKeyConfig(getString(R.string.key_ads_native_onboard_1_2))){
                            nativeads.add(getString(R.string.key_ads_native_onboard_1_2))
                        }
                        if (findKeyConfig(getString(R.string.key_ads_native_onboard_1_3))) {
                            nativeads.add(getString(R.string.key_ads_native_onboard_1_3))
                        }

                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn) {


                        if(findKeyConfig(getString(R.string.key_ads_native_onboard_2_1))){
                            nativeads.add(getString(R.string.key_ads_native_onboard_2_1))
                        }
                        if(findKeyConfig(getString(R.string.key_ads_native_onboard_2_2))){
                            nativeads.add(getString(R.string.key_ads_native_onboard_2_2))
                        }
                        if (findKeyConfig(getString(R.string.key_ads_native_onboard_2_3))) {
                            nativeads.add(getString(R.string.key_ads_native_onboard_2_3))
                        }

                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn) {


                        if(findKeyConfig(getString(R.string.key_ads_native_onboard_3_1))){
                            nativeads.add(getString(R.string.key_ads_native_onboard_3_1))
                        }
                        if(findKeyConfig(getString(R.string.key_ads_native_onboard_3_2))){
                            nativeads.add(getString(R.string.key_ads_native_onboard_3_2))
                        }
                        if (findKeyConfig(getString(R.string.key_ads_native_onboard_3_3))) {
                            nativeads.add(getString(R.string.key_ads_native_onboard_3_3))
                        }

                    }
                    if (find_remoteConfig_ad(AdConfig.FULL_SCREEN_ONBOARDING).isOn) {
                        AdsIntroUtils.instance.loadAll()
                    }


                }
                if (find_remoteConfig_ad(AdConfig.HOME_NATIVE).isOn) {

                    if(findKeyConfig(getString(R.string.AM_home_native_1))){
                        nativeads.add(getString(R.string.AM_home_native_1))
                    }
                    if(findKeyConfig(getString(R.string.AM_home_native_2))){
                        nativeads.add(getString(R.string.AM_home_native_2))
                    }
                    if (findKeyConfig(getString(R.string.AM_home_native_3))) {
                        nativeads.add(getString(R.string.AM_home_native_3))
                    }

                }
                NativeAdManager.preloadAd(this, nativeads, object : AdLoad_NativeCallback {
                    override fun onAdFailedToLoad(adError: LoadAdError) {
                    }

                    override fun onAdLoaded() {
                    }

                    override fun onPaidEvent(adValue: AdValue, adUnitId: String, ad: NativeAd) {

                    }


                })
//                println("XXXXXXX_interstitialAdHigh" + FbRemoteConfig.remoteConfig.isInterSplashHigh)
//                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.INTER_SPLASH_SCREAN_HIGH).isOn) {
//                    PopupSplashManage.getInstance().loadPopupAdsHigh(
//                        getString(R.string.key_ads_inter_splash_high)
//                    ) { isAds ->
//                        if (!isAds) {
//                            loadAdsInterHighFail = true
//                        } else {
//                            println("PopupSplashManage" + PopupSplashManage.getInstance().interstitialAdHigh)
//                            gotoShowWithAds(PopupSplashManage.getInstance().interstitialAdHigh)
//                        }
//                    }
//                }
//
//                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.INTER_SPLASH_SCREAN).isOn) {
//                    PopupSplashManage.getInstance().loadPopupAds(
//                        getString(R.string.key_ads_inter_splash)
//                    ) { isAds ->
//                        if (!isAds) {
//                            loadAdsInterFail = true
//                        }
//                    }
//                }

//                loadSplashTimer()
//                Handler(Looper.getMainLooper()).postDelayed({
//                    AppOpenController.getInstance().showAdIfAvailable({
//                        gotoMain()
//
//                                                                      }, this)
//                }, 10000L)

            }

        }
    }

    override fun initListener() {

    }

    override fun initView() {
        try {
            // Khởi tạo logger cho Facebook
            val facebookLogger = AppEventsLogger.newLogger(this)
            // Tạo một Bundle để chứa tham số sự kiện
            val params = Bundle().apply {
                putString("SPLASH", "DONE")  // Thêm tham số cho sự kiện
            }
            // Ghi lại sự kiện "SPLASH"
            facebookLogger.logEvent("SPLASH", params)
            // Thông báo thành công
            Toast.makeText(this, getString(R.string.show_inter_ad), Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            // Thông báo lỗi nếu ghi sự kiện không thành công
            Toast.makeText(this, getString(R.string.show_inter_ad_error), Toast.LENGTH_SHORT).show()
            Log.e("InitView", "Error logging Facebook event", e) // Ghi log lỗi
        }
    }

    private fun gotoMain() {
        AppOpenController.getInstance().DeleteAdsListener()
        val isIntro: Boolean? = StorageLocal.get(IntroActivity::class.java.simpleName, false)

        if (isIntro == true) {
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
    }

    override fun onDestroy() {
        super.onDestroy()
        AppOpenController.getInstance().DeleteAdsListener()

//        disposable?.dispose()
//        if (loadAdsInterHome && FbRemoteConfig.remoteConfig.isInterHome) {
//           // AdMobManage.getInstance().loadPopupAds(getString(R.string.key_ads_inter_home))
//        }
    }

}