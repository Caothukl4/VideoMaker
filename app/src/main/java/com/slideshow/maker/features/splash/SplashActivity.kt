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
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad
import com.slideshow.maker.AudienceNetworkInitializeHelper
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.ads.AdMobManage
import com.slideshow.maker.ads.AdsConsentManager
import com.slideshow.maker.ads.AdsInterListener
import com.slideshow.maker.ads.AdsManager.loadInterstitialAdPickImg
import com.slideshow.maker.ads.AppOpenController
import com.slideshow.maker.ads.callback.AdCallback
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadLanguage
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadLanguageDup
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadOnBoarding1
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadOnBoarding2
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadOnBoarding3
import com.slideshow.maker.ads.popup.PopupSplashManage
import com.slideshow.maker.base.BaseActivity
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.features.home.HomeActivity
import com.slideshow.maker.features.intro.AdsIntroUtils
import com.slideshow.maker.features.intro.IntroActivity
import com.slideshow.maker.features.language.LanguageActivity
import com.slideshow.maker.model.Lang
import com.slideshow.maker.remote.FbRemoteConfig
import com.slideshow.maker.storage.data.StorageLocal
import com.slideshow.maker.utils.KeyUtils
import com.slideshow.maker.utils.LanguageUtils
import com.triple.photo.video.maker.BuildConfig
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivitySplashBinding
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.disposables.Disposable
import io.reactivex.rxjava3.schedulers.Schedulers
import java.util.Objects
import java.util.concurrent.TimeUnit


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


    fun initDataX() {
        KeyUtils.printHashKey(this)
        AdMobManage.getInstance().onDestroy()
        AudienceNetworkInitializeHelper.initialize(applicationContext, BuildConfig.DEBUG)
        FbRemoteConfig_v2.requestRemoteConfig {
            AppOpenController.getInstance().init(VideoMakerApp.getInstance())
            AppOpenController.getInstance().fetchAdWithId(
                "ca-app-pub-9407055650066012/9234007168",
                "ca-app-pub-9407055650066012/6824402025",
                "ca-app-pub-9407055650066012/8217374747"
            )
            AppOpenController.getInstance().SetAdsListener { gotoMain()



            }
            this@SplashActivity.runOnUiThread {

                AppOpenController.getInstance().init(VideoMakerApp.getInstance())

                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.BANNER_SPLASH_SCREAN).isOn) {
                    binding.banner.loadAd()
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
                if (isIntro != true) {

                    if (find_remoteConfig_ad(AdConfig.NATIVE_LANGUE).isOn) {
                        Objects.requireNonNull(NativeUtils_PreloadLanguage.instance)
                            ?.loadAdsCustomNative(
                                getString(R.string.key_ads_native_language),
                                getString(R.string.key_ads_native_language2),
                                getString(R.string.key_ads_native_language3)

                            )
                    }
                    if (find_remoteConfig_ad(AdConfig.NATIVE_LANGUE_DUP).isOn) {
                        Objects.requireNonNull(NativeUtils_PreloadLanguageDup.instance)
                            ?.loadAdsCustomNative(
                                getString(R.string.key_ads_native_language_dup),
                                getString(R.string.key_ads_native_language_dup2),
                                getString(R.string.key_ads_native_language_dup3),

                                )
                    }
                    if (find_remoteConfig_ad(AdConfig.ONBOARDING1).isOn) {
                        Objects.requireNonNull(NativeUtils_PreloadOnBoarding1.instance)
                            ?.loadAdsCustomNative(
                                getString(R.string.key_ads_native_onboard_1_1),
                                getString(R.string.key_ads_native_onboard_1_2),
                                getString(R.string.key_ads_native_onboard_1_3)

                            )
                    }
                    if (find_remoteConfig_ad(AdConfig.ONBOARDING2).isOn) {
                        Objects.requireNonNull(NativeUtils_PreloadOnBoarding2.instance)
                            ?.loadAdsCustomNative(
                                getString(R.string.key_ads_native_onboard_2_1),
                                getString(R.string.key_ads_native_onboard_2_2),
                                getString(R.string.key_ads_native_onboard_2_3),

                                )
                    }
                    if (find_remoteConfig_ad(AdConfig.ONBOARDING3).isOn) {
                        Objects.requireNonNull(NativeUtils_PreloadOnBoarding3.instance)
                            ?.loadAdsCustomNative(
                                getString(R.string.key_ads_native_onboard_3_1),
                                getString(R.string.key_ads_native_onboard_3_2),
                                getString(R.string.key_ads_native_onboard_3_3),
                            )
                    }
                    if (find_remoteConfig_ad(AdConfig.ONBOARDING_FULL_SCREAN).isOn) {
                        AdsIntroUtils.instance.loadAll()
                    }
                }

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

    private fun gotoShowWithAds(ad: InterstitialAd) {
        disposable?.dispose()
        Handler(Looper.getMainLooper()).postDelayed({
            PopupSplashManage.getInstance().showAdsPopup(this, ad) {
                gotoMain()
            }
        }, 200L)
    }

    private fun loadSplashTimer() {
        disposable = Observable.interval(1, TimeUnit.SECONDS).subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread()).subscribe {
                if (!isFinishing && isAlive) {
                    runOnUiThread {
                        synchronized(this) {
                            countTimeSplash++
                            val holdUserIn4Seconds = countTimeSplash > 3L

                            if (this.countTimeSplash >= MAX_TIME_SPLASH) {
                                if (holdUserIn4Seconds) {
//                                    gotoMain()
//
////                                    val isInterSplashHigh =
////                                        FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.INTER_SPLASH_SCREAN_HIGH).isOn
////                                    val isInterSplash =
////                                        FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.INTER_SPLASH_SCREAN).isOn
//
//                                    if (!isInterSplashHigh && !isInterSplash && countTimeSplash >= MIN_TIME_SPLASH) {
//                                        if (holdUserIn4Seconds) {
//                                            disposable?.dispose()
//                                            gotoMain()
//                                        }
//                                    } else if (isInterSplashHigh && isInterSplash) {
//                                        if (loadAdsInterFail && loadAdsInterHighFail) {
//                                            if (holdUserIn4Seconds) {
//                                                disposable?.dispose()
//                                                gotoMain()
//                                            }
//                                        }
//                                        if (loadAdsInterHighFail && PopupSplashManage.getInstance().isCheckInter) {
//                                            if (holdUserIn4Seconds) {
//                                                gotoShowWithAds(PopupSplashManage.getInstance().interstitialAd)
//                                            }
//                                        }
//                                    } else if (isInterSplashHigh) {
//                                        if (loadAdsInterHighFail) {
//                                            if (holdUserIn4Seconds) {
//                                                disposable?.dispose()
//                                                gotoMain()
//                                            }
//                                        }
//                                    } else if (isInterSplash) {
//                                        if (loadAdsInterFail) {
//                                            if (holdUserIn4Seconds) {
//                                                disposable?.dispose()
//                                                gotoMain()
//                                            }
//                                        }
//                                        if (PopupSplashManage.getInstance().isCheckInter) {
//                                            if (holdUserIn4Seconds) {
//                                                gotoShowWithAds(PopupSplashManage.getInstance().interstitialAd)
//                                            }
//                                        }
//                                    } else if (this.countTimeSplash >= MAX_TIME_SPLASH) {
//                                        if (holdUserIn4Seconds) {
//                                            gotoMain()
//                                        }
//
//                                    }


                                }
                            }
                        }
                    }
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
                HomeActivity::class.java, true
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

//        disposable?.dispose()
//        if (loadAdsInterHome && FbRemoteConfig.remoteConfig.isInterHome) {
//           // AdMobManage.getInstance().loadPopupAds(getString(R.string.key_ads_inter_home))
//        }
    }

}