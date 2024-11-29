package com.slideshow.maker.features.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class EditTextApp extends androidx.appcompat.widget.AppCompatEditText {

    private static final String ANDROID_SCHEMA = "http://schemas.android.com/apk/res/android";

    public EditTextApp(@NonNull Context context) {
        super(context);
        applyCustomFont(context, null);
    }

    public EditTextApp(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        applyCustomFont(context, attrs);
    }

    public EditTextApp(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        applyCustomFont(context, attrs);
    }

    private void applyCustomFont(Context context, AttributeSet attrs) {
        int textStyle = attrs.getAttributeIntValue(ANDROID_SCHEMA, "textStyle", Typeface.NORMAL);
        Typeface customFont = FontCache.selectTypeface(context, textStyle);
        setTypeface(customFont);
    }
}
