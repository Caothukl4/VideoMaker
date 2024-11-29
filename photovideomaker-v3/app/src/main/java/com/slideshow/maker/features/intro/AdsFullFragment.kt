package com.slideshow.maker.features.intro

import com.slideshow.maker.base.BaseFragment
import com.slideshow.maker.base.viewmodel.NoneViewModel
import com.slideshow.maker.utils.ThreadUtils
import com.triple.photo.video.maker.databinding.FragmentAdsBinding

class AdsFullFragment : BaseFragment<FragmentAdsBinding, NoneViewModel>() {

    private var isInitAds = false

    override fun initView() {

    }

    override fun initData() {
        ThreadUtils.runOnMainThread {

        }
    }

    fun loadAds() {
        if (isInitAds) {
            AdsIntroUtils.instance?.nativeAdsPool?.refresh(1)
        }
        isInitAds = true
    }

    companion object {
        fun newInstance(position: Int): AdsFullFragment {
            val fragment = AdsFullFragment()
            return fragment;
        }
    }
}