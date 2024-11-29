package com.slideshow.video.opengl;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;


abstract class CanvasTexture extends UploadedTexture {
    protected Canvas prewedding_mCanvas;
    private final Config prewedding_mConfig;

    public CanvasTexture(int width, int height) {
        prewedding_mConfig = Config.ARGB_8888;
        prewedding_setSize(width, height);
        setOpaque(false);
    }

    @Override
    protected Bitmap onGetBitmap() {
        Bitmap bitmap = Bitmap.createBitmap(prewedding_mWidth, prewedding_mHeight, prewedding_mConfig);
        prewedding_mCanvas = new Canvas(bitmap);
        onDraw(prewedding_mCanvas, bitmap);
        return bitmap;
    }

    @Override
    protected void onFreeBitmap(Bitmap bitmap) {
        if (!inFinalizer()) {
            bitmap.recycle();
        }
    }

    protected abstract void onDraw(Canvas canvas, Bitmap backing);
}
