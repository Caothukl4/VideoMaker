package com.slideshow.maker.features.intro

import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.ads.AdsAppListener
import com.slideshow.maker.ads.natip.NativeAdsPool
import com.slideshow.maker.ads.natip.NativeSmallViewLight
import com.slideshow.maker.eventbus.EventBusData
import com.slideshow.maker.eventbus.RxBus
import com.slideshow.maker.remote.FbRemoteConfig
import com.triple.photo.video.maker.R
import kotlinx.coroutines.runBlocking

class AdsIntroUtils {
    var bannerNativeSmallViewOne: NativeSmallViewLight? = null
        private set
    var bannerNativeSmallViewTwo: NativeSmallViewLight? = null
        private set
    var bannerNativeSmallViewThree: NativeSmallViewLight? = null
        private set

    var nativeLanguage: NativeSmallViewLight? = null
        private set

    var nativeLanguageHigh: NativeSmallViewLight? = null
        private set

    var nativeLanguageDup: NativeSmallViewLight? = null
        private set

    var nativeLanguageDupHigh: NativeSmallViewLight? = null
        private set

    var isLoadNativeIntroOne: Boolean? = null
    var isLoadNativeIntroTwo: Boolean? = null
    var isLoadNativeIntroThree: Boolean? = null

    var nativeAdsPool: NativeAdsPool? = null

    fun loadAdsLanguage() {
        val context = VideoMakerApp.getInstance().applicationContext
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_LANGUE).isOn) {

            nativeLanguage?.keyAds = context.getString(R.string.key_ads_native_language)
            println("nativeLanguage_Key:" + nativeLanguage?.keyAds)
            nativeLanguage?.loadAds()
        }

        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_LANGUE_HIGH).isOn) {
            nativeLanguageHigh?.keyAds =
                context.getString(R.string.key_ads_native_language_high)
            println("nativeLanguageHigh_Key: " + nativeLanguageHigh?.keyAds)
            nativeLanguageHigh?.loadAds()
        }
    }

    fun loadAdsLanguageDup() {
        val context = VideoMakerApp.getInstance().applicationContext
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_LANGUE_DUP).isOn) {

            nativeLanguageDup?.keyAds = context.getString(R.string.key_ads_native_language_dup)
            println("nativeLanguageDup_Key:" + nativeLanguageDup?.keyAds)
            nativeLanguageDup?.loadAds()
        }

        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_LANGUE_DUP_HIGH).isOn) {
            nativeLanguageDupHigh?.keyAds =
                context.getString(R.string.key_ads_native_language_dup_high)
            println("nativeLanguageDupHigh_Key: " + nativeLanguageDupHigh?.keyAds)
            nativeLanguageDupHigh?.loadAds()
        }
    }

//    fun loadAdsNormalLanguage() {
//        val context = VideoMakerApp.getInstance().applicationContext
//        if (FbRemoteConfig.remoteConfig.isNativeLanguage) {
//            nativeLanguage?.keyAds = context.getString(R.string.key_ads_native_language)
//            println("nativeLanguage_key: " + nativeLanguage?.keyAds)
//            nativeLanguage?.loadAds()
//        }
//    }

    private fun init() {
        val context = VideoMakerApp.getInstance().applicationContext
        if (FbRemoteConfig.remoteConfig.isNativeLanguage) {
            nativeLanguage = NativeSmallViewLight(
                context,
                R.layout.layout_native_preview_light,
                R.layout.layout_native_meta_1
            )
            nativeLanguage?.isLoadBeforeAds = false
        }

        if (FbRemoteConfig.remoteConfig.isNativeLanguageHigh) {
            nativeLanguageHigh = NativeSmallViewLight(
                context,
                R.layout.layout_native_preview_light,
                R.layout.layout_native_meta_1
            )
            nativeLanguageHigh?.isLoadBeforeAds = false
        }

        if (FbRemoteConfig.remoteConfig.isNativeLanguageDup) {
            nativeLanguageDup = NativeSmallViewLight(
                context,
                R.layout.layout_native_preview_light,
                R.layout.layout_native_meta_1
            )
            nativeLanguageDup?.isLoadBeforeAds = false
        }

        if (FbRemoteConfig.remoteConfig.isNativeLanguageDupHigh) {
            nativeLanguageDupHigh = NativeSmallViewLight(
                context,
                R.layout.layout_native_preview_light,
                R.layout.layout_native_meta_1
            )
            nativeLanguageDupHigh?.isLoadBeforeAds = false
        }


    }

    fun loadAll() {
        val context = VideoMakerApp.getInstance().applicationContext

//
//        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ONBOARDING1).isOn) {
//            bannerNativeSmallViewOne = NativeSmallViewLight(
//                context,
//                R.layout.layout_native_preview_light,
//                R.layout.layout_native_meta_2
//            )
//            bannerNativeSmallViewOne?.keyAds = context.getString(R.string.key_ads_native_onboard_1)
//            bannerNativeSmallViewOne?.isLoadBeforeAds = false
//            bannerNativeSmallViewOne!!.loadAds()
//            bannerNativeSmallViewOne?.setAdListener(object : AdsAppListener {
//                override fun onLoaded(isLoaded: Boolean) {
//                    isLoadNativeIntroOne = isLoaded
//                    RxBus.getDefault()
//                        .postSticky(EventBusData(AdsIntroUtils::class.java.simpleName))
//                }
//
//                override fun onClick() {
//
//                }
//
//            })
//            bannerNativeSmallViewOne?.setConfig_ad(FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ONBOARDING1))
//            bannerNativeSmallViewOne?.loadAds()
//
//
//        }
//        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ONBOARDING2).isOn) {
//            bannerNativeSmallViewTwo = NativeSmallViewLight(
//                context,
//                R.layout.layout_native_preview_light,
//                R.layout.layout_native_meta_2
//            )
//            bannerNativeSmallViewTwo?.keyAds = context.getString(R.string.key_ads_native_onboard_2)
//            bannerNativeSmallViewTwo?.isLoadBeforeAds = false
//            bannerNativeSmallViewTwo?.setAdListener(object : AdsAppListener {
//                override fun onLoaded(isLoaded: Boolean) {
//                    isLoadNativeIntroTwo = isLoaded
//                    RxBus.getDefault()
//                        .postSticky(EventBusData(AdsIntroUtils::class.java.simpleName))
//                }
//
//                override fun onClick() {
//
//                }
//
//            })
//            bannerNativeSmallViewTwo?.setConfig_ad(FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ONBOARDING2))
//            bannerNativeSmallViewTwo?.loadAds()
//
//        }
//        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ONBOARDING3).isOn) {
//            bannerNativeSmallViewThree = NativeSmallViewLight(
//                context,
//                R.layout.layout_native_preview_light,
//                R.layout.layout_native_meta_2
//            )
//            bannerNativeSmallViewThree?.keyAds =
//                context.getString(R.string.key_ads_native_onboard_3)
//            bannerNativeSmallViewThree?.isLoadBeforeAds = false
//            bannerNativeSmallViewThree?.setAdListener(object : AdsAppListener {
//                override fun onLoaded(isLoaded: Boolean) {
//                    isLoadNativeIntroThree = isLoaded
//                    RxBus.getDefault()
//                        .postSticky(EventBusData(AdsIntroUtils::class.java.simpleName))
//                }
//
//                override fun onClick() {
//
//                }
//
//            })
//            bannerNativeSmallViewThree?.setConfig_ad(FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ONBOARDING3))
//            bannerNativeSmallViewThree?.loadAds()
//
//        }
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.ONBOARDING_FULL_SCREAN).isOn) {
            nativeAdsPool = NativeAdsPool(context)
            nativeAdsPool?.init { nativeAdsPool?.pop() }
            nativeAdsPool?.refresh(1)
        }
    }

    fun loadWithPos(position: Int) {
//        runBlocking {
            when (position) {
                0 -> {
                    bannerNativeSmallViewOne?.loadAds()
                }

                1 -> {
                    bannerNativeSmallViewTwo?.loadAds()
                }

                2 -> {
                    bannerNativeSmallViewThree?.loadAds()
                }

                else -> {}
            }
//        }
    }

    fun onDestroy() {
        bannerNativeSmallViewOne = null
        bannerNativeSmallViewTwo = null
        bannerNativeSmallViewThree = null
        manage = null
    }

    companion object {

        private var manage: AdsIntroUtils? = null
        val instance: AdsIntroUtils
            get() {
                if (manage == null) {
                    synchronized(AdsIntroUtils::class.java) {
                        if (manage == null) {
                            manage = AdsIntroUtils()
                            manage!!.init()
                        }
                    }
                }
                return manage!!
            }
    }
}
