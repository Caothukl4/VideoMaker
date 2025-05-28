package com.slideshow.maker.features.intro

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2
import com.slideshow.maker.base.adapter.BaseRecyclerViewAdapter
import com.slideshow.maker.model.SliderItem
import com.slideshow.maker.utils.GlideUtil
import com.triple.photo.video.maker.databinding.ItemIntroBinding

class IntroAdapter : BaseRecyclerViewAdapter<SliderItem, ItemIntroBinding>() {

    override fun bindData(binding: ItemIntroBinding, item: SliderItem, position: Int) {
//        GlideUtil.loadImage(context, binding.image, item.id)
//        binding.image.setImageResource(item.id)
        Glide.with(binding.image).load(item.id).transition(DrawableTransitionOptions.withCrossFade(300)).into(binding.image)
        binding.ads.nativeAdView.visibility = if (item.id == 0) View.VISIBLE else View.GONE
        binding.image.visibility = if (item.id != 0) View.VISIBLE else View.GONE
        val config_ad = FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.FULL_SCREEN_ONBOARDING)

        val contentColor = try {
            Color.parseColor(config_ad.textContentColor)
        } catch (e: IllegalArgumentException) {
            Color.BLUE // Fallback to a default color
        }

        var ctabackgroundColor = try {
            Color.parseColor(config_ad.getCtaColor())
        } catch (e: IllegalArgumentException) {
            Color.BLUE // Fallback to a default color
        }

        var ctaTextColor = try {
            Color.parseColor(config_ad.getTextCTAColor())
        } catch (e: IllegalArgumentException) {
            Color.BLUE // Fallback to a default color
        }

        var backgroundColor = try {
            Color.parseColor(config_ad.getBackGroundColor())
        } catch (e: IllegalArgumentException) {
            Color.BLUE // Fallback to a default color
        }

        val headLine: TextView = binding.ads.adHeadline
        val bodyLine: TextView = binding.ads.adBody
        headLine.setTextColor(contentColor)
        bodyLine.setTextColor(contentColor)


        val cta_btn: Button = binding.ads.adCallToAction
        cta_btn.backgroundTintList = ColorStateList.valueOf(ctabackgroundColor)
        cta_btn.setTextColor(ctaTextColor)

        val backgoundAds: ConstraintLayout =
            binding.ads.bgfull
        backgoundAds.backgroundTintList = ColorStateList.valueOf(backgroundColor)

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