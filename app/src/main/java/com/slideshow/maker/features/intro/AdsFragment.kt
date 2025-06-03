package com.slideshow.maker.features.intro

import android.annotation.SuppressLint
import android.view.View
import androidx.lifecycle.LifecycleOwner
import com.google.android.gms.ads.AdSize
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.library.ads.code.admanager_v1_9.BannerAdManager_preloadLiveData
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.base.BaseFragment
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.triple.photo.video.maker.R
import com.triple.photo.video.maker.databinding.FragmentAdsBinding

class AdsFragment : BaseFragment<FragmentAdsBinding, NoneViewModel>() {
    private var position: Int = 0
    private var isInitAds = false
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



    override fun onPause(owner: LifecycleOwner) {
        super.onPause(owner)
        VideoMakerApp.getRoasManager().sendSessionReport()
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