package com.slideshow.maker.features.widget;

import android.content.Context;
import android.graphics.Typeface;

import java.util.HashMap;

public class FontCache {

    private static HashMap<String, Typeface> sFontCache = new HashMap<>();

    private static Typeface getTypeface(String fontName, Context context) {
        Typeface typeface = sFontCache.get(fontName);
        if (typeface == null) {
            try {
                typeface = Typeface.createFromAsset(context.getAssets(), fontName);
            } catch (Exception e) {
                return null;
            }
            sFontCache.put(fontName, typeface);
        }
        return typeface;
    }

    public static Typeface selectTypeface(Context context, int textStyle) {
        switch (textStyle) {
            case Typeface.BOLD:
                return FontCache.getTypeface("font/app/Inter-Bold.ttf", context);
            case Typeface.BOLD_ITALIC:
            case Typeface.ITALIC:
                return FontCache.getTypeface("font/app/Inter-Light.ttf", context);
            case Typeface.NORMAL:
            default:
                return FontCache.getTypeface("font/app/Inter-Regular.ttf", context);
        }
    }
}