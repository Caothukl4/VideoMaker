package com.slideshow.video.segment;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;

import com.slideshow.video.filter.MovieFilter;
import com.slideshow.video.filter.OldMovieFilter;
import com.slideshow.video.model.PhotoData;
import com.slideshow.video.opengl.BitmapTexture;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.util.Utils;

/**
 * Created by huangwei on 2015/5/25.
 */
public class TestMovieSegment extends GLMovieSegment {

    private BitmapTexture prewedding_mBitmapTexture;
    private final MovieFilter prewedding_movieFilter;

    public TestMovieSegment(int i) {
        prewedding_prewedding_mDuration = 2200;
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(Color.RED);
        textPaint.setTextSize(88);
        prewedding_movieFilter = new OldMovieFilter();
    }

    private final RectF prewedding_mSrcRect = new RectF();
    private final RectF prewedding_mDstRect = new RectF();

    private int getRanColor() {
        int[] colors = new int[]{Color.BLUE, Color.RED, Color.DKGRAY, Color.GREEN, Color.YELLOW, Color.MAGENTA, Color.WHITE};
        int i = (int) (Math.random() * colors.length);
        return colors[i];
    }

    @Override
    protected boolean checkPrepared() {
        return prewedding_mBitmapTexture !=null && prewedding_mBitmapTexture.isLoaded();
    }

    @Override
    public void onPrepare() {
        PhotoData photoData = getPhoto(0);
        if (photoData != null) {
            photoData.prepareData(PhotoData.STATE_BITMAP, new PhotoData.SimpleOnDataLoadListener() {
                @Override
                public void onDataLoaded(PhotoData photoData, Bitmap bitmap) {
                    boolean success = false;
                    onDataPrepared();
                    if (Utils.isBitmapAvailable(bitmap)) {
                        prewedding_mBitmapTexture = new BitmapTexture(bitmap);
                        prewedding_mSrcRect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        success = true;
                    }
                    if (prewedding_mOnSegmentPrepareListener != null) {
                        prewedding_mOnSegmentPrepareListener.onSegmentPrepared(success);
                    }
                }
            });
        }
    }

    @Override
    protected void onDataPrepared() {

    }

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentRate) {
        prewedding_mDstRect.set(0, 0, prewedding_mViewportRect.width(), prewedding_mViewportRect.height());
        if (!prewedding_mBitmapTexture.isLoaded()) {
            prewedding_mBitmapTexture.updateContent(canvas);
        }
        Rect rect = new Rect();
        rect.set((int) prewedding_mSrcRect.left, (int) prewedding_mSrcRect.top, (int) prewedding_mSrcRect.right, (int) prewedding_mSrcRect.bottom);
        canvas.unbindArrayBuffer();
        prewedding_movieFilter.drawFrame(segmentRate, prewedding_mBitmapTexture.getId(), rect, prewedding_mSrcRect, prewedding_mDstRect);
        canvas.rebindArrayBuffer();
    }

    @Override
    public int getRequiredPhotoNum() {
        return 1;
    }

    @Override
    public void setViewport(int l, int t, int r, int b) {
        super.setViewport(l, t, r, b);
        prewedding_movieFilter.setViewport(l, t, r, b);
        prewedding_movieFilter.init();
    }

    @Override
    public void onRelease() {
        if (prewedding_mBitmapTexture != null) {
            prewedding_mBitmapTexture.recycle();
        }
    }
}
