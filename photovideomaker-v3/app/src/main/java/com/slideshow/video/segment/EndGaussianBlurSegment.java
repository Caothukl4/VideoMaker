package com.slideshow.video.segment;

import android.graphics.Bitmap;

import com.slideshow.video.opengl.BitmapTexture;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.VideoMakerlayer.GaussianBlurLayer;
import com.slideshow.video.util.AppResources;
import com.slideshow.video.util.stackblur.StackBlurManager;


public class EndGaussianBlurSegment extends GLMovieSegment {

    private MovieSegment prewedding_mPreSegment;
    private BitmapInfo prewedding_mBluredBitmapInfo;

    public EndGaussianBlurSegment(int duration) {
        super();
        prewedding_setDuration(duration);
    }

    @Override
    protected boolean checkPrepared() {
        return prewedding_mBluredBitmapInfo != null && prewedding_mBluredBitmapInfo.prewedding_isTextureAvailable();
    }

    @Override
    public void onPrepare() {
        prewedding_mPreSegment = prewedding_mPhotoMovie.getSegmentPicker().prewedding_getPreSegment(this);
        if (prewedding_mPreSegment != null) {
            prewedding_mPreSegment.enableRelease(false);
        }
    }

    @Override
    protected void onDataPrepared() {

    }

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentProgress) {
        if (prewedding_mPreSegment == null) {
            return;
        }
        prewedding_mPreSegment.drawFrame(canvas, 1);

        if (prewedding_mBluredBitmapInfo == null) {
            initBluredTexture();
        }

        if (prewedding_mBluredBitmapInfo.prewedding_bitmapTexture != null) {
            canvas.drawMixed(prewedding_mBluredBitmapInfo.prewedding_bitmapTexture, 0, 1 - segmentProgress, prewedding_mBluredBitmapInfo.prewedding_srcShowRect, prewedding_mViewportRect);
        }
    }

    @Override
    public int getRequiredPhotoNum() {
        return 0;
    }

    @Override
    protected void onRelease() {
        if (prewedding_mPreSegment != null) {
            prewedding_mPreSegment.enableRelease(true);
            prewedding_mPreSegment.release();
            prewedding_mPreSegment = null;
        }
    }

    @Override
    public void prewedding_onSegmentEnd() {
        super.prewedding_onSegmentEnd();
    }

    private void initBluredTexture() {
        BitmapTexture prewedding_bitmapTexture = null;
        Bitmap prewedding_bluredBitmap = null;
        try {
            Bitmap bitmap = captureBitmap();
            StackBlurManager manager = new StackBlurManager(bitmap, 0.25f);
            float blurRadius = AppResources.getInstance().prewedding_getAppDensity() * GaussianBlurLayer.BLUR_RADIUS_DEFAULT;
            prewedding_bluredBitmap = manager.process((int) (blurRadius * 0.25f));
            prewedding_bitmapTexture = new BitmapTexture(prewedding_bluredBitmap);
            prewedding_bitmapTexture.setOpaque(false);

        } catch (OutOfMemoryError e) {
            e.printStackTrace();
        }

        prewedding_mBluredBitmapInfo = new BitmapInfo();
        prewedding_mBluredBitmapInfo.prewedding_bitmapTexture = prewedding_bitmapTexture;
        if (prewedding_bluredBitmap != null) {
            prewedding_mBluredBitmapInfo.prewedding_srcRect.set(0, 0, prewedding_bluredBitmap.getWidth(), prewedding_bluredBitmap.getHeight());
            prewedding_mBluredBitmapInfo.prewedding_srcShowRect.set(prewedding_mBluredBitmapInfo.prewedding_srcRect);
        }
    }
}
