package com.slideshow.maker.features.intro

import android.app.Activity
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.recyclerview.widget.RecyclerView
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
import com.triple.photo.video.maker.R

class ViewPagerCustomAdapter(
    private val images: List<Int>,
    private val ctx: Activity,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    companion object {
        private const val VIEW_TYPE_IMAGE = 0
        private const val VIEW_TYPE_NATIVE_AD = 1
        private const val AD_POSITION = 3
    }

    // Flag to track if native ad should be shown
    private var showNativeAd: Boolean = FbRemoteConfig_v2
        .find_remoteConfig_ad(AdConfig.FULL_SCREEN_ONBOARDING)
        .isOn

    // ViewHolder for Image View
    class ImageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.imageView)
    }

    // ViewHolder for Native Ad
    class NativeAdViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nativeAdContainer: LinearLayout = view.findViewById(R.id.adContainer_item)
    }

    override fun getItemViewType(position: Int): Int {
        return if (showNativeAd && position == AD_POSITION) VIEW_TYPE_NATIVE_AD else VIEW_TYPE_IMAGE
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_image, parent, false)
        return if (viewType == VIEW_TYPE_NATIVE_AD) NativeAdViewHolder(view)
        else ImageViewHolder(view)
    }

    override fun getItemCount(): Int = if (showNativeAd) images.size + 1 else images.size

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is ImageViewHolder -> {
                if (showNativeAd && position == AD_POSITION) {
                    holder.imageView.visibility = View.GONE
                } else {
                    val index = if (showNativeAd && position > AD_POSITION) position - 1 else position
                    holder.imageView.setImageResource(images[index])
                    holder.imageView.visibility = View.VISIBLE
                }
            }

            is NativeAdViewHolder -> {
                val container = holder.nativeAdContainer

                if (!showNativeAd) {
                    container.visibility = View.GONE
                    return
                }

                container.visibility = View.VISIBLE
                val adconfig = FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.FULL_SCREEN_ONBOARDING)

                val nativeAdProperties =
                    NativeAdManager.NativeAdProperties(
                        adconfig.ctaColor,
                        adconfig.backGroundColor,
                        adconfig.textContentColor,
                        adconfig.textCTAColor
                    )

                NativeAdManager_preloadLiveData.showPreloadedAd(
                    ctx,
                    container,
                    adconfig.layoutTemplate,
                    nativeAdProperties,
                    ctx.getString(R.string.key_native_onboard_full_src_1),
                    object : AdLoad_NativeCallback {
                        override fun onAdClick(adId: String, logImpression: AdData.LogAdClick) {}

                        override fun onAdFailedToLoad(
                            adId: String,
                            adError: LoadAdError,
                            logAdLoadFailure: AdData.LogAdLoadFailure
                        ) {
                            // Disable ad slot
                            showNativeAd = false
                            // Notify external listener
                            // Safely remove the ad item
                            Handler(Looper.getMainLooper()).post {
                                notifyItemRemoved(AD_POSITION)
                            }
                        }

                        override fun onAdImpression(
                            adId: String,
                            logImpression: AdData.LogAdImpression
                        ) {}

                        override fun onAdLoaded(
                            adId: String,
                            responseInfo: ResponseInfo,
                            logSuccess: AdData.LogAdLoaded
                        ) {
                        }

                        override fun onPaidEvent(
                            adValue: AdValue,
                            adUnitId: String,
                            ad: NativeAd,
                            logPaid: AdData.LogAdRevenue,
                            logBiddingAuction: AdData.LogBiddingAuction
                        ) {}

                        override fun onRequest(
                            adUnitId: String,
                            logger: AdData.LogAdRequested
                        ) {}
                    }
                )
            }
        }
    }
}