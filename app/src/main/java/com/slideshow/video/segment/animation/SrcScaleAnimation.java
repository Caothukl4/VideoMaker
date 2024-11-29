package com.slideshow.video.segment.animation;

import android.graphics.Rect;
import android.graphics.RectF;

import com.slideshow.video.util.PhotoUtil;

public class SrcScaleAnimation extends SrcAnimation {

    private final float prewedding_mFrom;
    private final float prewedding_mTo;

    private final RectF prewedding_mMaxShowRect = new RectF();

    private float prewedding_mFromW, prewedding_mFromH, prewedding_mToW, prewedding_mToH;
    private float prewedding_mX, prewedding_mY;

    public SrcScaleAnimation(Rect srcRect, RectF srcShowRect, RectF dstRect, float from, float to) {
        super(srcRect, srcShowRect, dstRect);
        prewedding_mFrom = from;
        prewedding_mTo = to;
        updateDstRect(dstRect);
    }

    @Override
    public RectF update(float progress) {
        prewedding_mProgress = prewedding_mInterpolator.getInterpolation(progress);
        float w = prewedding_mFromW + (prewedding_mToW - prewedding_mFromW) * prewedding_mProgress;
        float h = prewedding_mFromH + (prewedding_mToH - prewedding_mFromH) * prewedding_mProgress;
        prewedding_mSrcShowRect.set(prewedding_mX - w / 2, prewedding_mY - h / 2, prewedding_mX + w / 2, prewedding_mY + h / 2);
        return prewedding_mSrcShowRect;
    }

    @Override
    public void updateDstRect(RectF dstRect) {
        prewedding_mDstRect = dstRect;
        prewedding_mMaxShowRect.set(PhotoUtil.getCroppedRect(null, prewedding_mSrcRect.width(), prewedding_mSrcRect.height(), dstRect.width(), dstRect.height()));
        prewedding_mX = prewedding_mSrcRect.centerX();
        prewedding_mY = prewedding_mSrcRect.centerY();
        if (prewedding_mFrom >= prewedding_mTo) {
            prewedding_mToW = prewedding_mMaxShowRect.width();
            prewedding_mToH = prewedding_mMaxShowRect.height();
            prewedding_mFromH = prewedding_mToH * (prewedding_mTo / prewedding_mFrom);
            prewedding_mFromW = prewedding_mToW * (prewedding_mTo / prewedding_mFrom);
        } else {
            prewedding_mFromW = prewedding_mMaxShowRect.width();
            prewedding_mFromH = prewedding_mMaxShowRect.height();
            prewedding_mToH = prewedding_mFromH * (prewedding_mFrom / prewedding_mTo);
            prewedding_mToW = prewedding_mFromW * (prewedding_mFrom / prewedding_mTo);
        }

        update(prewedding_mProgress);
    }
}
