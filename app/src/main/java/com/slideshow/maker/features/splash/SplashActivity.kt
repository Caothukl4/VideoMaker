package com.slideshow.maker.features.splash

import android.annotation.SuppressLint
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import com.slideshow.maker.AudienceNetworkInitializeHelper
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.ads.AdMobManage
import com.slideshow.maker.ads.AdsConsentManager
import com.slideshow.maker.ads.AppOpenController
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
import com.facebook.appevents.AppEventsLogger
import com.google.android.gms.ads.interstitial.InterstitialAd
//import com.inmobi.sdk.InMobiSdk
//import com.inmobi.sdk.SdkInitializationListener
import com.triple.photo.video.maker.BuildConfig
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.ActivitySplashBinding
//import com.vungle.ads.InitializationListener
//import com.vungle.ads.VungleAds
//import com.vungle.ads.VungleError
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.disposables.Disposable
import io.reactivex.rxjava3.schedulers.Schedulers
import org.json.JSONException
import org.json.JSONObject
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
        FbRemoteConfig.requestRemoteConfig {
            this@SplashActivity.runOnUiThread {
                AppOpenController.getInstance().init(VideoMakerApp.getInstance())
                if (FbRemoteConfig.remoteConfig.isBannerSplash) {
                    binding.banner.loadAd()
                }
                val lang: Lang? = LanguageUtils.getLanguageModel(
                    this, Lang::class.java.simpleName, Lang::class.java
                )
                val isIntro: Boolean? =
                    StorageLocal.get(IntroActivity::class.java.simpleName, false)
                if (lang == null) {
                    AdsIntroUtils.instance.loadAdsLanguage()
                    AdsIntroUtils.instance.loadAdsLanguageDup()
                } else if (isIntro == false) {
                    AdsIntroUtils.instance.loadAll()
                }
                println("XXXXXXX_interstitialAdHigh" + FbRemoteConfig.remoteConfig.isInterSplashHigh)
                if (FbRemoteConfig.remoteConfig.isInterSplashHigh) {
                    PopupSplashManage.getInstance().loadPopupAdsHigh(
                        getString(R.string.key_ads_inter_splash_high)
                    ) { isAds ->
                        if (!isAds) {
                            loadAdsInterHighFail = true
                        } else {
                            println("PopupSplashManage" + PopupSplashManage.getInstance().interstitialAdHigh)
                            gotoShowWithAds(PopupSplashManage.getInstance().interstitialAdHigh)
                        }
                    }
                }

                if (FbRemoteConfig.remoteConfig.isInterSplash) {
                    PopupSplashManage.getInstance().loadPopupAds(
                        getString(R.string.key_ads_inter_splash)
                    ) { isAds ->
                        if (!isAds) {
                            loadAdsInterFail = true
                        }
                    }
                }

                loadSplashTimer()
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
                            val isInterSplashHigh = FbRemoteConfig.remoteConfig.isInterSplashHigh
                            val isInterSplash = FbRemoteConfig.remoteConfig.isInterSplash

                            if (!isInterSplashHigh && !isInterSplash && countTimeSplash >= MIN_TIME_SPLASH) {
                                if (holdUserIn4Seconds) {
                                    disposable?.dispose()
                                    gotoMain()
                                }
                            } else if (isInterSplashHigh && isInterSplash) {
                                if (loadAdsInterFail && loadAdsInterHighFail) {
                                    if (holdUserIn4Seconds) {
                                        disposable?.dispose()
                                        gotoMain()
                                    }
                                }
                                if (loadAdsInterHighFail && PopupSplashManage.getInstance().isCheckInter) {
                                    if (holdUserIn4Seconds) {
                                        gotoShowWithAds(PopupSplashManage.getInstance().interstitialAd)
                                    }
                                }
                            } else if (isInterSplashHigh) {
                                if (loadAdsInterHighFail) {
                                    if (holdUserIn4Seconds) {
                                        disposable?.dispose()
                                        gotoMain()
                                    }
                                }
                            } else if (isInterSplash) {
                                if (loadAdsInterFail) {
                                    if (holdUserIn4Seconds) {
                                        disposable?.dispose()
                                        gotoMain()
                                    }
                                }
                                if (PopupSplashManage.getInstance().isCheckInter) {
                                    if (holdUserIn4Seconds) {
                                        gotoShowWithAds(PopupSplashManage.getInstance().interstitialAd)
                                    }
                                }
                            } else if (this.countTimeSplash >= MAX_TIME_SPLASH) {
                                if (holdUserIn4Seconds) {
                                    gotoMain()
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


    /*
    phần nguyên bản

    override fun initView() {
        if (BuildConfig.DEBUG) {
            try {
                //Event fb_success
                val facebookLogger = AppEventsLogger.newLogger(this)
                val params = Bundle()
                params.putString("SPLASH", "DONE")
                facebookLogger.logEvent("SPLASH", params)
                Toast.makeText(this, getString(R.string.facebook_success), Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(this, getString(R.string.facebook_error), Toast.LENGTH_SHORT).show()
            }
        }
    }
     */

    private fun gotoMain() {
        val lang: Lang? = LanguageUtils.getLanguageModel(
            this, Lang::class.java.simpleName, Lang::class.java
        )
        val isIntro: Boolean? = StorageLocal.get(IntroActivity::class.java.simpleName, false)

        if (lang != null) {
            openActivity(
                if (isIntro == true) HomeActivity::class.java else IntroActivity::class.java, true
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
        disposable?.dispose()
//        if (loadAdsInterHome && FbRemoteConfig.remoteConfig.isInterHome) {
//           // AdMobManage.getInstance().loadPopupAds(getString(R.string.key_ads_inter_home))
//        }
    }

}
