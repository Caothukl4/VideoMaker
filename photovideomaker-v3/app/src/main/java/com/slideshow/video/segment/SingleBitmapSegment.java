package com.slideshow.video.segment;

import android.graphics.Bitmap;

import com.slideshow.video.model.ErrorReason;
import com.slideshow.video.model.PhotoData;
import com.slideshow.video.opengl.BitmapTexture;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.util.ScaleType;
import com.slideshow.video.util.Utils;
import com.slideshow.video.util._MLog;


public class SingleBitmapSegment extends GLMovieSegment {

    protected static final String TAG = "SingleBitmapSegment";
    protected volatile BitmapInfo prewedding_mBitmapInfo;
    protected ScaleType prewedding_mDefaultScaleType = ScaleType.CENTER_CROP;

    public SingleBitmapSegment() {
    }

    public SingleBitmapSegment(int duration) {
        prewedding_prewedding_mDuration = duration;
    }

    @Override
    public void onPrepare() {
        PhotoData photoData = getPhoto(0);
        if (photoData != null) {
            photoData.prepareData(PhotoData.STATE_BITMAP, new PhotoData.SimpleOnDataLoadListener() {
                @Override
                public void onDataLoaded(PhotoData photoData, Bitmap bitmap) {
                    if (Utils.isBitmapAvailable(bitmap)) {
                        BitmapTexture bitmapTexture = new BitmapTexture(bitmap);
                        prewedding_mBitmapInfo = new BitmapInfo();
                        prewedding_mBitmapInfo.prewedding_scaleType = prewedding_mDefaultScaleType;
                        prewedding_mBitmapInfo.prewedding_bitmapTexture = bitmapTexture;
                        prewedding_mBitmapInfo.prewedding_srcRect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        prewedding_mBitmapInfo.prewedding_srcShowRect.set(prewedding_mBitmapInfo.prewedding_srcRect);
                        onDataPrepared();
                    }
                    if (prewedding_mOnSegmentPrepareListener != null) {
                        prewedding_mOnSegmentPrepareListener.onSegmentPrepared(true);
                    }
                }

                @Override
                public void onError(PhotoData photoData, ErrorReason errorReason) {
                    if (prewedding_mOnSegmentPrepareListener != null) {
                        prewedding_mOnSegmentPrepareListener.onSegmentPrepared(false);
                    }
                }
            });
        } else {
            _MLog.e(TAG, "available photoData is null,segment:" + this);
        }
    }

    @Override
    protected void onDataPrepared() {
        prewedding_mDataPrepared = true;
        if (prewedding_mBitmapInfo != null) {
            prewedding_mBitmapInfo.prewedding_applyScaleType(prewedding_mViewportRect);
        }
    }

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentRate) {
        if (!prewedding_mDataPrepared) {
            return;
        }
        if (prewedding_mBitmapInfo != null && prewedding_mBitmapInfo.prewedding_makeTextureAvailable(canvas)) {
            canvas.drawTexture(prewedding_mBitmapInfo.prewedding_bitmapTexture, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewportRect);
        }
    }

    @Override
    public int getRequiredPhotoNum() {
        return 1;
    }

    @Override
    public void onRelease() {
        if (prewedding_mBitmapInfo != null && prewedding_mBitmapInfo.prewedding_bitmapTexture != null) {
            prewedding_mBitmapInfo.prewedding_bitmapTexture.recycle();
        }
        prewedding_mBitmapInfo = null;
    }

    @Override
    public void setViewport(int l, int t, int r, int b) {
        super.setViewport(l, t, r, b);
        if (prewedding_mBitmapInfo != null) {
            prewedding_mBitmapInfo.prewedding_applyScaleType(prewedding_mViewportRect);
        }
    }

    @Override
    protected boolean checkPrepared() {
        return prewedding_mBitmapInfo != null && prewedding_mBitmapInfo.prewedding_isTextureAvailable();
    }

    public BitmapInfo getBitmapInfo() {
        return prewedding_mBitmapInfo;
    }
}
