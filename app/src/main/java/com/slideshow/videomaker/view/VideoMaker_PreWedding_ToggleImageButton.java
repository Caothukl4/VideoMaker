package com.slideshow.videomaker.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ToggleButton;

import com.triple.photo.video.maker.R;

@SuppressLint("AppCompatCustomView")
public class VideoMaker_PreWedding_ToggleImageButton extends ToggleButton {
    private Drawable prewedding_drawableOff;
    private Drawable prewedding_drawableOn;

    public VideoMaker_PreWedding_ToggleImageButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        obtainStyledAttributes(context, attributeSet);
        prewedding_removeText();
    }

    public VideoMaker_PreWedding_ToggleImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        obtainStyledAttributes(context, attributeSet);
        prewedding_removeText();
    }

    public VideoMaker_PreWedding_ToggleImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        obtainStyledAttributes(context, attributeSet);
        prewedding_removeText();
    }

    private void prewedding_removeText() {
        setTextOn("");
        setTextOff("");
        super.setChecked(!isChecked());
        super.setChecked(!isChecked());
    }

    @SuppressLint("ResourceType")
    private void obtainStyledAttributes(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ToggleImageButton, 0, 0);
        this.prewedding_drawableOn = obtainStyledAttributes.getDrawable(1);
        this.prewedding_drawableOff = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }


    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        prewedding_syncDrawableState();
    }

    private void prewedding_syncDrawableState() {
        Drawable drawable;
        Drawable drawable2;
        boolean isChecked = isChecked();
        if (isChecked && (drawable2 = this.prewedding_drawableOn) != null) {
            setBackgroundDrawable(drawable2);
        } else if (!isChecked && (drawable = this.prewedding_drawableOff) != null) {
            setBackgroundDrawable(drawable);
        }
    }

    public void setChecked(boolean z) {
        super.setChecked(z);
        prewedding_syncDrawableState();
    }

    public void setprewedding_drawableOn(Drawable drawable) {
        this.prewedding_drawableOn = drawable;
        prewedding_syncDrawableState();
    }

    public void setprewedding_drawableOff(Drawable drawable) {
        this.prewedding_drawableOff = drawable;
        prewedding_syncDrawableState();
    }
}
