package com.slideshow.maker.features.intro

import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.ViewGroup
import com.slideshow.maker.ads.AdsAppListener
import com.slideshow.maker.base.BaseFragment
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.remote.FbRemoteConfig
import com.slideshow.maker.utils.ThreadUtils
import com.triple.photo.video.maker.databinding.FragmentAdsBinding

class AdsFragment : BaseFragment<FragmentAdsBinding, NoneViewModel>() {
    private var position: Int = 0
    private var isInitAds = false

    override fun initView() {

    }

    override fun initData() {
        ThreadUtils.runOnMainThread {
            binding.bannerAds.removeAllViews()
            when (position) {
                0 -> {
                    if (FbRemoteConfig.remoteConfig.isNativeOnboarding1) {
                        binding.bannerAds.addView(AdsIntroUtils.instance?.bannerNativeSmallViewOne)
                    } else {
                        binding.bannerAds.visibility = View.GONE
                    }
                }

                1 -> {
                    if (FbRemoteConfig.remoteConfig.isNativeOnboarding2) {
                        binding.bannerAds.addView(AdsIntroUtils.instance?.bannerNativeSmallViewTwo)
                    } else {
                        binding.bannerAds.visibility = View.GONE
                    }
                }

                2 -> {
                    if (FbRemoteConfig.remoteConfig.isNativeOnboarding3) {
                        binding.bannerAds.addView(AdsIntroUtils.instance?.bannerNativeSmallViewThree)
                    } else {
                        binding.bannerAds.visibility = View.GONE
                    }
                }
            }
        }
    }

    fun loadAds() {
        if (isInitAds) {
//            AdsIntroUtils.instance?.loadWithPos(position)
            setAdsListener(position)
        }
        isInitAds = true
    }

    private fun setAdsListener(position: Int) {
        Handler(Looper.getMainLooper()).postDelayed({

            when (position) {
                0 -> {
                    AdsIntroUtils.instance?.bannerNativeSmallViewOne?.let { view ->
                        val parentNative = view as? ViewGroup
                        parentNative?.removeView(view) // Remove it from its current parent
                        binding.bannerAds.removeAllViews()
                        // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                        binding.bannerAds.addView(view)

                    }
//                AdsIntroUtils.instance?.bannerNativeSmallViewOne?.setAdListener(object :
//                    AdsAppListener {
//                    override fun onLoaded(isLoaded: Boolean) {
//                        if (isLoaded) {
//                            if (AdsIntroUtils.instance?.bannerNativeSmallViewOne != null) {
//
//                            }
//                        }
//
//                    }

//                    override fun onClick() {
//
//                    }

//                })
                }

                1 -> {
                    AdsIntroUtils.instance?.bannerNativeSmallViewTwo?.setAdListener(object :
                        AdsAppListener {
                        override fun onLoaded(isLoaded: Boolean) {
                            if (isLoaded) {
                                if (AdsIntroUtils.instance?.bannerNativeSmallViewTwo != null) {
                                    AdsIntroUtils.instance?.bannerNativeSmallViewTwo?.let { view ->
                                        val parentNative = view as? ViewGroup
                                        parentNative?.removeView(view) // Remove it from its current parent
                                        binding.bannerAds.removeAllViews()
                                        // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                                        binding.bannerAds.addView(view)

                                    }
                                }
                            }

                        }

                        override fun onClick() {

                        }

                    })
                }

                2 -> {
                    AdsIntroUtils.instance?.bannerNativeSmallViewThree?.setAdListener(object :
                        AdsAppListener {
                        override fun onLoaded(isLoaded: Boolean) {

                            if (isLoaded) {
                                if (AdsIntroUtils.instance?.bannerNativeSmallViewThree != null) {
                                    AdsIntroUtils.instance?.bannerNativeSmallViewThree?.let { view ->
                                        val parentNative = view as? ViewGroup
                                        parentNative?.removeView(view) // Remove it from its current parent
                                        binding.bannerAds.removeAllViews()
                                        // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                                        binding.bannerAds.addView(view)

                                    }
                                }
                            }
                        }

                        override fun onClick() {

                        }

                    })
                }
            }
        },3000L)
    }

    companion object {
        fun newInstance(position: Int): AdsFragment {
            val fragment = AdsFragment()
            fragment.position = position
            return fragment;
        }
    }
}