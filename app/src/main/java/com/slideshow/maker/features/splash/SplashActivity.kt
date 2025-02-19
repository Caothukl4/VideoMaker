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
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.findKeyConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.library.ads.code.admanager.AdLoad_BannerCallback
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.BannerAdManager
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_livedata.NativeAdManager_preloadLiveData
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
import io.reactivex.rxjava3.disposables.Disposable



@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity<ActivitySplashBinding, NoneViewModel>() {
    private var isAlive = true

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
                "ca-app-pub-9407055650066012/4412421719",
            )
            this@SplashActivity.runOnUiThread {
                AppOpenController.getInstance().init(VideoMakerApp.getInstance())

                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.SPLASHBANNER).isOn) {
                    var bannerids = getString(R.string.key_ads_banner_splash)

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
                }

                val isIntro: Boolean? =
                    StorageLocal.get(IntroActivity::class.java.simpleName, false)
                var nativeads = mutableListOf<String>()
                if (isIntro != true) {

                    if (find_remoteConfig_ad(AdConfig.NATIVELANGUAGE).isOn) {
                        if(findKeyConfig(getString(R.string.key_ads_native_language))){
                            nativeads.add(getString(R.string.key_ads_native_language))
                        }


                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVELANGUAGE_SELECT).isOn) {

                        if(findKeyConfig(getString(R.string.key_ads_native_language_dup))){
                            nativeads.add(getString(R.string.key_ads_native_language_dup))
                        }

                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1).isOn) {
                        if(findKeyConfig(getString(R.string.key_ads_native_onboard_1_1))){
                            nativeads.add(getString(R.string.key_ads_native_onboard_1_1))
                        }
                    }

                    if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn) {


                        if(findKeyConfig(getString(R.string.key_ads_native_onboard_2_1))){
                            nativeads.add(getString(R.string.key_ads_native_onboard_2_1))
                        }

                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn) {


                        if(findKeyConfig(getString(R.string.key_ads_native_onboard_3_1))){
                            nativeads.add(getString(R.string.key_ads_native_onboard_3_1))
                        }


                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_4).isOn) {


                        if(findKeyConfig(getString(R.string.key_ads_native_onboard_4_1))){
                            nativeads.add(getString(R.string.key_ads_native_onboard_4_1))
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

                }
                NativeAdManager_preloadLiveData.preloadAd(this, nativeads, object : AdLoad_NativeCallback {
                    override fun onAdFailedToLoad(adError: LoadAdError) {
                    }

                    override fun onAdLoaded() {
                    }

                    override fun onPaidEvent(adValue: AdValue, adUnitId: String, ad: NativeAd) {

                    }


                })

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
    }

    override fun onDestroy() {
        super.onDestroy()
        AppOpenController.getInstance().DeleteAdsListener()
    }

}