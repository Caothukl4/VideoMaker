package com.slideshow.maker.ads.nativev2;

import android.os.Handler
import android.os.Looper
import android.util.Log
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.ads.AdsAppListener
import com.slideshow.maker.ads.natip.NativeSmallViewLight
import com.slideshow.maker.remotev2.Config_ad
import com.triple.photo.video.maker.R

class NativeUtils_Home {

    var nativeCustom1: NativeSmallViewLight? = null
        private set
    var nativeCustom2: NativeSmallViewLight? = null
        private set
    var nativeCustom3: NativeSmallViewLight? = null
        private set
    var nativeCustom: NativeSmallViewLight? = null
        private set
    var native1Loaded = false
    var native2Loaded = false
    var native3Loaded = false

    fun loadAdsCustomNative(key1: String, key2: String, key3: String) {

        nativeCustom1?.keyAds = key1
        nativeCustom1?.loadAds()
        nativeCustom1?.setAdListener(object : AdsAppListener {
            override fun onLoaded(isLoaded: Boolean) {
                if (isLoaded) {
                    native1Loaded = true
                } else {
                    nativeCustom1 = null
                }
            }

            override fun onClick() {
            }

        })
        nativeCustom2?.keyAds = key2
        nativeCustom2?.loadAds()
        nativeCustom2?.setAdListener(object : AdsAppListener {
            override fun onLoaded(isLoaded: Boolean) {
                if (isLoaded) {
                    native2Loaded = true
                } else {
                    nativeCustom2 = null
                }
            }

            override fun onClick() {
            }

        })
        nativeCustom3?.keyAds = key3
        nativeCustom3?.loadAds()
        nativeCustom3?.setAdListener(object : AdsAppListener {
            override fun onLoaded(isLoaded: Boolean) {
                if (isLoaded) {
                    native3Loaded = true
                } else {
                    nativeCustom3 = null
                }
            }

            override fun onClick() {
            }

        })


    }

    var isLoading = false
    fun loadAdsCustomNativeNshow(
        key1: String,
        key2: String,
        key3: String,
        adListener: AdsNativeListener
    ) {
        if (!isLoading)
            isLoading = true
        if (FbRemoteConfig_v2.findKeyConfig(key1)) {
            nativeCustom1?.keyAds = key1
            nativeCustom1?.loadAds()
            nativeCustom1?.setAdListener(object : AdsAppListener {
                override fun onLoaded(isLoaded: Boolean) {
                    if (isLoaded) {
                        native1Loaded = true
                    } else {
                        nativeCustom1 = null
                    }
                }

                override fun onClick() {
                }

            })
        } else {
            nativeCustom1 = null

        }
        if (FbRemoteConfig_v2.findKeyConfig(key2)) {
            nativeCustom2?.keyAds = key2
            nativeCustom2?.loadAds()
            nativeCustom2?.setAdListener(object : AdsAppListener {
                override fun onLoaded(isLoaded: Boolean) {
                    if (isLoaded) {
                        native2Loaded = true
                    } else {
                        nativeCustom2 = null
                    }
                }

                override fun onClick() {
                }

            })
        } else {
            nativeCustom2 = null

        }
        if (FbRemoteConfig_v2.findKeyConfig(key3)) {

            nativeCustom3?.keyAds = key3
            nativeCustom3?.loadAds()
            nativeCustom3?.setAdListener(object : AdsAppListener {
                override fun onLoaded(isLoaded: Boolean) {
                    if (isLoaded) {
                        native3Loaded = true
                    } else {
                        nativeCustom3 = null
                    }
                }

                override fun onClick() {
                }

            })
        } else {
            nativeCustom3 = null

        }



        Handler(Looper.getMainLooper()).postDelayed({

            if (native1Loaded) {
                adListener.onLoaded(true, nativeCustom1)
                Log.d("qq", "native1Loaded")
                native1Loaded = false
                native2Loaded = false
                native3Loaded = false
                return@postDelayed
            }
            if (native2Loaded) {
                Log.d("qq", "native2Loaded")
                adListener.onLoaded(true, nativeCustom2)
                native1Loaded = false
                native2Loaded = false
                native3Loaded = false
                return@postDelayed
            }
            if (native3Loaded) {
                Log.d("qq", "native3Loaded")
                adListener.onLoaded(true, nativeCustom3)
                native1Loaded = false
                native2Loaded = false
                native3Loaded = false
                return@postDelayed
            }
            adListener.onLoaded(false, null)
            native1Loaded = false
            native2Loaded = false
            native3Loaded = false
            isLoading = false
        }, 2000L)


    }
    fun showNative(adListener:AdsNativeListener){
        if (native1Loaded) {
            adListener.onLoaded(true, nativeCustom1)
            Log.d("qq", "native1Loaded")
            native1Loaded = false
            native2Loaded = false
            native3Loaded = false
            nativeCustom1 = null

            return
        }
        if (native2Loaded) {
            Log.d("qq", "native2Loaded")
            adListener.onLoaded(true, nativeCustom2)
            native1Loaded = false
            native2Loaded = false
            native3Loaded = false
            nativeCustom2 = null

            return
        }
        if (native3Loaded) {
            Log.d("qq", "native3Loaded")
            adListener.onLoaded(true, nativeCustom3)
            native1Loaded = false
            native2Loaded = false
            native3Loaded = false
            nativeCustom3 = null

            return
        }
        adListener.onLoaded(false, null)
        native1Loaded = false
        native2Loaded = false
        native3Loaded = false
        isLoading = false
    }

    private fun init() {
        val context = VideoMakerApp.getInstance().applicationContext

        nativeCustom1 = NativeSmallViewLight(
            context,
            R.layout.layout_native_preview_light,
            R.layout.layout_native_meta_1
        )
        nativeCustom2 = NativeSmallViewLight(
            context,
            R.layout.layout_native_preview_light,
            R.layout.layout_native_meta_1
        )
        nativeCustom3 = NativeSmallViewLight(
            context,
            R.layout.layout_native_preview_light,
            R.layout.layout_native_meta_1
        )
        nativeCustom = NativeSmallViewLight(
            context,
            R.layout.layout_native_preview_light,
            R.layout.layout_native_meta_1
        )
        nativeCustom1!!.setConfig_ad(ConfigAd)
        nativeCustom2!!.setConfig_ad(ConfigAd)
        nativeCustom3!!.setConfig_ad(ConfigAd)
    }

    fun onDestroy() {
        nativeCustom1 = null
        nativeCustom2 = null
        nativeCustom3 = null
        nativeCustom = null
        manage = null
    }

    companion object {
        private var ConfigAd: Config_ad? = null

        private var manage: NativeUtils_Home? = null
        val instance: NativeUtils_Home?
            get() {
                if (manage == null) {
                    synchronized(NativeUtils_Home::class.java) {
                        if (manage == null) {
                            ConfigAd = FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.HOME_NATIVE)
                            manage = NativeUtils_Home()
                            manage?.init()
                        }
                    }
                }
                return manage
            }
    }
}