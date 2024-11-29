package com.slideshow.video.segment.animation;

import android.graphics.RectF;


public class DstTransAnimation extends DstAnimation {

    private final float prewedding_mTransX;
    private final float prewedding_mTransY;
    private final RectF prewedding_mProgressDstRect = new RectF();
    private float prewedding_mProgress;

    public DstTransAnimation(RectF dstRect, float transX, float transY) {
        super(dstRect);
        prewedding_mTransX = transX;
        prewedding_mTransY = transY;
    }

    @Override
    public RectF update(float progress) {
        prewedding_mProgress = prewedding_mInterpolator.getInterpolation(progress);
        prewedding_mProgressDstRect.set(prewedding_mDstRect);
        prewedding_mProgressDstRect.offset(prewedding_mProgress * prewedding_mDstRect.width() * prewedding_mTransX, prewedding_mProgress * prewedding_mDstRect.height() * prewedding_mTransY);
        return prewedding_mProgressDstRect;
    }

    @Override
    public void updateDstRect(RectF dstRect) {
        super.updateDstRect(dstRect);
        update(prewedding_mProgress);
    }
}
