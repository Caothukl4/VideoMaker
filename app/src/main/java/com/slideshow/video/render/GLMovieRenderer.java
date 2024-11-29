package com.slideshow.video.render;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

import java.util.List;

import com.slideshow.video.opengl.FboTexture;
import com.slideshow.video.util.BitmapUtil;
import com.slideshow.video.moviefilter.IMovieFilter;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.MovieSegment;
import com.slideshow.video.segment.WaterMarkSegment;


public abstract class GLMovieRenderer extends MovieRenderer<GLESCanvas> {

    private FboTexture prewedding_mFboTexture;
    private FboTexture prewedding_mFilterTexture;
    protected IMovieFilter prewedding_mMovieFilter;
    private final Object prewedding_mPrepareLock = new Object();
    private final Object prewedding_mSetFilterLock = new Object();
    protected volatile boolean prewedding_mPrepared;
    private volatile OnGLPrepareListener prewedding_mOnGLPrepareListener;
    protected volatile List<MovieSegment<GLESCanvas>> prewedding_mReleaseMovieSegments;

    public GLMovieRenderer() {
    }

    public GLMovieRenderer(GLMovieRenderer movieRenderer) {
        prewedding_mMovieFilter = ((GLMovieRenderer) movieRenderer).prewedding_mMovieFilter;
        if (movieRenderer.prewedding_mCoverSegment instanceof WaterMarkSegment) {
            prewedding_mCoverSegment = ((WaterMarkSegment) movieRenderer.prewedding_mCoverSegment).clone();
        }
    }

    public void prewedding_setMovieFrame(IMovieFilter movieFilter) {
        synchronized (prewedding_mSetFilterLock) {
            prewedding_mMovieFilter = movieFilter;
        }
    }
    public void prewedding_setMovieFilter(IMovieFilter movieFilter) {
        synchronized (prewedding_mSetFilterLock) {
            prewedding_mMovieFilter = movieFilter;
        }
    }

    @Override
    public void prewedding_setMovieViewport(int l, int t, int r, int b) {
        super.prewedding_setMovieViewport(l, t, r, b);
        if (prewedding_mFboTexture != null && (prewedding_mFboTexture.getWidth() != r - l || prewedding_mFboTexture.getHeight() != b - t)) {
            prewedding_initTexture(r - l, b - t);
        }
    }

    private void prewedding_initTexture(int w, int h) {
        if(prewedding_mFboTexture !=null){
            prewedding_mFboTexture.prewedding_release();
        }
        if(prewedding_mFilterTexture !=null){
            prewedding_mFilterTexture.prewedding_release();
        }
        prewedding_mFboTexture = new FboTexture();
        prewedding_mFboTexture.prewedding_setSize(w, h);
        prewedding_mFilterTexture = new FboTexture();
        prewedding_mFilterTexture.prewedding_setSize(w, h);
    }

    protected void prewedding_releaseTextures() {
        if (prewedding_mFboTexture != null) {
            prewedding_mFboTexture.prewedding_release();
            prewedding_mFboTexture = null;
        }
        if (prewedding_mFilterTexture != null) {
            prewedding_mFilterTexture.prewedding_release();
            prewedding_mFilterTexture = null;
        }
    }

    @Override
    public void prewedding_drawMovieFrame(int elapsedTime) {
        synchronized (prewedding_mPrepareLock) {
            prewedding_mPrepared = true;
            if (prewedding_mOnGLPrepareListener != null) {
                final OnGLPrepareListener listener = prewedding_mOnGLPrepareListener;
                prewedding_mOnGLPrepareListener = null;
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        listener.onGLPrepared();
                    }
                });
            }
        }
        if(prewedding_mReleaseMovieSegments !=null){
            prewedding_releaseSegments(prewedding_mReleaseMovieSegments);
            prewedding_mReleaseMovieSegments = null;
        }
        if (prewedding_mMovieFilter == null) {
            super.prewedding_drawMovieFrame(elapsedTime);
            return;
        }

        if (prewedding_mFboTexture == null || prewedding_mFilterTexture == null) {
            prewedding_initTexture(prewedding_mViewportRect.width(), prewedding_mViewportRect.height());
        }
        int[] curFb = new int[1];
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, curFb, 0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, prewedding_mFboTexture.prewedding_getFrameBuffer());
        super.prewedding_drawMovieFrame(elapsedTime);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, curFb[0]);

        prewedding_mPainter.unbindArrayBuffer();
        synchronized (prewedding_mSetFilterLock) {
            if (prewedding_mMovieFilter != null) {
                prewedding_mMovieFilter.doFilter(prewedding_mPhotoMovie, elapsedTime, prewedding_mFboTexture, prewedding_mFilterTexture);
            }
        }
        prewedding_mPainter.rebindArrayBuffer();

        prewedding_mPainter.drawTexture(prewedding_mFilterTexture, 0, 0, prewedding_mViewportRect.width(), prewedding_mViewportRect.height());
    }


    protected void prewedding_releaseGLResources() {
        List<MovieSegment<GLESCanvas>> movieSegments = (prewedding_mPhotoMovie ==null || prewedding_mPhotoMovie.prewedding_getMovieSegments()==null)?null: prewedding_mPhotoMovie.prewedding_getMovieSegments();
        prewedding_releaseSegments(movieSegments);
        prewedding_releaseCoverSegment();
        prewedding_releaseTextures();
        if (prewedding_mMovieFilter != null) {
            prewedding_mMovieFilter.release();
        }
        prewedding_mPainter.deleteRecycledResources();
        if (prewedding_mOnReleaseListener != null) {
            prewedding_mOnReleaseListener.onRelease();
        }
    }

    @Override
    public void release(List<MovieSegment<GLESCanvas>> movieSegments) {
        prewedding_mReleaseMovieSegments = movieSegments;
    }

    protected void prewedding_releaseSegments(List<MovieSegment<GLESCanvas>> movieSegments) {
        for(MovieSegment<GLESCanvas> segment:movieSegments){
            segment.enableRelease(true);
            segment.release();
        }
        if(prewedding_mPainter !=null) {
            prewedding_mPainter.deleteRecycledResources();
        }
    }

    public void prewedding_checkGLPrepared(OnGLPrepareListener onGLPrepareListener) {
        synchronized (prewedding_mPrepareLock) {
            if (prewedding_mPrepared) {
                onGLPrepareListener.onGLPrepared();
            } else {
                prewedding_mOnGLPrepareListener = onGLPrepareListener;
            }
        }
    }

    public boolean isPrepared() {
        return prewedding_mPrepared;
    }

    private void runOnUiThread(Runnable r) {
        new Handler(Looper.getMainLooper()).post(r);
    }

    public IMovieFilter getMovieFilter() {
        return prewedding_mMovieFilter;
    }

    public void setWaterMark(Bitmap bitmap, RectF dstRect, float alpha) {
        if (bitmap == null || dstRect == null) {
            return;
        }
        if (prewedding_mCoverSegment == null || !(prewedding_mCoverSegment instanceof WaterMarkSegment)) {
            prewedding_mCoverSegment = new WaterMarkSegment();
        }
        ((WaterMarkSegment) prewedding_mCoverSegment).setWaterMark(bitmap, dstRect, alpha);
        if (prewedding_mViewportRect != null && prewedding_mViewportRect.width() > 0) {
            prewedding_mCoverSegment.setViewport(prewedding_mViewportRect.left, prewedding_mViewportRect.top, prewedding_mViewportRect.right, prewedding_mViewportRect.bottom);
        }
    }

    public void setWaterMark(String text, int textSize, int textColor, int x, int y) {
        if (TextUtils.isEmpty(text)) {
            return;
        }
        if (prewedding_mCoverSegment == null || !(prewedding_mCoverSegment instanceof WaterMarkSegment)) {
            prewedding_mCoverSegment = new WaterMarkSegment();
        }
        Bitmap bitmap = BitmapUtil.generateBitmap(text, textSize, textColor);
        ((WaterMarkSegment) prewedding_mCoverSegment).setWaterMark(bitmap, new RectF(x, y, x + bitmap.getWidth(), y + bitmap.getHeight()), 1f);
        if (prewedding_mViewportRect != null && prewedding_mViewportRect.width() > 0) {
            prewedding_mCoverSegment.setViewport(prewedding_mViewportRect.left, prewedding_mViewportRect.top, prewedding_mViewportRect.right, prewedding_mViewportRect.bottom);
        }
    }

    public interface OnGLPrepareListener {
        void onGLPrepared();
    }
}
