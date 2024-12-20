package com.ichime.photo.editor.collage.maker.remote_v2

import android.util.Log
import com.google.gson.TypeAdapter
import com.google.gson.stream.JsonReader
import com.google.gson.stream.JsonWriter
import com.triple.photo.video.maker.R

class LayoutTemplateTypeAdapter : TypeAdapter<Int>() {

    companion object {
        private val layoutMapping = mapOf(
            "Normal_full" to R.layout.ad_unified,
            "Normal" to R.layout.layout_native_preview_light,
            "Normal_cta_top" to R.layout.activity_layout_native_preview_linht1,
            "Normal_logoicon_topmiddle" to R.layout.normal_logoicon_topmiddle,
            "Normal_small_cta_bot" to R.layout.normal_small_cta_bot,
            "Medium_cta_bot" to R.layout.medium_cta_bot,
            "Small_cta_right" to R.layout.small_cta_right,
            "Only_cta" to R.layout.only_cta,
        )

        private val reverseLayoutMapping = layoutMapping.entries.associate { (k, v) -> v to k }
    }

    // Serialization: Convert from layout ID (R.layout.xxx) to JSON string
    override fun write(out: JsonWriter?, value: Int?) {
        val layoutName = reverseLayoutMapping[value]
        if (layoutName != null) {
            out?.value(layoutName)
        } else {
            out?.nullValue()
        }
    }

    // Deserialization: Convert from JSON string to layout ID (R.layout.xxx)
    override fun read(input: JsonReader): Int {
        val layoutName = input.nextString()
        return layoutMapping[layoutName] ?: run {
            // Ghi log thông báo lỗi
            Log.e("LayoutTemplateTypeAdapter", "Unknown layout template: $layoutName. Using default layout.")
            // Giá trị mặc định nếu không khớp
            R.layout.layout_native_preview_light
        }
    }
}

