package com.slideshow.maker.features.intro

import android.annotation.SuppressLint
import android.app.Activity
import android.os.SystemClock
import android.view.View
import androidx.lifecycle.LifecycleOwner
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.nativead.NativeAd
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.library.ads.code.admanager.AdData
import com.library.ads.code.admanager.AdLoad_NativeCallback
import com.library.ads.code.admanager.NativeAdManager
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData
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
                    BannerAdManager_preloadLiveData.showPreload(
                        requireActivity(),
                        getString(R.string.key_ads_banner_onboard_1),
                        AdSize.MEDIUM_RECTANGLE,
                        binding.bannerAds,true
                    )

                    // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                } else {
                    binding.bannerAds.visibility = View.GONE
                }
            }

            1 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn) {
                    BannerAdManager_preloadLiveData.showPreload(
                        requireActivity(),
                        getString(R.string.key_ads_banner_onboard_2),
                        AdSize.MEDIUM_RECTANGLE,
                        binding.bannerAds,true
                    )


                } else {
                    binding.bannerAds.visibility = View.GONE
                }
            }

            2 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn) {
                    BannerAdManager_preloadLiveData.showPreload(
                        requireActivity(),
                        getString(R.string.key_ads_banner_onboard_3),
                        AdSize.MEDIUM_RECTANGLE,
                        binding.bannerAds,true
                    )
                } else {
                    binding.bannerAds.visibility = View.GONE
                }
            }

            3 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_4).isOn) {
                    BannerAdManager_preloadLiveData.showPreload(
                        requireActivity(),
                        getString(R.string.key_ads_banner_onboard_4),
                        AdSize.MEDIUM_RECTANGLE,
                        binding.bannerAds,true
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
                    BannerAdManager_preloadLiveData.showPreload(
                        requireActivity(),
                        getString(R.string.key_ads_banner_onboard_1),
                        AdSize.MEDIUM_RECTANGLE,
                        binding.bannerAds,true
                    )

                    // Ensure that it doesn't have a parent before adding it to the new ViewGroup
                } else {
                    binding.bannerAds.visibility = View.GONE
                }

            }

            1 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_2).isOn) {
                    BannerAdManager_preloadLiveData.showPreload(
                        requireActivity(),
                        getString(R.string.key_ads_banner_onboard_2),
                        AdSize.MEDIUM_RECTANGLE,
                        binding.bannerAds,true
                    )


                } else {
                    binding.bannerAds.visibility = View.GONE
                }
            }

            2 -> {
                if (FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_ONBOARDING_3).isOn) {
                    BannerAdManager_preloadLiveData.showPreload(
                        requireActivity(),
                        getString(R.string.key_ads_banner_onboard_3),
                        AdSize.MEDIUM_RECTANGLE,
                        binding.bannerAds,true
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