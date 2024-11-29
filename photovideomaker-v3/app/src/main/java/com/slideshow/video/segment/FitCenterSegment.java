package com.slideshow.video.segment;

import android.graphics.Matrix;
import android.graphics.RectF;

import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.util.PhotoUtil;
import com.slideshow.video.util.ScaleType;


public class FitCenterSegment extends SingleBitmapSegment {

    private final Matrix prewedding_mScaleMatrix = new Matrix();
    protected RectF prewedding_mDstRect = new RectF();
    protected RectF prewedding_mScaleRect = new RectF();
    private int prewedding_mBackgroundColor;

    public FitCenterSegment(int duration) {
        super(duration);
        prewedding_mDefaultScaleType = ScaleType.FIT_CENTER;
    }

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentProgress) {
        if (!prewedding_mDataPrepared) {
            return;
        }
        drawBackground(canvas);
        drawContent(canvas, 1f);
    }

    protected void drawBackground(GLESCanvas canvas) {
        if (prewedding_mBackgroundColor != 0) {
            canvas.fillRect(0, 0, prewedding_mViewportRect.width(), prewedding_mViewportRect.height(), prewedding_mBackgroundColor);
        }
    }

    protected void drawContent(GLESCanvas canvas, float scale) {
        if (prewedding_mBitmapInfo != null && prewedding_mBitmapInfo.prewedding_makeTextureAvailable(canvas)) {
            if (scale != 1f) {
                prewedding_mScaleMatrix.setScale(scale, scale, prewedding_mDstRect.centerX(), prewedding_mDstRect.centerY());
                prewedding_mScaleMatrix.mapRect(prewedding_mScaleRect, prewedding_mDstRect);
                canvas.drawTexture(prewedding_mBitmapInfo.prewedding_bitmapTexture, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mScaleRect);
            } else {
                canvas.drawTexture(prewedding_mBitmapInfo.prewedding_bitmapTexture, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mDstRect);
            }
        }
    }

    @Override
    public void setViewport(int l, int t, int r, int b) {
        super.setViewport(l, t, r, b);
        prewedding_calDstRect();
    }

    @Override
    protected void onDataPrepared() {
        super.onDataPrepared();
        prewedding_calDstRect();
    }

    private void prewedding_calDstRect() {
        if (prewedding_mBitmapInfo == null || prewedding_mViewportRect.width() == 0 || prewedding_mViewportRect.height() == 0) {
            return;
        }
        PhotoUtil.getFitCenterRect(prewedding_mDstRect, (int) prewedding_mBitmapInfo.prewedding_srcShowRect.width(), (int) prewedding_mBitmapInfo.prewedding_srcShowRect.height(), (int) prewedding_mViewportRect.width(), (int) prewedding_mViewportRect.height());
    }

    public FitCenterSegment setBackgroundColor(int prewedding_backgroundColor) {
        prewedding_mBackgroundColor = prewedding_backgroundColor;
        return this;
    }

    @Override
    public void onRelease() {
        super.onRelease();
    }

    public RectF getDstRect() {
        return prewedding_mDstRect;
    }

    int getBackgroundColor() {
        return prewedding_mBackgroundColor;
    }
}
