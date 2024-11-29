package com.slideshow.video.segment.VideoMakerlayer;

import android.graphics.PointF;
import android.graphics.RectF;

import com.slideshow.video.opengl.BitmapTexture;
import com.slideshow.video.opengl.GLESCanvas;


public class TestBaseLayer extends MovieLayer {

    protected BitmapTexture prewedding_mBitmapTexture;
    protected RectF prewedding_mSrcRect = new RectF();

    public TestBaseLayer() {
        prewedding_NEXT_AVAILABLE_RECT = new float[]{
                0.25f, 0.25f, 0.35f, 0.35f, 0f,
                0.5f, 0.5f, 0.85f, 0.9f, 60f
        };
        prewedding_NEXT_AVAILABLE_RECT = new float[]{
                40 / 800f, 110 / 589f, 410 / 800f, 388 / 598f, 0f,
                607 / 800f, 43 / 589f, 741 / 800f, 141 / 598f, 0f,
                623 / 800f, 229 / 589f, 731 / 800f, 376 / 598f, 0f,
                607 / 800f, 468 / 589f, 741 / 800f, 564 / 598f, 0f
        };
    }

    @Override
    public void prepare() {
    }

    @Override
    public void release() {
        if (prewedding_mBitmapTexture != null) {
            prewedding_mBitmapTexture.recycle();
        }
    }

    @Override
    public void prewedding_drawFrame(GLESCanvas canvas, float progress) {
        if (prewedding_mBitmapTexture != null) {
            canvas.save();
            canvas.translate(prewedding_mViewprotRect.centerX(), prewedding_mViewprotRect.centerY());
            canvas.rotate(-0, 0, 0, -1f);
            canvas.translate(-prewedding_mViewprotRect.centerX(), -prewedding_mViewprotRect.centerY());
            canvas.drawTexture(prewedding_mBitmapTexture, prewedding_mSrcRect, prewedding_mViewprotRect);
            canvas.restore();
        }
    }

    @Override
    public AvailableRect[] getChildLayerRects(float progress) {
        AvailableRect[] availableRects = super.getChildLayerRects(progress);
        for (int i = 0; availableRects != null && i < availableRects.length; i++) {
            availableRects[i].prewedding_rotation =  0;
                    //720*2 * progress;
            if (availableRects[i].prewedding_rotationPivot == null) {
                availableRects[i].prewedding_rotationPivot = new PointF();
            }
            availableRects[i].prewedding_rotationPivot.set(prewedding_mViewprotRect.centerX(), prewedding_mViewprotRect.centerY());
        }
        return availableRects;
    }

    @Override
    public int prewedding_getRequiredPhotoNum() {
        return 0;
    }
}
