package com.slideshow.maker.viewsvideo.VideoMaker_radioview;

import android.annotation.SuppressLint;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.triple.photo.video.maker.R;

public final class VideoMaker_RatioLayoutDelegate<TARGET extends View & VideoMaker_RatioMeasureDelegate> {
    private float prewedding_mAspectRatio;
    private float prewedding_mDatumHeight;
    private float prewedding_mDatumWidth;
    private int prewedding_mHeightMeasureSpec;
    private boolean prewedding_mIsSquare;
    private VideoMaker_RatioDatumMode prewedding_mRatioDatumMode;
    private final TARGET prewedding_mRatioTarget;
    private int prewedding_mWidthMeasureSpec;

    private int prewedding_resolveSize(int i, int i2) {
        return i;
    }

    public static <TARGET extends View & VideoMaker_RatioMeasureDelegate> VideoMaker_RatioLayoutDelegate obtain(TARGET target, AttributeSet attributeSet) {
        return obtain(target, attributeSet, 0);
    }

    public static <TARGET extends View & VideoMaker_RatioMeasureDelegate> VideoMaker_RatioLayoutDelegate obtain(TARGET target, AttributeSet attributeSet, int i) {
        return obtain(target, attributeSet, 0, 0);
    }

    public static <TARGET extends View & VideoMaker_RatioMeasureDelegate> VideoMaker_RatioLayoutDelegate obtain(TARGET target, AttributeSet attributeSet, int i, int i2) {
        return new VideoMaker_RatioLayoutDelegate(target, attributeSet, i, i2);
    }

    @SuppressLint("ResourceType")
    private VideoMaker_RatioLayoutDelegate(TARGET target, AttributeSet attributeSet, int i, int i2) {
        int[] prewedding_ViewSizeCalculate = {R.attr.datumRatio, R.attr.heightRatio, R.attr.layoutAspectRatio, R.attr.layoutSquare, R.attr.widthRatio};
        this.prewedding_mRatioTarget = target;
        TypedArray prewedding_obtainStyledAttributes = target.getContext().obtainStyledAttributes(attributeSet, prewedding_ViewSizeCalculate, i, i2);
        this.prewedding_mRatioDatumMode = VideoMaker_RatioDatumMode.valueOf(prewedding_obtainStyledAttributes.getInt(0, 0));
        this.prewedding_mDatumWidth = prewedding_obtainStyledAttributes.getFloat(4, this.prewedding_mDatumWidth);
        this.prewedding_mDatumHeight = prewedding_obtainStyledAttributes.getFloat(1, this.prewedding_mDatumHeight);
        this.prewedding_mIsSquare = prewedding_obtainStyledAttributes.getBoolean(3, false);
        this.prewedding_mAspectRatio = prewedding_obtainStyledAttributes.getFloat(2, this.prewedding_mAspectRatio);
        prewedding_obtainStyledAttributes.recycle();
    }

    private VideoMaker_RatioDatumMode shouldRatioDatumMode(ViewGroup.LayoutParams layoutParams) {
        VideoMaker_RatioDatumMode ratioDatumMode = this.prewedding_mRatioDatumMode;
        if (ratioDatumMode != null && ratioDatumMode != VideoMaker_RatioDatumMode.DATUM_AUTO) {
            return this.prewedding_mRatioDatumMode;
        }
        if (layoutParams.width > 0 || shouldLinearParamsWidth(layoutParams) || layoutParams.width == -1) {
            return VideoMaker_RatioDatumMode.DATUM_WIDTH;
        }
        if (layoutParams.height > 0 || shouldLinearParamsHeight(layoutParams) || layoutParams.height == -1) {
            return VideoMaker_RatioDatumMode.DATUM_HEIGHT;
        }
        return null;
    }

    private boolean shouldLinearParamsWidth(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LinearLayout.LayoutParams)) {
            return false;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        return layoutParams2.width == 0 && !(layoutParams2.weight <= 0.0f);
    }

    private boolean shouldLinearParamsHeight(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LinearLayout.LayoutParams)) {
            return false;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        return layoutParams2.height == 0 && !(layoutParams2.weight <= 0.0f);
    }

    public void update(int i, int i2) {
        this.prewedding_mWidthMeasureSpec = i;
        this.prewedding_mHeightMeasureSpec = i2;
        VideoMaker_RatioDatumMode shouldRatioDatumMode = shouldRatioDatumMode(this.prewedding_mRatioTarget.getLayoutParams());
        int paddingLeft = this.prewedding_mRatioTarget.getPaddingLeft() + this.prewedding_mRatioTarget.getPaddingRight();
        int paddingTop = this.prewedding_mRatioTarget.getPaddingTop() + this.prewedding_mRatioTarget.getPaddingBottom();
        if (shouldRatioDatumMode == VideoMaker_RatioDatumMode.DATUM_WIDTH) {
            int size = View.MeasureSpec.getSize(i);
            if (this.prewedding_mIsSquare) {
                this.prewedding_mHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(prewedding_resolveSize((size - paddingLeft) + paddingTop, i2), View.MeasureSpec.EXACTLY);
                return;
            }
            float f = this.prewedding_mAspectRatio;
            if (f > 0.0f) {
                this.prewedding_mHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(prewedding_resolveSize(Math.round((((float) (size - paddingLeft)) / f) + ((float) paddingTop)), i2), View.MeasureSpec.EXACTLY);
                return;
            }
            float f2 = this.prewedding_mDatumWidth;
            if (f2 > 0.0f) {
                float f3 = this.prewedding_mDatumHeight;
                if (f3 > 0.0f) {
                    this.prewedding_mHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(prewedding_resolveSize(Math.round(((((float) (size - paddingLeft)) / f2) * f3) + ((float) paddingTop)), i2), View.MeasureSpec.EXACTLY);
                }
            }
        } else if (shouldRatioDatumMode == VideoMaker_RatioDatumMode.DATUM_HEIGHT) {
            int size2 = View.MeasureSpec.getSize(i2);
            if (this.prewedding_mIsSquare) {
                this.prewedding_mWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(prewedding_resolveSize((size2 - paddingTop) + paddingLeft, i), View.MeasureSpec.EXACTLY);
                return;
            }
            float f4 = this.prewedding_mAspectRatio;
            if (f4 > 0.0f) {
                this.prewedding_mWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(prewedding_resolveSize(Math.round((((float) (size2 - paddingTop)) / f4) + ((float) paddingLeft)), i), View.MeasureSpec.EXACTLY);
                return;
            }
            float f5 = this.prewedding_mDatumWidth;
            if (f5 > 0.0f) {
                float f6 = this.prewedding_mDatumHeight;
                if (f6 > 0.0f) {
                    this.prewedding_mWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(prewedding_resolveSize(Math.round(((((float) (size2 - paddingTop)) / f6) * f5) + ((float) paddingLeft)), i), View.MeasureSpec.EXACTLY);
                }
            }
        }
    }

    public int getWidthMeasureSpec() {
        return this.prewedding_mWidthMeasureSpec;
    }

    public int getHeightMeasureSpec() {
        return this.prewedding_mHeightMeasureSpec;
    }

    private void requestLayout() {
        this.prewedding_mRatioTarget.requestLayout();
    }

    public void setRatio(VideoMaker_RatioDatumMode ratioDatumMode, float f, float f2) {
        this.prewedding_mRatioDatumMode = ratioDatumMode;
        this.prewedding_mDatumWidth = f;
        this.prewedding_mDatumHeight = f2;
        requestLayout();
    }

    public void setSquare(boolean z) {
        this.prewedding_mIsSquare = z;
        requestLayout();
    }

    public void setAspectRatio(float f) {
        this.prewedding_mAspectRatio = f;
        requestLayout();
    }
}
