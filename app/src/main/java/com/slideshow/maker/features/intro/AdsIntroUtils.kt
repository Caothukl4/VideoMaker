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


    var nativeAdsPool: NativeAdsPool? = null

    private fun init() {
    }

    fun loadAll() {
        val context = VideoMakerApp.getInstance().applicationContext
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.FULL_SCREEN_ONBOARDING).isOn) {
            nativeAdsPool = NativeAdsPool(context)
            nativeAdsPool?.init { nativeAdsPool?.pop() }
            nativeAdsPool?.refresh(1)
        }
    }

    fun onDestroy() {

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
