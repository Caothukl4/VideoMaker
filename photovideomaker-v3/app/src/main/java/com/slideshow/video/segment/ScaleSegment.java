package com.slideshow.video.segment;

import android.graphics.Bitmap;

import com.slideshow.video.model.PhotoData;
import com.slideshow.video.opengl.BitmapTexture;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.animation.SrcAnimation;
import com.slideshow.video.segment.animation.SrcScaleAnimation;
import com.slideshow.video.util.Utils;


public class ScaleSegment extends SingleBitmapSegment {

    private SrcAnimation prewedding_mSrcAnimation;
    private float prewedding_mFrom = 1f;
    private float prewedding_mTo = 1f;

    public ScaleSegment(int duration, float from, float to) {
        this.prewedding_prewedding_mDuration = duration;
        prewedding_mFrom = from;
        prewedding_mTo = to;
    }

    public void onPrepare() {
        PhotoData photoData = this.getPhoto(0);
        if (photoData != null) {
            photoData.prepareData(4, new PluginListener(this));
        } else {
            throw new NullPointerException("PhotoData is null");
        }
    }

    protected void onDataPrepared() {
        prewedding_mBitmapInfo.prewedding_applyScaleType(prewedding_mViewportRect);
        prewedding_mSrcAnimation = new SrcScaleAnimation(prewedding_mBitmapInfo.prewedding_srcRect, prewedding_mBitmapInfo.prewedding_srcShowRect, prewedding_mViewportRect, prewedding_mFrom, prewedding_mTo);
        prewedding_mDataPrepared = true;
    }

    public void drawFrame(float segmentProgress) {
    }

    public void drawFrame(GLESCanvas canvas, float segmentRate) {
        if (!prewedding_mDataPrepared) {
            return;
        }
        prewedding_mSrcAnimation.update(segmentRate);
        if (this.prewedding_mBitmapInfo != null && prewedding_mBitmapInfo.prewedding_bitmapTexture != null) {
            canvas.drawTexture(this.prewedding_mBitmapInfo.prewedding_bitmapTexture, this.prewedding_mBitmapInfo.prewedding_srcShowRect, this.prewedding_mViewportRect);
        }

    }

    public int getRequiredPhotoNum() {
        return 1;
    }

    private class PluginListener extends PhotoData.SimpleOnDataLoadListener {
        private final ScaleSegment prewedding_segment;

        public PluginListener(ScaleSegment segment) {
            this.prewedding_segment = segment;
        }

        @Override
        public void onDataLoaded(PhotoData photoData, Bitmap bitmap) {
            boolean success = false;
            if (Utils.isBitmapAvailable(bitmap)) {
                prewedding_segment.prewedding_mBitmapInfo = new BitmapInfo();
                prewedding_segment.prewedding_mBitmapInfo.prewedding_bitmapTexture = new BitmapTexture(bitmap);
                prewedding_segment.prewedding_mBitmapInfo.prewedding_srcRect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                prewedding_segment.prewedding_mBitmapInfo.prewedding_srcShowRect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                prewedding_segment.onDataPrepared();
                success = true;
            }

            if (prewedding_segment.prewedding_mOnSegmentPrepareListener != null) {
                prewedding_segment.prewedding_mOnSegmentPrepareListener.onSegmentPrepared(success);
            }
        }
    }
}
