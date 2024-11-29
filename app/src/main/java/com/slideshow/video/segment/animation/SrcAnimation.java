package com.slideshow.video.segment.animation;

import android.graphics.Rect;
import android.graphics.RectF;


public abstract class SrcAnimation extends SegmentAnimation {

    protected Rect prewedding_mSrcRect;
    protected RectF prewedding_mSrcShowRect;
    protected RectF prewedding_mDstRect;
    protected float prewedding_mProgress;

    public SrcAnimation(Rect srcRect, RectF srcShowRect, RectF dstRect) {
        prewedding_mSrcShowRect = srcShowRect;
        prewedding_mSrcRect = srcRect;
        prewedding_mDstRect = dstRect;
    }

    @Override
    public RectF update(float progress) {
        prewedding_mProgress = progress;
        return prewedding_mSrcShowRect;
    }

    public abstract void updateDstRect(RectF dstRect);
}
