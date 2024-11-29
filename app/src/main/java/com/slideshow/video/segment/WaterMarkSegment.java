package com.slideshow.video.segment;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;

import com.slideshow.video.opengl.BitmapTexture;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.util.ScaleType;

/**
 * Created by huangwei on 2018/10/26.
 */
public class WaterMarkSegment extends SingleBitmapSegment implements Cloneable{

    private Bitmap mBitmap;
    private RectF mDstRect;
    private float mAlpha;

    public void setWaterMark(Bitmap bitmap, RectF dstRect,float alpha) {
        mBitmap = bitmap;
        mDstRect = new RectF(dstRect);
        mAlpha = alpha;
        synchronized (this) {
            prewedding_mBitmapInfo = null;
        }
    }

    @Override
    public void onPrepare() {
        onDataPrepared();
    }

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentRate) {
        synchronized (this) {
            if (prewedding_mBitmapInfo == null && mBitmap != null && mDstRect != null) {
                BitmapTexture bitmapTexture = new BitmapTexture(mBitmap);
                bitmapTexture.setOpaque(false);
                prewedding_mBitmapInfo = new BitmapInfo();
                prewedding_mBitmapInfo.prewedding_srcRect = new Rect(0, 0, mBitmap.getWidth(), mBitmap.getHeight());
                prewedding_mBitmapInfo.prewedding_srcShowRect.set(prewedding_mBitmapInfo.prewedding_srcRect);
                prewedding_mBitmapInfo.prewedding_scaleType = ScaleType.FIT_XY;
                prewedding_mBitmapInfo.prewedding_bitmapTexture = bitmapTexture;
                onDataPrepared();
            }
        }
        if (!prewedding_mDataPrepared) {
            return;
        }
        if (prewedding_mBitmapInfo != null && prewedding_mBitmapInfo.prewedding_makeTextureAvailable(canvas)) {
            canvas.save();
            canvas.setAlpha(mAlpha);
            canvas.drawTexture(prewedding_mBitmapInfo.prewedding_bitmapTexture, prewedding_mBitmapInfo.prewedding_srcShowRect, mDstRect);
            canvas.restore();
        }
    }

    @Override
    public WaterMarkSegment clone(){
        WaterMarkSegment waterMarkSegment = new WaterMarkSegment();
        waterMarkSegment.setWaterMark(mBitmap,mDstRect,mAlpha);
        return waterMarkSegment;
    }
}
