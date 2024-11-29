package com.slideshow.maker.features.intro

import android.view.View
import com.slideshow.maker.base.adapter.BaseRecyclerViewAdapter
import com.slideshow.maker.model.SliderItem
import com.slideshow.maker.utils.GlideUtil
import com.triple.photo.video.maker.databinding.ItemIntroBinding

class IntroAdapter : BaseRecyclerViewAdapter<SliderItem, ItemIntroBinding>() {

    override fun bindData(binding: ItemIntroBinding, item: SliderItem, position: Int) {
        GlideUtil.loadImage(context, binding.image, item.id)
        binding.ads.nativeAdView.visibility = if (item.id == 0) View.VISIBLE else View.GONE
        binding.image.visibility = if (item.id != 0) View.VISIBLE else View.GONE
        NativeIntroFull.populateNativeAdView(
            item.nativeAd,
            binding.ads.nativeAdView
        )
    }

    public fun reloadNativeAd(position: Int) {
        if (dataList.size > position) {
            dataList[position].nativeAd = AdsIntroUtils.instance?.nativeAdsPool?.pop()
            notifyItemChanged(position)
            notifyItemChanged(position, dataList[position])
        }
    }
}