package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter;

import android.content.Context;

import com.triple.photo.video.maker.R;

public class FilterTypesName {

    private final Context context;

    public FilterTypesName(Context context) {
        this.context = context;
    }

    public static String[] getColorCodes() {
        return new String[]{
                "#2CFFC0", "#FF5A5A", "#A066FF", "#C5FF65", "#31BAD8", "#FF8B5A", "#2C9AFF",
                "#66F6FF", "#FF65CB", "#BC7420", "#D766FF", "#FFF965", "#247ba0", "#ffe066",
                "#173f5f", "#3caea3", "#ed553b", "#6b3074", "#d8e0bb", "#86a3c3", "#f9d1d1",
                "#a155b9", "#165baa", "#7daad0", "#225564", "#d3a9ab"
        };
    }

    public String[] getAltColorCodes() {
        return new String[]{
                "#8400ff", "#DD4032", "#ff00bb", "#00a6ff", "#33ff00", "#fffb00", "#ff0000",
                "#8fc0a9", "#68b0ab", "#4a7c59", "#ff8c61", "#985277", "#247ba0", "#ffe066",
                "#173f5f", "#3caea3", "#ed553b", "#6b3074", "#d8e0bb", "#86a3c3", "#f9d1d1",
                "#a155b9", "#165baa", "#7daad0", "#225564", "#d3a9ab"
        };
    }

    public static int[] getFilterIcons() {
        return new int[]{
                R.drawable.vb_filter_new,
                R.drawable.vb_filter_black_white,
                R.drawable.vb_filter_snow_new,
                R.drawable.vb_filter_l1_new,
                R.drawable.vb_filter_l2_new,
                R.drawable.vb_filter_l3_new,
                R.drawable.vb_filter_l4_new,
                R.drawable.vb_filter_l5_new,
                R.drawable.vb_filter_cameo_new
        };
    }

    public String[] getFilterDisplayNames() {
        return new String[]{
                context.getString(R.string.text_filter_1),
                context.getString(R.string.text_filter_2),
                context.getString(R.string.text_filter_3),
                context.getString(R.string.text_filter_4),
                context.getString(R.string.text_filter_5),
                context.getString(R.string.text_filter_6),
                context.getString(R.string.text_filter_7),
                context.getString(R.string.text_filter_8),
                context.getString(R.string.text_filter_9)
        };
    }

    public String[] getEffectInternalNames() {
        return new String[]{
                "JITTER", "JITTER 2", "LINES", "LINE 2", "VHS", "VHS 2",
                "SOUL", "DIZZY", "BEAT", "CURVES", "CURVES 2", "NOISE",
                "NOISE 2", "SHAKE", "SHAKE 2", "OLD TV", "OLD TV 2", "LEAK"
        };
    }

    public static String[] getAllFilterNamesWithNone(Context context) {
        return new String[]{
                "NONE",
                context.getString(R.string.text_filter_1),
                context.getString(R.string.text_filter_2),
                context.getString(R.string.text_filter_3),
                context.getString(R.string.text_filter_4),
                context.getString(R.string.text_filter_5),
                context.getString(R.string.text_filter_6),
                context.getString(R.string.text_filter_7),
                context.getString(R.string.text_filter_8),
                context.getString(R.string.text_filter_9)
        };
    }

}
