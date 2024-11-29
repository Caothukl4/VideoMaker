package com.slideshow.videomaker.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatTextView;

import java.lang.reflect.Field;
import java.util.Arrays;

import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_StrokeTextView extends AppCompatTextView {
    private static final int prewedding_HORIZENTAL = 0;
    private static final int prewedding_VERTICAL = 1;
    private boolean prewedding_gradientChanged;
    private LinearGradient prewedding_mGradient;
    private int[] prewedding_mGradientColor;
    private int prewedding_mGradientOrientation;
    private TextPaint prewedding_mPaint;
    private int prewedding_mStrokeColor = -16777216;
    private int prewedding_mStrokeWidth;
    private int prewedding_mTextColor;
    private String fontFamily = "san_regular.ttf";

    public String getFontFamily() {
        return fontFamily;
    }

    public void setFontFamily(String fontFamily) {
        this.fontFamily = fontFamily;
    }

    public int getPrewedding_mStrokeWidth() {
        return prewedding_mStrokeWidth;
    }

    public VideoMaker_PreWedding_StrokeTextView(Context context) {
        super(context);
        init(context, null);
    }

    public VideoMaker_PreWedding_StrokeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public VideoMaker_PreWedding_StrokeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    @SuppressLint("ResourceType")
    private void init(Context context, AttributeSet attributeSet) {
        this.prewedding_mPaint = getPaint();
        if (attributeSet != null) {
            int[] StrokeTextView = {2114060291, R.attr.strokeColor, R.attr.strokeWidth};

            @SuppressLint("ResourceType") TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, StrokeTextView);
            this.prewedding_mStrokeColor = obtainStyledAttributes.getColor(1, -16777216);
            this.prewedding_mStrokeWidth = obtainStyledAttributes.getDimensionPixelSize(2, 0);
            this.prewedding_mGradientOrientation = obtainStyledAttributes.getInt(0, 0);
            prewedding_setStrokeColor(this.prewedding_mStrokeColor);
            prewedding_setStrokeWidth(this.prewedding_mStrokeWidth);
            prewedding_setGradientOrientation(this.prewedding_mGradientOrientation);
            obtainStyledAttributes.recycle();
        }
    }

    public void prewedding_setGradientOrientation(int i) {
        if (this.prewedding_mGradientOrientation != i) {
            this.prewedding_mGradientOrientation = i;
            this.prewedding_gradientChanged = true;
            invalidate();
        }
    }

    public void setGradientColor(int[] iArr) {
        if (!Arrays.equals(iArr, this.prewedding_mGradientColor)) {
            this.prewedding_mGradientColor = iArr;
            this.prewedding_gradientChanged = true;
            invalidate();
        }
    }

    public void prewedding_setStrokeColor(int i) {
        if (this.prewedding_mStrokeColor != i) {
            this.prewedding_mStrokeColor = i;
            invalidate();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        if (this.prewedding_mStrokeWidth > 0) {
            this.prewedding_mTextColor = getCurrentTextColor();
            this.prewedding_mPaint.setStrokeWidth((float) this.prewedding_mStrokeWidth);
            this.prewedding_mPaint.setFakeBoldText(true);
            this.prewedding_mPaint.setShadowLayer((float) this.prewedding_mStrokeWidth, 0.0f, 0.0f, 0);
            this.prewedding_mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            prewedding_setColor(this.prewedding_mStrokeColor);
            this.prewedding_mPaint.setShader(null);
            VideoMaker_PreWedding_StrokeTextView.super.onDraw(canvas);
            if (this.prewedding_gradientChanged) {
                if (this.prewedding_mGradientColor != null) {
                    this.prewedding_mGradient = prewedding_getGradient();
                }
                this.prewedding_gradientChanged = false;
            }
            LinearGradient linearGradient = this.prewedding_mGradient;
            if (linearGradient != null) {
                this.prewedding_mPaint.setShader(linearGradient);
                this.prewedding_mPaint.setColor(-1);
            } else {
                prewedding_setColor(this.prewedding_mTextColor);
            }
            this.prewedding_mPaint.setStrokeWidth(0.0f);
            this.prewedding_mPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            VideoMaker_PreWedding_StrokeTextView.super.onDraw(canvas);
            return;
        }
        VideoMaker_PreWedding_StrokeTextView.super.onDraw(canvas);
    }

    public void prewedding_setStrokeWidth(int i) {
        this.prewedding_mStrokeWidth = i;
        invalidate();
    }

    private LinearGradient prewedding_getGradient() {
        if (this.prewedding_mGradientOrientation == 0) {
            return new LinearGradient(0.0f, 0.0f, (float) getWidth(), 0.0f, this.prewedding_mGradientColor, (float[]) null, Shader.TileMode.CLAMP);
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, (float) getHeight(), this.prewedding_mGradientColor, (float[]) null, Shader.TileMode.CLAMP);
    }

    private void prewedding_setColor(int i) {
        try {
            @SuppressLint("SoonBlockedPrivateApi") Field declaredField = TextView.class.getDeclaredField("mCurTextColor");
            declaredField.setAccessible(true);
            declaredField.set(this, Integer.valueOf(i));
            declaredField.setAccessible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.prewedding_mPaint.setColor(i);
    }
}
