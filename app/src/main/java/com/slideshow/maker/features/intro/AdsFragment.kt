package com.slideshow.maker.features.intro

import android.annotation.SuppressLint
import android.os.SystemClock
import android.view.View
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.nativead.NativeAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_livedata_reloadImprove.NativeAdManager_preloadLiveData
import com.slideshow.maker.analyze.AnalyticsHelper
import com.slideshow.maker.base.BaseFragment
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.remotev2.Config_ad
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.FragmentAdsBinding
import kotlin.math.log

class AdsFragment : BaseFragment<FragmentAdsBinding, NoneViewModel>() {
    private var position: Int = 0
    private var isInitAds = false
    private var adRequestTime: Long = 0
    private var adDisplayStartTime: Long = 0
    private lateinit var analyticsHelper: AnalyticsHelper
    override fun initView() {

    }

    @SuppressLint("SuspiciousIndentation")
    override fun initData() {
        analyticsHelper = AnalyticsHelper.getInstance(getActivity())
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
//                    analyticsHelper.logAdRequested(getString(R.string.key_ads_native_onboard_1_1), "native")
                    NativeAdManager_preloadLiveData.showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
                        adconfig.layoutTemplate,
                        nativeAdProperties,
                        getString(R.string.key_ads_native_onboard_1_1),
                        object : AdLoad_NativeCallback {

                            override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                                analyticsHelper.logAdClick(logImpression)

                            }

                            override fun onAdFailedToLoad(
                                adId: String,
                                adError: LoadAdError,
                                logAdLoadFailure: AdData.LogAdLoadFailure
                            ) {analyticsHelper.logAdLoadFailure(logAdLoadFailure)
                            }

                            override fun onAdImpression(
                                adId: String,
                                logImpression: AdData.LogAdImpression
                            ) {
                                analyticsHelper.logAdImpression(logImpression)

                            }

                            override fun onAdLoaded(
                                adId: String,
                                responseInfo: ResponseInfo,
                                logSuccess: AdData.LogAdLoaded
                            ) {
                                val loadTime: Long = SystemClock.elapsedRealtime() - adRequestTime
                                analyticsHelper.logAdLoaded(logSuccess)

//                                analyticsHelper.logAdLoaded(adId,"Native",loadTime,true)

                            }

                            override fun onPaidEvent(
                                adValue: AdValue,
                                adUnitId: String,
                                ad: NativeAd,
                                logPaid: AdData.LogAdRevenue,
                                logBiddingAuction: AdData.LogBiddingAuction
                            ) {            analyticsHelper.logAdRevenue(logPaid)

                            }

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                analyticsHelper.logAdRequested(logger)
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
                                analyticsHelper.logAdClick(logImpression)

                            }

                            override fun onAdFailedToLoad(
                                adId: String,
                                adError: LoadAdError,
                                logAdLoadFailure: AdData.LogAdLoadFailure
                            ) {
                                analyticsHelper.logAdLoadFailure(logAdLoadFailure)
                            }

                            override fun onAdImpression(
                                adId: String,
                                logImpression: AdData.LogAdImpression
                            ) {
                                analyticsHelper.logAdImpression(logImpression)

                            }

                            override fun onAdLoaded(
                                adId: String,
                                responseInfo: ResponseInfo,
                                logSuccess: AdData.LogAdLoaded
                            ) {
                                val loadTime: Long = SystemClock.elapsedRealtime() - adRequestTime
                                analyticsHelper.logAdLoaded(logSuccess)

//                                analyticsHelper.logAdLoaded(adId,"Native",loadTime,true)

                            }

                            override fun onPaidEvent(
                                adValue: AdValue,
                                adUnitId: String,
                                ad: NativeAd,
                                logPaid: AdData.LogAdRevenue,
                                logBiddingAuction: AdData.LogBiddingAuction
                            ) {
                                analyticsHelper.logAdRevenue(logPaid)

                            }

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                analyticsHelper.logAdRequested(logger)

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
                                analyticsHelper.logAdClick(logImpression)

                            }

                            override fun onAdFailedToLoad(
                                adId: String,
                                adError: LoadAdError,
                                logAdLoadFailure: AdData.LogAdLoadFailure
                            ) {
                                analyticsHelper.logAdLoadFailure(logAdLoadFailure)
                            }

                            override fun onAdImpression(
                                adId: String,
                                logImpression: AdData.LogAdImpression
                            ) {
                                analyticsHelper.logAdImpression(logImpression)

                            }

                            override fun onAdLoaded(
                                adId: String,
                                responseInfo: ResponseInfo,
                                logSuccess: AdData.LogAdLoaded
                            ) {
                                val loadTime: Long = SystemClock.elapsedRealtime() - adRequestTime
                                analyticsHelper.logAdLoaded(logSuccess)

//                                analyticsHelper.logAdLoaded(adId,"Native",loadTime,true)

                            }

                            override fun onPaidEvent(
                                adValue: AdValue,
                                adUnitId: String,
                                ad: NativeAd,
                                logPaid: AdData.LogAdRevenue,
                                logBiddingAuction: AdData.LogBiddingAuction
                            ) {
                                analyticsHelper.logAdRevenue(logPaid)

                            }

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                analyticsHelper.logAdRequested(logger)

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
//                    analyticsHelper.logAdRequested(getString(R.string.key_ads_native_onboard_4_1), "native")
                    NativeAdManager_preloadLiveData.showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
                        adconfig.layoutTemplate,
                        nativeAdProperties,
                        getString(R.string.key_ads_native_onboard_4_1),
                        object : AdLoad_NativeCallback {







                            override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {
                                analyticsHelper.logAdClick(logImpression)

                            }

                            override fun onAdFailedToLoad(
                                adId: String,
                                adError: LoadAdError,
                                logAdLoadFailure: AdData.LogAdLoadFailure
                            ) {
                                analyticsHelper.logAdLoadFailure(logAdLoadFailure)
                            }

                            override fun onAdImpression(
                                adId: String,
                                logImpression: AdData.LogAdImpression
                            ) {
                                analyticsHelper.logAdImpression(logImpression)

                            }

                            override fun onAdLoaded(
                                adId: String,
                                responseInfo: ResponseInfo,
                                logSuccess: AdData.LogAdLoaded
                            ) {
                                val loadTime: Long = SystemClock.elapsedRealtime() - adRequestTime
                                analyticsHelper.logAdLoaded(logSuccess)
//                                analyticsHelper.logAdLoaded(adId,"Native",loadTime,true)
                            }

                            override fun onPaidEvent(
                                adValue: AdValue,
                                adUnitId: String,
                                ad: NativeAd,
                                logPaid: AdData.LogAdRevenue,
                                logBiddingAuction: AdData.LogBiddingAuction
                            ) {
                                analyticsHelper.logAdRevenue(logPaid)

                            }

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                analyticsHelper.logAdRequested(logger)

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
                                analyticsHelper.logAdClick(logImpression)
                            }

                            override fun onAdFailedToLoad(
                                adId: String,
                                adError: LoadAdError,
                                logAdLoadFailure: AdData.LogAdLoadFailure
                            ) {
                                analyticsHelper.logAdLoadFailure(logAdLoadFailure)
                            }

                            override fun onAdImpression(
                                adId: String,
                                logImpression: AdData.LogAdImpression
                            ) {
                                analyticsHelper.logAdImpression(logImpression)

                            }

                            override fun onAdLoaded(
                                adId: String,
                                responseInfo: ResponseInfo,
                                logSuccess: AdData.LogAdLoaded
                            ) {
                                analyticsHelper.logAdLoaded(logSuccess)
                            }

                            override fun onPaidEvent(
                                adValue: AdValue,
                                adUnitId: String,
                                ad: NativeAd,
                                logPaid: AdData.LogAdRevenue,
                                logBiddingAuction: AdData.LogBiddingAuction
                            ) { analyticsHelper.logAdRevenue(logPaid)

                            }

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                            analyticsHelper.logAdRequested(logger)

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
                                analyticsHelper.logAdClick(logImpression)
                            }

                            override fun onAdFailedToLoad(
                                adId: String,
                                adError: LoadAdError,
                                logAdLoadFailure: AdData.LogAdLoadFailure
                            ) {
                                analyticsHelper.logAdLoadFailure(logAdLoadFailure)
                            }

                            override fun onAdImpression(
                                adId: String,
                                logImpression: AdData.LogAdImpression
                            ) {
                                analyticsHelper.logAdImpression(logImpression)

                            }

                            override fun onAdLoaded(
                                adId: String,
                                responseInfo: ResponseInfo,
                                logSuccess: AdData.LogAdLoaded
                            ) {
                                analyticsHelper.logAdLoaded(logSuccess)
                            }

                            override fun onPaidEvent(
                                adValue: AdValue,
                                adUnitId: String,
                                ad: NativeAd,
                                logPaid: AdData.LogAdRevenue,
                                logBiddingAuction: AdData.LogBiddingAuction
                            ) {
                                analyticsHelper.logAdRevenue(logPaid)
                            }

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                analyticsHelper.logAdRequested(logger)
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
                                analyticsHelper.logAdClick(logImpression)
                            }

                            override fun onAdFailedToLoad(
                                adId: String,
                                adError: LoadAdError,
                                logAdLoadFailure: AdData.LogAdLoadFailure
                            ) { analyticsHelper.logAdLoadFailure(logAdLoadFailure)

                            }

                            override fun onAdImpression(
                                adId: String,
                                logImpression: AdData.LogAdImpression
                            ) {
                                analyticsHelper.logAdImpression(logImpression)

                            }

                            override fun onAdLoaded(
                                adId: String,
                                responseInfo: ResponseInfo,
                                logSuccess: AdData.LogAdLoaded
                            ) {
                            analyticsHelper.logAdLoaded(logSuccess)
                            }

                            override fun onPaidEvent(
                                adValue: AdValue,
                                adUnitId: String,
                                ad: NativeAd,
                                logPaid: AdData.LogAdRevenue,
                                logBiddingAuction: AdData.LogBiddingAuction
                            ) {
            analyticsHelper.logAdRevenue(logPaid)
                            }

                            override fun onRequest(
                                adUnitId: String,
                                logger: AdData.LogAdRequested
                            ) {
                                analyticsHelper.logAdRequested(logger)
                            }
                        }
                    )
                } else {
                    binding.bannerAds.visibility = View.GONE
                }
            }
        }
    }

    companion object {
        fun newInstance(position: Int): AdsFragment {
            val fragment = AdsFragment()
            fragment.position = position
            return fragment;
        }
    }
}