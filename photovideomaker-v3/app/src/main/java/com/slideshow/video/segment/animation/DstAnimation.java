package com.slideshow.video.segment.animation;

import android.graphics.RectF;

public class DstAnimation extends SegmentAnimation {

    public RectF prewedding_mDstRect;

    public DstAnimation(RectF dstRect) {
        prewedding_mDstRect = dstRect;
    }

    @Override
    public RectF update(float progress) {
        return prewedding_mDstRect;
    }

    public void updateDstRect(RectF dstRect){
        prewedding_mDstRect = dstRect;
    }
}
