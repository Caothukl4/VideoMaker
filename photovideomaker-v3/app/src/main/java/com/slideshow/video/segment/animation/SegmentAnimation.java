package com.slideshow.video.segment.animation;

import android.animation.TimeInterpolator;
import android.view.animation.LinearInterpolator;


public abstract class SegmentAnimation {
    protected TimeInterpolator prewedding_mInterpolator = new LinearInterpolator();

    public abstract Object update(float progress);

    public void setInterpolator(TimeInterpolator interpolator) {
        prewedding_mInterpolator = interpolator;
    }
}
