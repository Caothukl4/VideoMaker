package com.slideshow.video.segment;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.opengl.GLES20;

import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;

import com.slideshow.video.PhotoMovie;
import com.slideshow.video.model.PhotoData;
import com.slideshow.video.segment.strategy.ReallocStrategy;
import com.slideshow.video.segment.strategy.RetryStrategy;


public abstract class MovieSegment<T> {

    protected boolean IS_DURATION_VARIABLE = false;

    protected PhotoMovie prewedding_mPhotoMovie;

    private final List<PhotoData> prewedding_mAllocatedPhotos = new ArrayList<PhotoData>();

    protected List<PhotoData> prewedding_mPhotos = new ArrayList<PhotoData>();

    protected int prewedding_prewedding_mDuration;

    protected RectF prewedding_mViewportRect = new RectF();

    protected OnSegmentPrepareListener prewedding_mOnSegmentPrepareListener;

    protected boolean prewedding_mDataPrepared;


    private boolean prewedding_mEnableRelease = true;

    protected RetryStrategy prewedding_mRetryStrategy = new ReallocStrategy();

    public void setPhotoMovie(PhotoMovie photoMovie) {
        prewedding_mPhotoMovie = photoMovie;
    }

    public int getDuration() {
        return prewedding_prewedding_mDuration;
    }

    public MovieSegment prewedding_setDuration(int duration) {
        prewedding_prewedding_mDuration = duration;
        return this;
    }

    public final void prepare() {
        if (checkPrepared()) {
            if (prewedding_mOnSegmentPrepareListener != null) {
                prewedding_mOnSegmentPrepareListener.onSegmentPrepared(true);
            }
            return;
        }
        prewedding_checkPhotoData();
        onPrepare();
        if (IS_DURATION_VARIABLE) {
            prewedding_mPhotoMovie.prewedding_calcuDuration();
        }
    }


    protected abstract boolean checkPrepared();

    public boolean isVariableDuration() {
        return IS_DURATION_VARIABLE;
    }


    protected void prewedding_checkPhotoData() {
        if (prewedding_mAllocatedPhotos == null || prewedding_mAllocatedPhotos.size() == 0) {
            return;
        }
        boolean allLocal = true;
        for (PhotoData photoData : prewedding_mAllocatedPhotos) {
            if (photoData.getState() < PhotoData.STATE_LOCAL) {
                allLocal = false;
                break;
            }
        }
        prewedding_mPhotos.clear();
        if (allLocal) {
            prewedding_mPhotos.addAll(prewedding_mAllocatedPhotos);
        } else {
            prewedding_mPhotos.addAll(prewedding_mRetryStrategy.getAvailableData(prewedding_mPhotoMovie, this));
        }
    }


    protected abstract void onPrepare();


    protected abstract void onDataPrepared();

    public abstract void drawFrame(T painter, float segmentProgress);

    public void setViewport(int l, int t, int r, int b) {
        prewedding_mViewportRect.set(l, t, r, b);
    }

    public List<PhotoData> getAllocatedPhotos() {
        return prewedding_mAllocatedPhotos;
    }

    public void allocPhotos(List<PhotoData> photos) {
        this.prewedding_mAllocatedPhotos.clear();
        prewedding_mAllocatedPhotos.addAll(photos);
    }

    public PhotoData getPhoto(int i) {
        return i >= 0 && i < prewedding_mPhotos.size() ? prewedding_mPhotos.get(i) : null;
    }


    public boolean prewedding_showNextAsBackground() {
        return false;
    }


    public abstract int getRequiredPhotoNum();

    public final void release() {
        if (!prewedding_mEnableRelease) {
            return;
        }
        onRelease();
    }

    public final void enableRelease(boolean enableRelease) {
        prewedding_mEnableRelease = enableRelease;
    }

    protected abstract void onRelease();


    public void prewedding_onSegmentEnd() {
    }

    public void setOnSegmentPrepareListener(OnSegmentPrepareListener l) {
        prewedding_mOnSegmentPrepareListener = l;
    }

    public interface OnSegmentPrepareListener {
        void onSegmentPrepared(boolean success);
    }

    public Bitmap captureBitmap() throws OutOfMemoryError {
        int width = (int) prewedding_mViewportRect.width();
        int height = (int) prewedding_mViewportRect.height();

        final IntBuffer pixelBuffer = IntBuffer.allocate(width * height);
        GLES20.glReadPixels(0, 0, width, height, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, pixelBuffer);
        int[] pixelArray = pixelBuffer.array();
        final int[] pixelMirroredArray = new int[width * height];

        for (int i = 0; i < height; i++) {
            if (width >= 0)
                System.arraycopy(pixelArray, i * width, pixelMirroredArray, (height - i - 1) * width, width);
        }

        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmap.copyPixelsFromBuffer(IntBuffer.wrap(pixelMirroredArray));
        return bitmap;
    }
}
