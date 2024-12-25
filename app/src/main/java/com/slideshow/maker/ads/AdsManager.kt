package com.slideshow.maker.ads

import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.ads.callback.AdCallback
import com.slideshow.maker.remote.FbRemoteConfig.remoteConfig
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.triple.photo.video.maker.R

object AdsManager {
    var interstitialAdHome: InterstitialAd? = null
    var interstitialAdSelectPhoto: InterstitialAd? = null
    var loadInterstitialAdPickImg: InterstitialAd? = null
    var loadInterOpenApp: InterstitialAd? = null

//    fun loadInterstitialAdHome() {
//        if (remoteConfig.isInterHome) {
//            val context = VideoMakerApp.getInstance().applicationContext
//            AdMobManage.getInstance()
//                .loadPopupAds(context.getString(R.string.key_ads_inter_home), object : AdCallback {
//                    override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
//                        super.onInterstitialLoad(interstitialAd)
//                        interstitialAdHome = interstitialAd
//                    }
//
//                    override fun onAdFailedToLoad(adError: AdError?) {
//                        super.onAdFailedToLoad(adError)
//                        interstitialAdHome = null
//                    }
//                })
//        }
//    }
    fun loadInterstitialAdPickImg() {
    if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.EDIT_IMAGE_INTER).isOn) {
            val context = VideoMakerApp.getInstance().applicationContext
            AdMobManage.getInstance()
                .loadPopupAds(context.getString(R.string.selected_image_inter), object : AdCallback {
                    override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                        super.onInterstitialLoad(interstitialAd)
                        loadInterstitialAdPickImg = interstitialAd
                    }

                    override fun onAdFailedToLoad(adError: AdError?) {
                        super.onAdFailedToLoad(adError)
                        loadInterstitialAdPickImg = null
                    }
                })
        }
    }
    fun loadInterOpenApp() {
//        if (remoteConfig.isInterPickImg) {
        val context = VideoMakerApp.getInstance().applicationContext
        AdMobManage.getInstance()
            .loadPopupAds(context.getString(R.string.selected_image_inter), object : AdCallback {
                override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                    super.onInterstitialLoad(interstitialAd)
                    loadInterOpenApp = interstitialAd
                }

                override fun onAdFailedToLoad(adError: AdError?) {
                    super.onAdFailedToLoad(adError)
                    loadInterOpenApp = null
                }
            })
//        }
    }

    fun loadInterstitialAdSelectPhoto() {
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.SELECT_IMAGE_INTER).isOn) {
            val context = VideoMakerApp.getInstance().applicationContext
            AdMobManage.getInstance()
                .loadPopupAds(context.getString(R.string.selected_image_inter),
                    object : AdCallback {
                        override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                            super.onInterstitialLoad(interstitialAd)

                            interstitialAdSelectPhoto = interstitialAd
                        }

                        override fun onAdFailedToLoad(adError: AdError?) {
                            super.onAdFailedToLoad(adError)
                            interstitialAdSelectPhoto = null
                        }
                    })
        }
    }
}