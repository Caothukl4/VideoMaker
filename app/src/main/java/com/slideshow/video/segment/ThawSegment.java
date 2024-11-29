package com.slideshow.video.segment;

import android.graphics.Color;

import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.animation.SegmentAnimation;
import com.slideshow.video.segment.animation.SrcScaleAnimation;
import com.slideshow.video.segment.animation.SrcTransAnimation;


public class ThawSegment extends SingleBitmapSegment {

    private SegmentAnimation prewedding_mSrcAnimation;
    private final int prewedding_mType;

    public ThawSegment(int duration, int type) {
        prewedding_prewedding_mDuration = duration;
        prewedding_mType = type;
    }

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentRate) {
        if (!prewedding_mDataPrepared) {
            return;
        }
        if (prewedding_mBitmapInfo != null && prewedding_mBitmapInfo.prewedding_bitmapTexture != null && !prewedding_mViewportRect.isEmpty()) {
            if(prewedding_mSrcAnimation ==null){
                prewedding_createAnimation();
            }
            if (segmentRate < 0.2) {
                prewedding_mSrcAnimation.update(0);
                float ratio = getValue(1, 0, 1 / 0.2f * segmentRate);
                if (prewedding_mType == 0) {
                    ratio = 0;
                }
                canvas.drawMixed(prewedding_mBitmapInfo.prewedding_bitmapTexture, Color.WHITE, ratio, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewportRect);
            } else if (segmentRate > 0.8) {
                float ratio = getValue(0, 1, (segmentRate - 0.8f) * 5f);
                canvas.drawMixed(prewedding_mBitmapInfo.prewedding_bitmapTexture, Color.WHITE, ratio, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewportRect);
            } else {
                float ratio = getValue(0, 1, (segmentRate - 0.2f) * 1 / 0.6f);
                prewedding_mSrcAnimation.update(ratio);
                canvas.drawTexture(prewedding_mBitmapInfo.prewedding_bitmapTexture, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewportRect);
            }
        }
    }

    @Override
    protected void onDataPrepared() {
        super.onDataPrepared();
        prewedding_createAnimation();
    }

    @Override
    public int getRequiredPhotoNum() {
        return 1;
    }

    protected void prewedding_createAnimation() {
        if (!prewedding_mBitmapInfo.prewedding_srcRect.isEmpty() && !prewedding_mViewportRect.isEmpty()) {
            switch (prewedding_mType) {
                case 0:
                    prewedding_mSrcAnimation = new SrcScaleAnimation(prewedding_mBitmapInfo.prewedding_srcRect, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewportRect, 1.0f, 1.1f);
                    break;
                case 1:
                    prewedding_mSrcAnimation = new SrcTransAnimation(prewedding_mBitmapInfo.prewedding_srcRect, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewportRect, -0.4f, 0);
                    break;
                case 2:
                    prewedding_mSrcAnimation = new SrcTransAnimation(prewedding_mBitmapInfo.prewedding_srcRect, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewportRect, 0.4f, 0f);
                    break;
            }
        }
    }

    private float getValue(float from, float to, float progress) {
        return from + (to - from) * progress;
    }
}
