package com.slideshow.maker.features.intro

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.slideshow.maker.ads.natip.NativeSmallViewLight
import com.slideshow.maker.ads.nativev2.AdsNativeListener
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadOnBoarding1
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadOnBoarding2
import com.slideshow.maker.ads.nativev2.NativeUtils_PreloadOnBoarding3
import com.slideshow.maker.base.BaseFragment
import com.slideshow.maker.base.viewmodel.NoneViewModel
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
                        val nativeView = NativeUtils_PreloadOnBoarding1.instance?.nativeCustom1
                            ?: NativeUtils_PreloadOnBoarding1.instance?.nativeCustom2
                            ?: NativeUtils_PreloadOnBoarding1.instance?.nativeCustom3?:
                        null

                        if (nativeView == null) {

                            binding.bannerAds.visibility = View.GONE
                            return
                        }
                        if (nativeView.parent != null) {
                            (nativeView.parent as? ViewGroup)?.removeView(nativeView)
                        }
                        binding.bannerAds.removeAllViews()
                        binding.bannerAds.addView(nativeView)
                        // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                    } else {
                        binding.bannerAds.visibility = View.GONE
                    }
                }

                1 -> {
                    if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn) {
                        val nativeView = NativeUtils_PreloadOnBoarding2.instance?.nativeCustom1
                            ?: NativeUtils_PreloadOnBoarding2.instance?.nativeCustom2
                            ?: NativeUtils_PreloadOnBoarding2.instance?.nativeCustom3?:
                            null

                        if (nativeView == null) {
                            binding.bannerAds.visibility = View.GONE
                            return
                        }
                        if (nativeView.parent != null) {
                            (nativeView.parent as? ViewGroup)?.removeView(nativeView)
                        }
                        binding.bannerAds.removeAllViews()
                        binding.bannerAds.addView(nativeView)                    } else {
                        binding.bannerAds.visibility = View.GONE
                    }
                }

                2 -> {
                    if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn) {
                        val nativeView = NativeUtils_PreloadOnBoarding3.instance?.nativeCustom1
                            ?: NativeUtils_PreloadOnBoarding3.instance?.nativeCustom2
                            ?: NativeUtils_PreloadOnBoarding3.instance?.nativeCustom3?:
                        null

                        if (nativeView == null) {
                            binding.bannerAds.visibility = View.GONE
                            return
                        }
                        if (nativeView.parent != null) {
                            (nativeView.parent as? ViewGroup)?.removeView(nativeView)
                        }
                        binding.bannerAds.removeAllViews()
                        binding.bannerAds.addView(nativeView)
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

                NativeUtils_PreloadOnBoarding1.instance?.loadAdsCustomNativeNshow(getString(R.string.key_ads_native_onboard_1_1),
                    getString(R.string.key_ads_native_onboard_1_2),
                    getString(R.string.key_ads_native_onboard_1_3),object :
                    AdsNativeListener {


                        override fun onLoaded(
                            isLoaded: Boolean,
                            nativeCustom: NativeSmallViewLight?
                        ) {
                            if (isLoaded) {

                                if (nativeCustom != null) {
                                    if (nativeCustom.parent != null) {
                                        (nativeCustom.parent as? ViewGroup)?.removeView(nativeCustom)
                                    }
                                    binding.bannerAds.removeAllViews()
                                    binding.bannerAds.addView(nativeCustom)
                                    // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                                }
                            }   else{
                                if (nativeCustom != null) {
                                    if (nativeCustom.parent != null) {
                                        (nativeCustom.parent as? ViewGroup)?.removeView(nativeCustom)
                                    }
                                    binding.bannerAds.removeAllViews()
                                    // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                                }
                                binding.bannerAds.visibility = View.GONE
                            }
                            binding.loadingad.visibility = View.GONE

                        }

                        override fun onClick() {

                    }

                })
            }

            1 -> {
                NativeUtils_PreloadOnBoarding2.instance?.loadAdsCustomNativeNshow(
                    getString(R.string.key_ads_native_onboard_2_1),
                    getString(R.string.key_ads_native_onboard_2_2),
                    getString(R.string.key_ads_native_onboard_2_3),object :
                        AdsNativeListener {


                        override fun onLoaded(
                            isLoaded: Boolean,
                            nativeCustom: NativeSmallViewLight?
                        ) {
                            if (isLoaded) {
                                if (nativeCustom != null) {
                                    if (nativeCustom.parent != null) {
                                        (nativeCustom.parent as? ViewGroup)?.removeView(nativeCustom)
                                    }
                                    binding.bannerAds.removeAllViews()
                                    binding.bannerAds.addView(nativeCustom)
                                    // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                                }
                            }   else{
                                if (nativeCustom != null) {
                                    if (nativeCustom.parent != null) {
                                        (nativeCustom.parent as? ViewGroup)?.removeView(nativeCustom)
                                    }
                                }
                                binding.bannerAds.removeAllViews()
                                binding.bannerAds.visibility = View.GONE
                            }
                            binding.loadingad.visibility = View.GONE

                        }

                        override fun onClick() {

                        }

                    })
            }

            2 -> {
                NativeUtils_PreloadOnBoarding3.instance?.loadAdsCustomNativeNshow(
                    getString(R.string.key_ads_native_onboard_3_1),
                    getString(R.string.key_ads_native_onboard_3_2),
                    getString(R.string.key_ads_native_onboard_3_3),object :
                        AdsNativeListener {
                        override fun onLoaded(
                            isLoaded: Boolean,
                            nativeCustom: NativeSmallViewLight?
                        ) {
                            if (isLoaded) {
                                if (nativeCustom != null) {
                                    if (nativeCustom.parent != null) {
                                        (nativeCustom.parent as? ViewGroup)?.removeView(nativeCustom)
                                    }
                                    binding.bannerAds.removeAllViews()
                                    binding.bannerAds.addView(nativeCustom)
                                    // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                                }
                            }   else{
                                if (nativeCustom != null) {
                                    if (nativeCustom.parent != null) {
                                        (nativeCustom.parent as? ViewGroup)?.removeView(nativeCustom)
                                    }
                                    binding.bannerAds.removeAllViews()
                                    // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                                }
                                binding.bannerAds.visibility = View.GONE
                            }
                            binding.loadingad.visibility = View.GONE

                        }

                        override fun onClick() {

                        }

                    })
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