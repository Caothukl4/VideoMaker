package com.slideshow.videomaker.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

import com.slideshow.maker.viewsvideo.VideoMaker_RoundViewDelegate;

public class VideoMaker_PreWedding_RoundFrameLayout extends FrameLayout {
    private final VideoMaker_RoundViewDelegate prewedding_delegate;

    public VideoMaker_PreWedding_RoundFrameLayout(Context context) {
        this(context,  null);
    }

    public VideoMaker_PreWedding_RoundFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.prewedding_delegate = new VideoMaker_RoundViewDelegate(this, context, attributeSet);
    }

    public VideoMaker_RoundViewDelegate getprewedding_delegate() {
        return this.prewedding_delegate;
    }


    public void onMeasure(int i, int i2) {
        if (!this.prewedding_delegate.isprewedding_isWidthHeightEqual() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        @SuppressLint("WrongConstant") int makeMeasureSpec = MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), MeasureSpec.EXACTLY);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }


    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.prewedding_delegate.isprewedding_isRadiusHalfHeight()) {
            this.prewedding_delegate.setprewedding_cornerRadius(getHeight() / 2);
        } else {
            this.prewedding_delegate.prewedding_setBgSelector();
        }
    }
}
