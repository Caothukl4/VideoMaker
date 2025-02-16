package com.slideshow.maker.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.nativead.NativeAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.findKeyConfig
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager.NativeAdManager.loadAdNative
import com.library.ads.code.admanager.NativeAdManager.showPreloadedAd
import com.slideshow.maker.remotev2.Config_ad
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.FragmentVideoProcessingBinding

class VideoProcessingFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentVideoProcessingBinding.inflate(inflater, container, false)
        if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.SAVING_PROCESS_NATIVE).isOn) {
            val adconfig: Config_ad =
                FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.SAVING_PROCESS_NATIVE)

            val nativeAdProperties =
                NativeAdManager.NativeAdProperties(
                    adconfig.ctaColor,
                    adconfig.backGroundColor,
                    adconfig.textContentColor,
                    adconfig.textCTAColor
                )

            val adUnitIdsNative: MutableList<String> = ArrayList()
            if (findKeyConfig(getString(R.string.AM_Popup_Saving_Process_native))) {
                adUnitIdsNative.add(getString(R.string.AM_Popup_Saving_Process_native))
            }


            loadAdNative(
                requireContext(),
                binding.bannerAdsProcess,
                adconfig.layoutTemplate,
                nativeAdProperties,
                adUnitIdsNative, object : AdLoad_NativeCallback {
                    override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    }

                    override fun onAdLoaded() {
                    }

                    override fun onPaidEvent(
                        adValue: AdValue,
                        s: String,
                        nativeAd: NativeAd
                    ) {
                    }
                }
            )

        } else {
            binding.bannerAdsProcess.visibility = View.GONE
        }
        return binding.root
    }
}