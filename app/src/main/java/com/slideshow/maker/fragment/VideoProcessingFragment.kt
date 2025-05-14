package com.slideshow.maker.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.nativead.NativeAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.remotev2.Config_ad
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.FragmentVideoProcessingBinding

class VideoProcessingFragment : Fragment() {
    private var currentScreen="VideoProcessingScreen"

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




            NativeAdManager_preloadLiveData.showPreloadedAd(
                requireActivity(),
                binding.bannerAdsProcess,
                adconfig.layoutTemplate,
                nativeAdProperties,
                getString(R.string.AM_Popup_Saving_Process_native), object : AdLoad_NativeCallback {
                    override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                        VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                        VideoMakerApp.getRoasManager().addAdClick("native")
                    }

                    override fun onAdFailedToLoad(
                        adId: String,
                        adError: LoadAdError,
                        logAdLoadFailure: AdData.LogAdLoadFailure
                    ) {

                    }

                    override fun onAdImpression(
                        adId: String,
                        logImpression: AdData.LogAdImpression
                    ) {
                        VideoMakerApp.getRoasManager().addAdImpression("native")
                        VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression")
                    }

                    override fun onAdLoaded(
                        adId: String,
                        responseInfo: ResponseInfo,
                        logSuccess: AdData.LogAdLoaded
                    ) {
                    }

                    override fun onPaidEvent(
                        adValue: AdValue,
                        adUnitId: String,
                        ad: NativeAd,
                        logPaid: AdData.LogAdRevenue,
                        logBiddingAuction: AdData.LogBiddingAuction
                    ) {
                        VideoMakerApp.getRoasManager()
                            .addAdRevenue("native", logPaid.revenue)

                    }

                    override fun onRequest(adUnitId: String, logger: AdData.LogAdRequested) {
                    }
                }
            )

        } else {
            binding.bannerAdsProcess.visibility = View.GONE
        }
        return binding.root
    }

    override fun onPause() {
        super.onPause()
        VideoMakerApp.getRoasManager().sendSessionReport();
    }
}