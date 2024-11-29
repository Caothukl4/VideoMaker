package com.slideshow.video.segment.VideoMakerlayer;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;

import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.BitmapInfo;
import com.slideshow.video.segment.animation.DstAnimation;
import com.slideshow.video.segment.animation.DstTransAnimation;
import com.slideshow.video.segment.animation.SrcAnimation;
import com.slideshow.video.segment.animation.SrcLeftRightAnimation;
import com.slideshow.video.segment.animation.SrcScaleAnimation;


public class ScaleTransLayer extends MovieLayer {

    private SrcAnimation prewedding_mSrcAnimation;
    private DstAnimation prewedding_mTransAnimation;
    private final float prewedding_mFrom;
    private final float prewedding_mTo;
    private float prewedding_mScaleRate = 0.5f;
    private BitmapInfo prewedding_mBitmapInfo;


    private static final float TRANS_RATE = 1.2f;

    public ScaleTransLayer(float from, float to) {
        prewedding_mFrom = from;
        prewedding_mTo = to;
    }

    public void setScaleRate(float scaleRate) {
        prewedding_mScaleRate = scaleRate;
    }

    @Override
    public void prewedding_drawFrame(GLESCanvas canvas, float progress) {
        if (prewedding_mSrcAnimation == null || prewedding_mBitmapInfo == null || prewedding_mBitmapInfo.prewedding_bitmapTexture == null) {
            return;
        }
        if (progress < prewedding_mScaleRate) {
            prewedding_mSrcAnimation.update(progress * prewedding_mScaleRate);
            canvas.drawTexture(prewedding_mBitmapInfo.prewedding_bitmapTexture, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewprotRect);
        } else {
            progress = (progress - prewedding_mScaleRate) / (1 - prewedding_mScaleRate);
            canvas.drawTexture(prewedding_mBitmapInfo.prewedding_bitmapTexture, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mTransAnimation.update(progress));
        }
    }

    @Override
    public int prewedding_getRequiredPhotoNum() {
        return 1;
    }

    @Override
    public void prepare() {
        prewedding_mBitmapInfo = (prewedding_mBitmapInfos != null && prewedding_mBitmapInfos.size() > 0) ? prewedding_mBitmapInfos.get(0) : null;
        if (prewedding_mBitmapInfo != null) {
            Bitmap bitmap = prewedding_mBitmapInfo.prewedding_bitmapTexture.getBitmap();
            float whRate = bitmap.getWidth() / (float) bitmap.getHeight();
            if (whRate > TRANS_RATE) {
                prewedding_mSrcAnimation = new SrcLeftRightAnimation(prewedding_mBitmapInfo.prewedding_srcRect, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewprotRect);
            } else {
                prewedding_mSrcAnimation = new SrcScaleAnimation(prewedding_mBitmapInfo.prewedding_srcRect, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewprotRect, prewedding_mFrom, prewedding_mTo);
            }
            prewedding_mSrcAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        }
    }

    @Override
    public void release() {

    }

    @Override
    public void prewedding_setViewprot(int l, int t, int r, int b) {
        super.prewedding_setViewprot(l, t, r, b);
        if (prewedding_mTransAnimation == null) {
            prewedding_mTransAnimation = getRandomTransAnimation(prewedding_mViewprotRect);
            prewedding_mTransAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        } else {
            prewedding_mTransAnimation.updateDstRect(prewedding_mViewprotRect);
        }
        if (prewedding_mSrcAnimation != null) {
            prewedding_mSrcAnimation.updateDstRect(prewedding_mViewprotRect);
        }
    }

    private DstTransAnimation getRandomTransAnimation(RectF dstRect) {
        int i = (int) (Math.random() * 4);
        switch (i) {
            case 0:
                return new DstTransAnimation(dstRect, 1, 0);
            case 1:
                return new DstTransAnimation(dstRect, -1, 0);
            case 2:
                return new DstTransAnimation(dstRect, 0, 1);
            case 3:
                return new DstTransAnimation(dstRect, 0, -1);
            default:
                return null;

        }
    }
}
