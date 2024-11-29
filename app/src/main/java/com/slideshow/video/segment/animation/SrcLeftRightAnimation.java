package com.slideshow.video.segment.animation;

import android.graphics.Rect;
import android.graphics.RectF;

import com.slideshow.video.util.PhotoUtil;


public class SrcLeftRightAnimation extends SrcAnimation {
    private final RectF mMaxShowRect = new RectF();

    private final RectF mInitRect = new RectF();

    private float mTransDisX;


    public SrcLeftRightAnimation(Rect srcRect, RectF srcShowRect, RectF dstRect) {
        super(srcRect, srcShowRect, dstRect);
        updateDstRect(dstRect);
    }

    @Override
    public RectF update(float progress) {
        prewedding_mProgress = prewedding_mInterpolator.getInterpolation(progress);
        prewedding_mSrcShowRect.set(mInitRect);
        prewedding_mSrcShowRect.offset(mTransDisX * prewedding_mProgress, 0);
        return prewedding_mSrcShowRect;
    }

    @Override
    public void updateDstRect(RectF dstRect) {
        prewedding_mDstRect = dstRect;

        mMaxShowRect.set(PhotoUtil.getCroppedRect(
                null,
                prewedding_mSrcRect.width(),
                prewedding_mSrcRect.height(),
                dstRect.width(),
                dstRect.height()));

        float cy = prewedding_mSrcRect.centerY();
        float h = mMaxShowRect.height();
        mInitRect.set(0, cy - h / 2f, mMaxShowRect.width(), cy + h / 2f);
        mTransDisX = prewedding_mSrcRect.width() - mMaxShowRect.width();

        update(prewedding_mProgress);
    }
}
