package com.slideshow.maker.features.intro

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.nativead.NativeAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.findKeyConfig
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager.NativeAdManager.showPreloadedAd
import com.slideshow.maker.base.BaseFragment
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.remotev2.Config_ad
import com.slideshow.maker.utils.ThreadUtils
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.FragmentAdsBinding

class AdsFragment : BaseFragment<FragmentAdsBinding, NoneViewModel>() {
    private var position: Int = 0
    private var isInitAds = false

    override fun initView() {

    }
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

                        val adUnitIdsNative: MutableList<String> = ArrayList()
                            if (findKeyConfig(getString(R.string.key_ads_native_onboard_1_1))) {
                                adUnitIdsNative.add(getString(R.string.key_ads_native_onboard_1_1))
                            }
                            if (findKeyConfig(getString(R.string.key_ads_native_onboard_1_2))) {
                                adUnitIdsNative.add(getString(R.string.key_ads_native_onboard_1_2))
                            }
                            if (findKeyConfig(getString(R.string.key_ads_native_onboard_1_3))) {
                                adUnitIdsNative.add(getString(R.string.key_ads_native_onboard_1_3))
                            }

                            showPreloadedAd(
                                requireContext(),
                                binding.bannerAds,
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
                        if (findKeyConfig(getString(R.string.key_ads_native_onboard_2_1))) {
                            adUnitIdsNative2.add(getString(R.string.key_ads_native_onboard_2_1))
                        }
                        if (findKeyConfig(getString(R.string.key_ads_native_onboard_2_2))) {
                            adUnitIdsNative2.add(getString(R.string.key_ads_native_onboard_2_2))
                        }
                        if (findKeyConfig(getString(R.string.key_ads_native_onboard_2_3))) {
                            adUnitIdsNative2.add(getString(R.string.key_ads_native_onboard_2_3))
                        }

                        showPreloadedAd(
                            requireContext(),
                            binding.bannerAds,
                            adconfig.layoutTemplate,
                            nativeAdProperties,
                            adUnitIdsNative2, object : AdLoad_NativeCallback {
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
                        if (findKeyConfig(getString(R.string.key_ads_native_onboard_3_1))) {
                            adUnitIdsNative3.add(getString(R.string.key_ads_native_onboard_3_1))
                        }
                        if (findKeyConfig(getString(R.string.key_ads_native_onboard_3_2))) {
                            adUnitIdsNative3.add(getString(R.string.key_ads_native_onboard_3_2))
                        }
                        if (findKeyConfig(getString(R.string.key_ads_native_onboard_3_3))) {
                            adUnitIdsNative3.add(getString(R.string.key_ads_native_onboard_3_3))
                        }

                        showPreloadedAd(
                            requireContext(),
                            binding.bannerAds,
                            adconfig.layoutTemplate,
                            nativeAdProperties,
                            adUnitIdsNative3, object : AdLoad_NativeCallback {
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

                    val adUnitIdsNative: MutableList<String> = ArrayList()
                    if (findKeyConfig(getString(R.string.key_ads_native_onboard_1_1))) {
                        adUnitIdsNative.add(getString(R.string.key_ads_native_onboard_1_1))
                    }
                    if (findKeyConfig(getString(R.string.key_ads_native_onboard_1_2))) {
                        adUnitIdsNative.add(getString(R.string.key_ads_native_onboard_1_2))
                    }
                    if (findKeyConfig(getString(R.string.key_ads_native_onboard_1_3))) {
                        adUnitIdsNative.add(getString(R.string.key_ads_native_onboard_1_3))
                    }

                    showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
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
                    if (findKeyConfig(getString(R.string.key_ads_native_onboard_2_1))) {
                        adUnitIdsNative2.add(getString(R.string.key_ads_native_onboard_2_1))
                    }
                    if (findKeyConfig(getString(R.string.key_ads_native_onboard_2_2))) {
                        adUnitIdsNative2.add(getString(R.string.key_ads_native_onboard_2_2))
                    }
                    if (findKeyConfig(getString(R.string.key_ads_native_onboard_2_3))) {
                        adUnitIdsNative2.add(getString(R.string.key_ads_native_onboard_2_3))
                    }

                    showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
                        adconfig.layoutTemplate,
                        nativeAdProperties,
                        adUnitIdsNative2, object : AdLoad_NativeCallback {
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
                    if (findKeyConfig(getString(R.string.key_ads_native_onboard_3_1))) {
                        adUnitIdsNative3.add(getString(R.string.key_ads_native_onboard_3_1))
                    }
                    if (findKeyConfig(getString(R.string.key_ads_native_onboard_3_2))) {
                        adUnitIdsNative3.add(getString(R.string.key_ads_native_onboard_3_2))
                    }
                    if (findKeyConfig(getString(R.string.key_ads_native_onboard_3_3))) {
                        adUnitIdsNative3.add(getString(R.string.key_ads_native_onboard_3_3))
                    }

                    showPreloadedAd(
                        requireContext(),
                        binding.bannerAds,
                        adconfig.layoutTemplate,
                        nativeAdProperties,
                        adUnitIdsNative3, object : AdLoad_NativeCallback {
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