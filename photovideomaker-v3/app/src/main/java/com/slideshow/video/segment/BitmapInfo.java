package com.slideshow.video.segment;

import android.graphics.Rect;
import android.graphics.RectF;

import com.slideshow.video.opengl.BitmapTexture;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.util.PhotoUtil;
import com.slideshow.video.util.ScaleType;


public class BitmapInfo {
    public BitmapTexture prewedding_bitmapTexture;
    public Rect prewedding_srcRect = new Rect();
    public RectF prewedding_srcShowRect = new RectF();
    public ScaleType prewedding_scaleType = ScaleType.CENTER_CROP;

    public void prewedding_applyScaleType(RectF dstRect) {
        if (dstRect == null || dstRect.width() <= 0 || dstRect.height() <= 0) {
            prewedding_srcShowRect.set(prewedding_srcRect);
        }

        switch (prewedding_scaleType){
            case CENTER_CROP:
                prewedding_srcShowRect.set(PhotoUtil.getCroppedRect(null,
                        prewedding_srcRect.width(),
                        prewedding_srcRect.height(),
                        dstRect.width(),
                        dstRect.height()));
                break;
            case FIT_XY:
            case FIT_CENTER:
                prewedding_srcShowRect.set(prewedding_srcRect);
                break;
        }
    }

    public boolean prewedding_isTextureAvailable() {
        return prewedding_bitmapTexture != null && prewedding_bitmapTexture.isLoaded();
    }


    public boolean prewedding_makeTextureAvailable(GLESCanvas canvas) {
        if (prewedding_bitmapTexture == null) {
            return false;
        }
        if (prewedding_bitmapTexture.isLoaded()) {
            return true;
        }
        prewedding_bitmapTexture.updateContent(canvas);
        return prewedding_bitmapTexture.isLoaded();
    }
}
