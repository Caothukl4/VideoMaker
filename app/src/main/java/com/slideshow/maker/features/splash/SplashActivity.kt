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
    val NOTIFICATION_PERMISSION_CODE: Int = 1001
    private var adRequestTime: Long = 0
    private var currentScreen= "SplashScreen"
    private val remoteConfig = Firebase.remoteConfig
    override fun initData() {

        VideoMakerApp.getAdEventTracker().logScreenView("SplashScreen")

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

    fun requestPermission() {
        Log.d("PermissionCheck", "Checking Android version: ${Build.VERSION.SDK_INT}")
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Log.d("PermissionCheck", "Requesting notification permission")
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    NOTIFICATION_PERMISSION_CODE
                )
            } else {
                Log.d("PermissionCheck", "Permission already granted")
            }
        } else {
            Log.d("PermissionCheck", "Android version < 13, no need to request permission")
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == NOTIFICATION_PERMISSION_CODE) {
            if (grantResults.size > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Người dùng đã cấp quyền
                Log.d("Spash", "Notification permission granted!")
            } else {
                // Người dùng từ chối quyền
                Log.d("Spash", "Notification permission denied!")
            }
        }
    }

    override fun onStop() {
        super.onStop()
        VideoMakerApp.getRoasManager().sendSessionReport()
    }

    @SuppressLint("Range")
    fun initDataX() {
        KeyUtils.printHashKey(this)
        AdMobManage.getInstance().onDestroy()
        requestPermission()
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
                                VideoMakerApp.getAdEventTracker().logAdFailed(logger.adUnitId, "banner", logger.adType, currentScreen,logger.errorCode,logger.errorMessage )
                            }

                            override fun onAdLoaded(
                                adId: String,
                                responseInfo: ResponseInfo,
                                logger: AdData.LogAdLoaded
                            ) {
                                VideoMakerApp.getAdEventTracker().logAdLoaded(logger.adUnitId,"banner",logger.adType,currentScreen)

                            }

                            override fun onClick(
                                adUnitId: String,
                                ad: AdView,
                                logger: AdData.LogAdClick
                            ) {
                                VideoMakerApp.getAdEventTracker().logAdClick(logger.adUnitId,"banner",logger.adType,currentScreen)
                                VideoMakerApp.getRoasManager().addAdClick("banner")
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")

                            }

                            override fun onImpression(
                                adUnitId: String,
                                ad: AdView,
                                logger: AdData.LogAdImpression,
                                logger2: AdData.LogBidderPerformance
                            ) {
                                VideoMakerApp.getAdEventTracker().logAdImpression(logger.adUnitId,"banner",logger.revenue,logger.currency,logger.adType,currentScreen)
                                VideoMakerApp.getRoasManager().addAdImpression("banner")
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression")
                            }

                            override fun onPaidEvent(
                                adValue: AdValue,
                                adUnitId: String,
                                ad: AdView,
                                logger: AdData.LogAdRevenue,
                                logger2: AdData.LogBiddingAuction
                            ) {
                                VideoMakerApp.getRoasManager().addAdRevenue("banner",logger.revenue)
                                VideoMakerApp.getAdEventTracker().logOnPaidEvent(logger.adUnitId,"banner",logger.revenue,logger.currency,logger.adType,currentScreen)

                            }

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {

                                VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"banner",logger.adType,currentScreen)
                            }

                        })
                }

                val isIntro: Boolean? =
                    StorageLocal.get(IntroActivity::class.java.simpleName, false)
                var nativeads = mutableListOf<String>()
                var interAds = mutableListOf<String>()
                var rewaAds = mutableListOf<String>()
                var bannerAds = mutableListOf<String>()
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
                if (find_remoteConfig_ad(AdConfig.STUIO_NATIVE).isOn) {
                    nativeads.add(getString(R.string.studio_native))

                }
                if (find_remoteConfig_ad(AdConfig.IMAGE_EDIT_BANNER).isOn) {
                    bannerAds.add(getString(R.string.image_edit_banner))
                }
                if (find_remoteConfig_ad(AdConfig.VIDEO_EDIT_BANNER).isOn) {
                    bannerAds.add(getString(R.string.video_edit_banner))
                }
                if (find_remoteConfig_ad(AdConfig.SAMPLE_VIDEO_NATIVE).isOn) {
                    nativeads.add(getString(R.string.AM_Studio_Detail_Sample_Video_Native))
                }
                if (find_remoteConfig_ad(AdConfig.SAVING_PROCESS_NATIVE).isOn) {
                    nativeads.add(getString(R.string.AM_Popup_Saving_Process_native))
                }
                if (find_remoteConfig_ad(AdConfig.SAVE_NATIVE).isOn) {
                    nativeads.add(getString(R.string.AM_Popup_Save_native))
                }
                if (find_remoteConfig_ad(AdConfig.FRAME_SELECTED_INTER).isOn) {
                    interAds.add(getString(R.string.AM_frame_selected_inter))
                }
                if (find_remoteConfig_ad(AdConfig.FILTER_SELECTED_INTER).isOn) {
                    interAds.add(getString(R.string.AM_filter_selected_inter))
                }
                if (find_remoteConfig_ad(AdConfig.EDIT_IMAGE_INTER).isOn) {
                    interAds.add(getString(R.string.edit_image_inter))
                }
                if (find_remoteConfig_ad(AdConfig.SELECT_IMAGE_INTER).isOn) {
                    interAds.add(getString(R.string.selected_image_inter))
                }
                if (find_remoteConfig_ad(AdConfig.CATEGORY_MUSIC_INTER).isOn) {
                    interAds.add(getString(R.string.AM_category_music_inter))
                }
                if (find_remoteConfig_ad(AdConfig.INTER_UNINSTALL).isOn) {
                    interAds.add(getString(R.string.AM_uninstall_inter))
                }
                if (find_remoteConfig_ad(AdConfig.INTER_CREATE).isOn) {
                    interAds.add(getString(R.string.AM_create_inter))
                }
                if (find_remoteConfig_ad(AdConfig.SAVE_VIDEO_REWARD).isOn) {
                    rewaAds.add(getString(R.string.save_video_reward))
                }
                if (find_remoteConfig_ad(AdConfig.TRANSITION_SELECTED_INTER).isOn) {
                    interAds.add(getString(R.string.AM_transition_selected_inter))
                }
                if (find_remoteConfig_ad(AdConfig.DEFAULT_MUSIC_NATIVE).isOn) {
                    nativeads.add(getString(R.string.AM_default_music_native))
                }
                if (find_remoteConfig_ad(AdConfig.LIST_MUSIC_NATIVE).isOn) {
                    nativeads.add(getString(R.string.AM_list_music_native))
                }
                if (find_remoteConfig_ad(AdConfig.POP_UP_HOORAY).isOn) {
                    nativeads.add(getString(R.string.pop_up_hooray))
                }
                if (find_remoteConfig_ad(AdConfig.SAVE_VIDEO_REWARD_FINAL).isOn) {
                    rewaAds.add(getString(R.string.save_video_reward_final))
                }
                if (find_remoteConfig_ad(AdConfig.RATIO_SELECTED_REWARD).isOn) {
                    rewaAds.add(getString(R.string.AM_ratio_reward))
                }
                if (find_remoteConfig_ad(AdConfig.HOME_NATIVE).isOn) {
                    nativeads.add(getString(R.string.AM_home_native_1))
                }
                if (find_remoteConfig_ad(AdConfig.HOME_NATIVE2).isOn) {
                    nativeads.add(getString(R.string.AM_home_native2))
                }
                if (find_remoteConfig_ad(AdConfig.ALL_MEDIA_NATIVE).isOn) {
                    nativeads.add(getString(R.string.AM_all_media_native))
                }
                if (find_remoteConfig_ad(AdConfig.POP_UP_DISCARD).isOn) {
                    nativeads.add(getString(R.string.pop_up_discard))
                }
                if (find_remoteConfig_ad(AdConfig.POP_UP_LOADING).isOn) {
                    nativeads.add(getString(R.string.pop_up_loading))
                }
                if (find_remoteConfig_ad(AdConfig.NATIVE_UNINSTALL).isOn) {
                    nativeads.add(getString(R.string.AM_uninstall_native))
                }

                RewardNormalAdManager_preloadLiveData.preloadAd(
                    this,
                    rewaAds,
                    object : AdLoad_RewardCallback {


                        override fun onAdFailedToLoad(
                            adId: String,
                            adError: LoadAdError,
                            logAdClosed: AdData.LogAdLoadFailure
                        ) {
                            VideoMakerApp.getAdEventTracker().logAdFailed(logAdClosed.adUnitId,"reward",logAdClosed.adType,currentScreen,logAdClosed.errorCode,logAdClosed.errorMessage)


                        }

                        override fun onAdLoaded(
                            adId: String,
                            responseInfo: ResponseInfo,
                            logSuccess: AdData.LogAdLoaded
                        ) {
                            VideoMakerApp.getAdEventTracker().logAdLoaded(logSuccess.adUnitId,"reward",logSuccess.adType,currentScreen)
                        }

                        override fun onPaidEvent(
                            adValue: AdValue,
                            adUnitId: String,
                            ad: RewardedAd,
                            logPaid: AdData.LogAdRevenue,
                            logBiddingAuction: AdData.LogBiddingAuction
                        ) {
                            VideoMakerApp.getRoasManager().addAdRevenue("reward",logPaid.revenue)
                            VideoMakerApp.getAdEventTracker().logOnPaidEvent(logPaid.adUnitId,"reward",logPaid.revenue,logPaid.currency,logPaid.adType,currentScreen)
                        }

                        override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {
                            VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"reward",logger.adType,currentScreen)
                        }

                    }
                )
                InterAdManager_preloadLiveData.preloadAd(
                    this,
                    interAds,
                    object : AdLoad_InterstitialCallback {
                        override fun onAdFailedToLoad(
                            id: String,
                            adError: LoadAdError,
                            logFalse: AdData.LogAdLoadFailure
                        ) {
                            VideoMakerApp.getAdEventTracker().logAdFailed(logFalse.adUnitId,"interstitial",logFalse.adType,currentScreen,logFalse.errorCode,logFalse.errorMessage)
                        }

                        override fun onAdLoaded(
                            id: String,
                            responseInfo: ResponseInfo,
                            logSuccess: AdData.LogAdLoaded
                        ) {
                            VideoMakerApp.getAdEventTracker().logAdLoaded(logSuccess.adUnitId,"interstitial",logSuccess.adType,currentScreen)
                        }

                        override fun onPaidEvent(
                            adValue: AdValue,
                            adUnitId: String,
                            ad: InterstitialAd,
                            logPaid: AdData.LogAdRevenue,
                            logBiddingAuction: AdData.LogBiddingAuction
                        ) {
                            VideoMakerApp.getRoasManager().addAdRevenue("interstitial",logPaid.revenue)
                            VideoMakerApp.getAdEventTracker().logOnPaidEvent(logPaid.adUnitId,"interstitial",logPaid.revenue,logPaid.currency,logPaid.adType,currentScreen)
                        }

                        override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {
                            VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"interstitial",logger.adType,currentScreen)
                                }
                    })
                NativeAdManager_preloadLiveData.preloadAd(
                    this,
                    nativeads,
                    object : AdLoad_NativeCallback {
                        override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                            VideoMakerApp.getRoasManager().addAdClick("native")
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")

                            VideoMakerApp.getAdEventTracker().logAdClick(logImpression.adUnitId,"native",logImpression.adType,currentScreen)

                        }

                        override fun onAdFailedToLoad(
                            adId: String,
                            adError: LoadAdError,
                            logAdLoadFailure: AdData.LogAdLoadFailure
                        ) {
                            VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.adUnitId,"native",logAdLoadFailure.adType,currentScreen,logAdLoadFailure.errorCode,logAdLoadFailure.errorMessage)

                        }

                        override fun onAdImpression(
                            adId: String,
                            logImpression: AdData.LogAdImpression
                        ) {
                            VideoMakerApp.getRoasManager().addAdImpression("native")
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression")
                            VideoMakerApp.getAdEventTracker().logAdImpression(logImpression.adUnitId,"native",logImpression.revenue,logImpression.currency,logImpression.adType,currentScreen)

                        }

                        override fun onAdLoaded(
                            adId: String,
                            responseInfo: ResponseInfo,
                            logSuccess: AdData.LogAdLoaded
                        ) {

                            VideoMakerApp.getAdEventTracker().logAdLoaded(logSuccess.adUnitId,"native",logSuccess.adType,currentScreen)
                        }

                        override fun onPaidEvent(
                            adValue: AdValue,
                            adUnitId: String,
                            ad: NativeAd,
                            logPaid: AdData.LogAdRevenue,
                            logBiddingAuction: AdData.LogBiddingAuction
                        ) {
                            VideoMakerApp.getRoasManager().addAdRevenue("native",logPaid.revenue)
                            VideoMakerApp.getAdEventTracker().logOnPaidEvent(logPaid.adUnitId,"native",logPaid.revenue,logPaid.currency,logPaid.adType,currentScreen)

                        }

                        override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {
                            VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)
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