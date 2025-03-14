package com.ichime.photo.editor.collage.maker.remote_v2

import android.util.Log
import com.google.gson.TypeAdapter
import com.google.gson.stream.JsonReader
import com.google.gson.stream.JsonWriter
import com.library.ads.code.admanager.NativeAdManager
import com.triple.photo.video.maker.R

class LayoutTemplateTypeAdapter :TypeAdapter<NativeAdManager.NativeAdType>() {

    companion object {
        private val layoutMapping = mapOf(
            "Normal_full" to NativeAdManager.NativeAdType.NORMAL_FULL,
            "Normal" to NativeAdManager.NativeAdType.NORMAL,
            "Normal_cta_top" to NativeAdManager.NativeAdType.NORMAL_CTA_TOP,
            "Normal_logoicon_topmiddle" to NativeAdManager.NativeAdType.NORMAL_LOGOICON_TOPMIDDLE,
            "Normal_small_cta_bot" to NativeAdManager.NativeAdType.NORMAL_SMALL_CTA_BOT,
            "Medium_cta_bot" to NativeAdManager.NativeAdType.MEDIUM_CTA_BOT,
            "Medium_cta_right" to NativeAdManager.NativeAdType.MEDIUM_CTA_RIGHT,
            "Small_cta_right" to NativeAdManager.NativeAdType.SMALL_CTA_RIGHT,
            "Small_cta_bot" to NativeAdManager.NativeAdType.SMALL_CTA_BOT,
            "Only_cta" to NativeAdManager.NativeAdType.ONLY_CTA,
        )

        private val reverseLayoutMapping = layoutMapping.entries.associate { (k, v) -> v to k }
    }

    // Serialization: Convert from layout ID (R.layout.xxx) to JSON string
    override fun write(out: JsonWriter?, value: NativeAdManager.NativeAdType?) {
        val layoutName = reverseLayoutMapping[value]
        if (layoutName != null) {
            out?.value(layoutName)
        } else {
            out?.nullValue()
        }
    }

    // Deserialization: Convert from JSON string to layout ID (R.layout.xxx)
    override fun read(input: JsonReader): NativeAdManager.NativeAdType {
        val layoutName = input.nextString()
        return layoutMapping[layoutName] ?: run {
            // Ghi log thông báo lỗi
            Log.e("LayoutTemplateTypeAdapter", "Unknown layout template: $layoutName. Using default layout.")
            // Giá trị mặc định nếu không khớp
            NativeAdManager.NativeAdType.NORMAL
        }
    }
}

