package com.slideshow.maker.viewsvideo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

import com.triple.photo.video.maker.R;

public class VideoMaker_RoundViewDelegate {
    private int prewedding_backgroundColor;
    private int prewedding_backgroundPressColor;
    private final Context prewedding_context;
    private int prewedding_cornerRadius;
    private int prewedding_cornerRadius_BL;
    private int prewedding_cornerRadius_BR;
    private int prewedding_cornerRadius_TL;
    private int prewedding_cornerRadius_TR;
    private final GradientDrawable prewedding_gd_background = new GradientDrawable();
    private final GradientDrawable prewedding_gd_background_press = new GradientDrawable();
    private boolean prewedding_isRadiusHalfHeight;
    private boolean prewedding_isRippleEnable;
    private boolean prewedding_isWidthHeightEqual;
    private final float[] prewedding_radiusArr = new float[8];
    private int prewedding_strokeColor;
    private int prewedding_strokePressColor;
    private int prewedding_strokeWidth;
    private int prewedding_textPressColor;
    private final View prewedding_view;

    public VideoMaker_RoundViewDelegate(View view2, Context context2, AttributeSet attributeSet) {
        this.prewedding_view = view2;
        this.prewedding_context = context2;
        prewedding_obtainAttributes(context2, attributeSet);
    }

    @SuppressLint("ResourceType")
    private void prewedding_obtainAttributes(Context context2, AttributeSet attributeSet) {
        int[] RoundTextView = {R.attr.rt_backgroundColor, R.attr.rt_backgroundPressColor, R.attr.rt_cornerRadius, R.attr.rt_cornerRadius_BL, R.attr.rt_cornerRadius_BR, R.attr.rt_cornerRadius_TL, R.attr.rt_cornerRadius_TR, R.attr.rt_isRadiusHalfHeight, R.attr.rt_isRippleEnable, R.attr.rt_isWidthHeightEqual, R.attr.rt_strokeColor, R.attr.rt_strokePressColor, R.attr.rt_strokeWidth, R.attr.rt_textPressColor};
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, RoundTextView);
        this.prewedding_backgroundColor = obtainStyledAttributes.getColor(0, 0);
        this.prewedding_backgroundPressColor = obtainStyledAttributes.getColor(1, Integer.MAX_VALUE);
        this.prewedding_cornerRadius = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.prewedding_strokeWidth = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        this.prewedding_strokeColor = obtainStyledAttributes.getColor(10, 0);
        this.prewedding_strokePressColor = obtainStyledAttributes.getColor(11, Integer.MAX_VALUE);
        this.prewedding_textPressColor = obtainStyledAttributes.getColor(13, Integer.MAX_VALUE);
        this.prewedding_isRadiusHalfHeight = obtainStyledAttributes.getBoolean(7, false);
        this.prewedding_isWidthHeightEqual = obtainStyledAttributes.getBoolean(9, false);
        this.prewedding_cornerRadius_TL = obtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.prewedding_cornerRadius_TR = obtainStyledAttributes.getDimensionPixelSize(6, 0);
        this.prewedding_cornerRadius_BL = obtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.prewedding_cornerRadius_BR = obtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.prewedding_isRippleEnable = obtainStyledAttributes.getBoolean(8, true);
        obtainStyledAttributes.recycle();
    }

    public void setprewedding_backgroundColor(int i) {
        this.prewedding_backgroundColor = i;
        prewedding_setBgSelector();
    }

    public void setprewedding_backgroundPressColor(int i) {
        this.prewedding_backgroundPressColor = i;
        prewedding_setBgSelector();
    }

    public void setprewedding_cornerRadius(int i) {
        this.prewedding_cornerRadius = dp2px((float) i);
        prewedding_setBgSelector();
    }

    public void setprewedding_strokeWidth(int i) {
        this.prewedding_strokeWidth = dp2px((float) i);
        prewedding_setBgSelector();
    }

    public void setprewedding_strokeColor(int i) {
        this.prewedding_strokeColor = i;
        prewedding_setBgSelector();
    }

    public void setprewedding_strokePressColor(int i) {
        this.prewedding_strokePressColor = i;
        prewedding_setBgSelector();
    }

    public void setprewedding_textPressColor(int i) {
        this.prewedding_textPressColor = i;
        prewedding_setBgSelector();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.prewedding_isRadiusHalfHeight = z;
        prewedding_setBgSelector();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.prewedding_isWidthHeightEqual = z;
        prewedding_setBgSelector();
    }

    public void setprewedding_cornerRadius_TL(int i) {
        this.prewedding_cornerRadius_TL = i;
        prewedding_setBgSelector();
    }

    public void setprewedding_cornerRadius_TR(int i) {
        this.prewedding_cornerRadius_TR = i;
        prewedding_setBgSelector();
    }

    public void setprewedding_cornerRadius_BL(int i) {
        this.prewedding_cornerRadius_BL = i;
        prewedding_setBgSelector();
    }

    public void setprewedding_cornerRadius_BR(int i) {
        this.prewedding_cornerRadius_BR = i;
        prewedding_setBgSelector();
    }

    public int getprewedding_backgroundColor() {
        return this.prewedding_backgroundColor;
    }

    public int getprewedding_backgroundPressColor() {
        return this.prewedding_backgroundPressColor;
    }

    public int getprewedding_cornerRadius() {
        return this.prewedding_cornerRadius;
    }

    public int getprewedding_strokeWidth() {
        return this.prewedding_strokeWidth;
    }

    public int getprewedding_strokeColor() {
        return this.prewedding_strokeColor;
    }

    public int getprewedding_strokePressColor() {
        return this.prewedding_strokePressColor;
    }

    public int getprewedding_textPressColor() {
        return this.prewedding_textPressColor;
    }

    public boolean isprewedding_isRadiusHalfHeight() {
        return this.prewedding_isRadiusHalfHeight;
    }

    public boolean isprewedding_isWidthHeightEqual() {
        return this.prewedding_isWidthHeightEqual;
    }

    public int getprewedding_cornerRadius_TL() {
        return this.prewedding_cornerRadius_TL;
    }

    public int getprewedding_cornerRadius_TR() {
        return this.prewedding_cornerRadius_TR;
    }

    public int getprewedding_cornerRadius_BL() {
        return this.prewedding_cornerRadius_BL;
    }

    public int getprewedding_cornerRadius_BR() {
        return this.prewedding_cornerRadius_BR;
    }


    public int dp2px(float f) {
        return (int) ((f * this.prewedding_context.getResources().getDisplayMetrics().density) + 0.5f);
    }


    public int sp2px(float f) {
        return (int) ((f * this.prewedding_context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private void setDrawable(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        if (this.prewedding_cornerRadius_TL > 0 || this.prewedding_cornerRadius_TR > 0 || this.prewedding_cornerRadius_BR > 0 || this.prewedding_cornerRadius_BL > 0) {
            float[] fArr = this.prewedding_radiusArr;
            int i3 = this.prewedding_cornerRadius_TL;
            fArr[0] = (float) i3;
            fArr[1] = (float) i3;
            int i4 = this.prewedding_cornerRadius_TR;
            fArr[2] = (float) i4;
            fArr[3] = (float) i4;
            int i5 = this.prewedding_cornerRadius_BR;
            fArr[4] = (float) i5;
            fArr[5] = (float) i5;
            int i6 = this.prewedding_cornerRadius_BL;
            fArr[6] = (float) i6;
            fArr[7] = (float) i6;
            gradientDrawable.setCornerRadii(fArr);
        } else {
            gradientDrawable.setCornerRadius((float) this.prewedding_cornerRadius);
        }
        gradientDrawable.setStroke(this.prewedding_strokeWidth, i2);
    }

    public void prewedding_setBgSelector() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (Build.VERSION.SDK_INT < 21 || !this.prewedding_isRippleEnable) {
            setDrawable(this.prewedding_gd_background, this.prewedding_backgroundColor, this.prewedding_strokeColor);
            stateListDrawable.addState(new int[]{-16842919}, this.prewedding_gd_background);
            if (!(this.prewedding_backgroundPressColor == Integer.MAX_VALUE && this.prewedding_strokePressColor == Integer.MAX_VALUE)) {
                GradientDrawable gradientDrawable = this.prewedding_gd_background_press;
                int i = this.prewedding_backgroundPressColor;
                if (i == Integer.MAX_VALUE) {
                    i = this.prewedding_backgroundColor;
                }
                int i2 = this.prewedding_strokePressColor;
                if (i2 == Integer.MAX_VALUE) {
                    i2 = this.prewedding_strokeColor;
                }
                setDrawable(gradientDrawable, i, i2);
                stateListDrawable.addState(new int[]{16842919}, this.prewedding_gd_background_press);
            }
            if (Build.VERSION.SDK_INT >= 16) {
                this.prewedding_view.setBackground(stateListDrawable);
            } else {
                this.prewedding_view.setBackgroundDrawable(stateListDrawable);
            }
        } else {
            setDrawable(this.prewedding_gd_background, this.prewedding_backgroundColor, this.prewedding_strokeColor);
            this.prewedding_view.setBackground(new RippleDrawable(getPressedColorSelector(this.prewedding_backgroundColor, this.prewedding_backgroundPressColor), this.prewedding_gd_background, (Drawable) null));
        }
        View view2 = this.prewedding_view;
        if ((view2 instanceof TextView) && this.prewedding_textPressColor != Integer.MAX_VALUE) {
            ((TextView) this.prewedding_view).setTextColor(new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{16842919}}, new int[]{((TextView) view2).getTextColors().getDefaultColor(), this.prewedding_textPressColor}));
        }
    }

    private ColorStateList getPressedColorSelector(int i, int i2) {
        return new ColorStateList(new int[][]{new int[]{16842919}, new int[]{16842908}, new int[]{16843518}, new int[0]}, new int[]{i2, i2, i2, i});
    }
}
