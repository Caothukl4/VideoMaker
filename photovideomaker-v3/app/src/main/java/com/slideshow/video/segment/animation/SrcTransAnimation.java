package com.slideshow.video.segment.animation;

import android.graphics.Rect;
import android.graphics.RectF;

import com.slideshow.video.util.PhotoUtil;


public class SrcTransAnimation extends SrcAnimation {

    private final RectF prewedding_mMaxShowRect = new RectF();
    private final RectF prewedding_mInitRect = new RectF();

    private float prewedding_mTransDisX, prewedding_mTransDisY;
    private final float prewedding_mTransX;
    private final float prewedding_mTransY;

    public SrcTransAnimation(Rect srcRect, RectF srcShowRect, RectF dstRect, float transX, float transY) {
        super(srcRect, srcShowRect, dstRect);
        prewedding_mTransX = transX;
        prewedding_mTransY = transY;
        updateDstRect(dstRect);
    }

    @Override
    public RectF update(float progress) {
        prewedding_mProgress = prewedding_mInterpolator.getInterpolation(progress);
        prewedding_mSrcShowRect.set(prewedding_mInitRect);
        prewedding_mSrcShowRect.offset(prewedding_mTransDisX * prewedding_mProgress, prewedding_mTransDisY * prewedding_mProgress);
        return prewedding_mSrcShowRect;
    }

    @Override
    public void updateDstRect(RectF dstRect) {
        prewedding_mDstRect = dstRect;
        prewedding_mMaxShowRect.set(PhotoUtil.getCroppedRect(
                null,
                prewedding_mSrcRect.width(),
                prewedding_mSrcRect.height(),
                dstRect.width() * (1 + Math.abs(prewedding_mTransX)),
                dstRect.height() * (1 + Math.abs(prewedding_mTransY))));
        float w = prewedding_mMaxShowRect.width() / (1 + Math.abs(prewedding_mTransX));
        float h = prewedding_mMaxShowRect.height() / (1 + Math.abs(prewedding_mTransY));
        prewedding_mSrcShowRect.set(0, 0, w, h);

        if (prewedding_mTransX > 0) {
            prewedding_mSrcShowRect.offsetTo(prewedding_mMaxShowRect.left, prewedding_mSrcShowRect.top);
        } else if (prewedding_mTransX < 0) {
            prewedding_mSrcShowRect.offsetTo(prewedding_mMaxShowRect.right - prewedding_mSrcShowRect.width(), prewedding_mSrcShowRect.top);
        } else {
            prewedding_mSrcShowRect.offsetTo(prewedding_mMaxShowRect.centerX() - w / 2, prewedding_mSrcShowRect.top);
        }

        if (prewedding_mTransY > 0) {
            prewedding_mSrcShowRect.offsetTo(prewedding_mSrcShowRect.left, prewedding_mMaxShowRect.top);
        } else if (prewedding_mTransY < 0) {
            prewedding_mSrcShowRect.offsetTo(prewedding_mSrcShowRect.left, prewedding_mMaxShowRect.bottom - prewedding_mSrcShowRect.height());
        } else {
            prewedding_mSrcShowRect.offsetTo(prewedding_mSrcShowRect.left, prewedding_mMaxShowRect.centerY() - h / 2);
        }

        prewedding_mInitRect.set(prewedding_mSrcShowRect);
        prewedding_mTransDisX = prewedding_mSrcShowRect.width() * prewedding_mTransX;
        prewedding_mTransDisY = prewedding_mSrcShowRect.height() * prewedding_mTransY;

        update(prewedding_mProgress);
    }
}
