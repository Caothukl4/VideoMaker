package com.slideshow.video.segment.VideoMakerlayer;

import android.graphics.Bitmap;

import java.util.List;

import com.slideshow.video.util.stackblur.StackBlurManager;
import com.slideshow.video.opengl.BitmapTexture;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.BitmapInfo;
import com.slideshow.video.util.AppResources;


public class GaussianBlurLayer extends MovieLayer {
    public static final int BLUR_RADIUS_DEFAULT = 10;
    private BitmapInfo prewedding_mBitmapInfo;
    private BitmapInfo prewedding_mBluredBitmapInfo;

    private float prewedding_mBlurRadius = 10;

    @Override
    public void prewedding_drawFrame(GLESCanvas canvas, float progress) {
        if (prewedding_mBitmapInfo != null && prewedding_mBluredBitmapInfo != null) {
            canvas.drawTexture(prewedding_mBitmapInfo.prewedding_bitmapTexture, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewprotRect);
            canvas.drawMixed(prewedding_mBluredBitmapInfo.prewedding_bitmapTexture, 0, 1 - progress, prewedding_mBluredBitmapInfo.prewedding_srcShowRect, prewedding_mViewprotRect);
        }
    }

    @Override
    public int prewedding_getRequiredPhotoNum() {
        return 1;
    }

    @Override
    public void prepare() {

    }

    @Override
    public void release() {

    }

    @Override
    public void prewedding_allocPhotos(List<BitmapInfo> bitmapInfos) {
        super.prewedding_allocPhotos(bitmapInfos);
        if (bitmapInfos != null && bitmapInfos.size() > 0) {
            prewedding_mBitmapInfo = bitmapInfos.get(0);
        }

        if (prewedding_mBitmapInfo != null) {
            prewedding_mBlurRadius = BLUR_RADIUS_DEFAULT * AppResources.getInstance().prewedding_getAppDensity() + 0.5f;
            Bitmap bitmap = prewedding_mBitmapInfo.prewedding_bitmapTexture.getBitmap();
            StackBlurManager manager = new StackBlurManager(bitmap, 0.125f);
            Bitmap bluredBitmap = manager.process((int) (prewedding_mBlurRadius * 0.125f));
            prewedding_mBluredBitmapInfo = new BitmapInfo();
            prewedding_mBluredBitmapInfo.prewedding_bitmapTexture = new BitmapTexture(bluredBitmap);
            prewedding_mBluredBitmapInfo.prewedding_bitmapTexture.setOpaque(false);
            prewedding_mBluredBitmapInfo.prewedding_srcRect.set(0, 0, bluredBitmap.getWidth(), bluredBitmap.getHeight());
            prewedding_mBluredBitmapInfo.prewedding_applyScaleType(prewedding_mViewprotRect);
        }
    }

    @Override
    public void prewedding_setViewprot(int l, int t, int r, int b) {
        super.prewedding_setViewprot(l, t, r, b);
        if (prewedding_mBluredBitmapInfo != null) {
            prewedding_mBluredBitmapInfo.prewedding_applyScaleType(prewedding_mViewprotRect);
        }
    }
}
