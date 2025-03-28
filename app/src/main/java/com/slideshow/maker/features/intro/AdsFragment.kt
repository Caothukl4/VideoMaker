package com.slideshow.maker.features.intro

import android.annotation.SuppressLint
import android.os.SystemClock
import android.view.View
import androidx.lifecycle.LifecycleOwner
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
import com.slideshow.maker.base.BaseFragment
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.remotev2.Config_ad
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.FragmentAdsBinding

class AdsFragment : BaseFragment<FragmentAdsBinding, NoneViewModel>() {
    private var position: Int = 0
    private var isInitAds = false
    private var adRequestTime: Long = 0
    private var adDisplayStartTime: Long = 0
    private var currentScreen="IntroScreen"
    override fun initView() {

    }

    @SuppressLint("SuspiciousIndentation")
    override fun initData() {
        when (position) {
            0 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1).isOn) {
                    val adconfig: Config_ad =
                        FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1)

                    val nativeAdProperties =
                        NativeAdManager.NativeAdProperties(
                            adconfig.ctaColor,
                            adconfig.backGroundColor,
                            adconfig.textContentColor,
                            adconfig.textCTAColor
                        )
                    adRequestTime = SystemClock.elapsedRealtime();
                    NativeAdManager_preloadLiveData.showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
                        adconfig.layoutTemplate,
                        nativeAdProperties,
                        getString(R.string.key_ads_native_onboard_1_1),
                        object : AdLoad_NativeCallback {

                            override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                                VideoMakerApp.getUserSegmentationManager()
                                    .trackAdInteraction("click")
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

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)

                            }
                        }
                    )

                    // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                } else {
                    binding.bannerAds.visibility = View.GONE
                }
            }

            1 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn) {
                    val adconfig: Config_ad =
                        FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2)

                    val nativeAdProperties =
                        NativeAdManager.NativeAdProperties(
                            adconfig.ctaColor,
                            adconfig.backGroundColor,
                            adconfig.textContentColor,
                            adconfig.textCTAColor
                        )

                    val adUnitIdsNative2: MutableList<String> = ArrayList()
                    adRequestTime = SystemClock.elapsedRealtime();
//                    analyticsHelper.logAdRequested(getString(R.string.key_ads_native_onboard_2_1), "native")

                    NativeAdManager_preloadLiveData.showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
                        adconfig.layoutTemplate,
                        nativeAdProperties,
                        getString(R.string.key_ads_native_onboard_2_1),
                        object : AdLoad_NativeCallback {
                            override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                                VideoMakerApp.getRoasManager().addAdClick("native")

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

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)


                            }
                        }
                    )


                } else {
                    binding.bannerAds.visibility = View.GONE
                }
            }

            2 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn) {
                    val adconfig: Config_ad =
                        FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3)

                    val nativeAdProperties =
                        NativeAdManager.NativeAdProperties(
                            adconfig.ctaColor,
                            adconfig.backGroundColor,
                            adconfig.textContentColor,
                            adconfig.textCTAColor
                        )

                    val adUnitIdsNative3: MutableList<String> = ArrayList()
                    adRequestTime = SystemClock.elapsedRealtime();
//                    analyticsHelper.logAdRequested(getString(R.string.key_ads_native_onboard_3_1), "native")
                    NativeAdManager_preloadLiveData.showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
                        adconfig.layoutTemplate,
                        nativeAdProperties,
                        getString(R.string.key_ads_native_onboard_3_1),
                        object : AdLoad_NativeCallback {




                            override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                                VideoMakerApp.getRoasManager().addAdClick("native")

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

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)


                            }
                        }
                    )
                } else {
                    binding.bannerAds.visibility = View.GONE
                }
            }

            3 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_4).isOn) {
                    val adconfig: Config_ad =
                        FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_4)

                    val nativeAdProperties =
                        NativeAdManager.NativeAdProperties(
                            adconfig.ctaColor,
                            adconfig.backGroundColor,
                            adconfig.textContentColor,
                            adconfig.textCTAColor
                        )

                    val adUnitIdsNative3: MutableList<String> = ArrayList()

                    adRequestTime = SystemClock.elapsedRealtime();
                    NativeAdManager_preloadLiveData.showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
                        adconfig.layoutTemplate,
                        nativeAdProperties,
                        getString(R.string.key_ads_native_onboard_4_1),
                        object : AdLoad_NativeCallback {


                            override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                                VideoMakerApp.getRoasManager().addAdClick("native")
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

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)

                            }
                        }
                    )
                } else {
                    binding.bannerAds.visibility = View.GONE
                }
            }

        }
    }

    fun loadAds() {
        if (isInitAds) {
            setAdsListener(position)
        }
        isInitAds = true
    }

    override fun onPause(owner: LifecycleOwner) {
        super.onPause(owner)
        VideoMakerApp.getRoasManager().sendSessionReport()
    }
    private fun setAdsListener(position: Int) {
        binding.bannerAds.removeAllViews()

        binding.loadingad.visibility = View.VISIBLE


        when (position) {
            0 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1).isOn) {
                    val adconfig: Config_ad =
                        FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_1)

                    val nativeAdProperties =
                        NativeAdManager.NativeAdProperties(
                            adconfig.ctaColor,
                            adconfig.backGroundColor,
                            adconfig.textContentColor,
                            adconfig.textCTAColor
                        )



                    NativeAdManager_preloadLiveData.showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
                        adconfig.layoutTemplate,
                        nativeAdProperties,
                        getString(R.string.key_ads_native_onboard_1_1),
                        object : AdLoad_NativeCallback {





                            override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                                VideoMakerApp.getRoasManager().addAdClick("native")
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

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)


                            }
                        }
                    )

                    // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                } else {
                    binding.bannerAds.visibility = View.GONE
                }

            }

            1 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn) {
                    val adconfig: Config_ad =
                        FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2)

                    val nativeAdProperties =
                        NativeAdManager.NativeAdProperties(
                            adconfig.ctaColor,
                            adconfig.backGroundColor,
                            adconfig.textContentColor,
                            adconfig.textCTAColor
                        )

                    NativeAdManager_preloadLiveData.showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
                        adconfig.layoutTemplate,
                        nativeAdProperties,
                        getString(R.string.key_ads_native_onboard_2_1),
                        object : AdLoad_NativeCallback {


                            override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                                VideoMakerApp.getRoasManager().addAdClick("native")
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

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)

                            }
                        }
                    )


                } else {
                    binding.bannerAds.visibility = View.GONE
                }
            }

            2 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn) {
                    val adconfig: Config_ad =
                        FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3)

                    val nativeAdProperties =
                        NativeAdManager.NativeAdProperties(
                            adconfig.ctaColor,
                            adconfig.backGroundColor,
                            adconfig.textContentColor,
                            adconfig.textCTAColor
                        )

                    NativeAdManager_preloadLiveData.showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
                        adconfig.layoutTemplate,
                        nativeAdProperties,
                        getString(R.string.key_ads_native_onboard_3_1),
                        object : AdLoad_NativeCallback {


                            override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click")
                                VideoMakerApp.getRoasManager().addAdClick("native")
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

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                VideoMakerApp.getAdEventTracker().logAdRequested(logger.adUnitId,"native",logger.adType,currentScreen)

                            }
                        }
                    )
                } else {
                    binding.bannerAds.visibility = View.GONE
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        VideoMakerApp.getRoasManager().sendSessionReport()
    }
    companion object {
        fun newInstance(position: Int): AdsFragment {
            val fragment = AdsFragment()
            fragment.position = position
            return fragment;
        }
    }
}