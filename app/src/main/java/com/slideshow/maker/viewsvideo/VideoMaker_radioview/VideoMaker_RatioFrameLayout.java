package com.slideshow.maker.viewsvideo.VideoMaker_radioview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

public class VideoMaker_RatioFrameLayout extends FrameLayout implements VideoMaker_RatioMeasureDelegate {
    private VideoMaker_RatioLayoutDelegate prewedding_mRatioLayoutDelegate;

    public VideoMaker_RatioFrameLayout(Context context) {
        super(context);
    }

    public VideoMaker_RatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.prewedding_mRatioLayoutDelegate = VideoMaker_RatioLayoutDelegate.obtain(this, attributeSet);
    }

    public VideoMaker_RatioFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.prewedding_mRatioLayoutDelegate = VideoMaker_RatioLayoutDelegate.obtain(this, attributeSet, i);
    }

    public VideoMaker_RatioFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.prewedding_mRatioLayoutDelegate = VideoMaker_RatioLayoutDelegate.obtain(this, attributeSet, i, i2);
    }


    public void onMeasure(int i, int i2) {
        VideoMaker_RatioLayoutDelegate ratioLayoutDelegate = this.prewedding_mRatioLayoutDelegate;
        if (ratioLayoutDelegate != null) {
            ratioLayoutDelegate.update(i, i2);
            i = this.prewedding_mRatioLayoutDelegate.getWidthMeasureSpec();
            i2 = this.prewedding_mRatioLayoutDelegate.getHeightMeasureSpec();
        }
        super.onMeasure(i, i2);
    }

    public void setRatio(VideoMaker_RatioDatumMode ratioDatumMode, float f, float f2) {
        VideoMaker_RatioLayoutDelegate ratioLayoutDelegate = this.prewedding_mRatioLayoutDelegate;
        if (ratioLayoutDelegate != null) {
            ratioLayoutDelegate.setRatio(ratioDatumMode, f, f2);
        }
    }

    public void setSquare(boolean z) {
        VideoMaker_RatioLayoutDelegate ratioLayoutDelegate = this.prewedding_mRatioLayoutDelegate;
        if (ratioLayoutDelegate != null) {
            ratioLayoutDelegate.setSquare(z);
        }
    }

    public void setAspectRatio(float f) {
        VideoMaker_RatioLayoutDelegate ratioLayoutDelegate = this.prewedding_mRatioLayoutDelegate;
        if (ratioLayoutDelegate != null) {
            ratioLayoutDelegate.setAspectRatio(f);
        }
    }
}
