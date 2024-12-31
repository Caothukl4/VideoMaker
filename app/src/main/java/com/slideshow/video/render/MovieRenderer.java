package com.slideshow.video.render;

import android.graphics.Rect;

import java.util.List;

import com.slideshow.video.PhotoMovie;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.MovieSegment;


public abstract class MovieRenderer<T> {
    protected PhotoMovie<T> prewedding_mPhotoMovie;
    protected volatile int prewedding_mElapsedTime;
    protected Rect prewedding_mViewportRect = new Rect();
    protected T prewedding_mPainter;
    protected boolean prewedding_mEnableDraw = true;
    protected OnReleaseListener prewedding_mOnReleaseListener;
    protected MovieSegment<T> prewedding_mCurrentSegment;

    protected MovieSegment<T> prewedding_mCoverSegment;

    public MovieRenderer() {
    }

    public abstract void drawFrame(int elapsedTime);

    public MovieRenderer<T> setPainter(T painter) {
        prewedding_mPainter = painter;
        return this;
    }

    public void prewedding_drawMovieFrame(int elapsedTime) {
        if (prewedding_mPhotoMovie == null || !prewedding_mEnableDraw) {
            return;
        }
        PhotoMovie.prewedding_SegmentPicker<T> segmentPicker = prewedding_mPhotoMovie.getSegmentPicker();
        MovieSegment<T> movieSegment = segmentPicker.pickCurrentSegment(elapsedTime);
        if (movieSegment != null) {
            float segmentProgress = segmentPicker.prewedding_getSegmentProgress(movieSegment, elapsedTime);
            if (movieSegment.prewedding_showNextAsBackground()) {
                MovieSegment<T> nextSegment = segmentPicker.getNextSegment(elapsedTime);
                if (nextSegment != null && nextSegment != movieSegment) {
                    nextSegment.drawFrame(prewedding_mPainter, 0);
                }
            }
            movieSegment.drawFrame(prewedding_mPainter, segmentProgress);
            prewedding_mCurrentSegment = movieSegment;

        }


        if(prewedding_mCoverSegment !=null && prewedding_mPainter instanceof GLESCanvas){
            prewedding_mCoverSegment.drawFrame(prewedding_mPainter,0);
        }
    }

    public void prewedding_releaseCoverSegment() {
        if(prewedding_mCoverSegment !=null){
            prewedding_mCoverSegment.release();
        }
    }

    public void prewedding_setMovieViewport(int l, int t, int r, int b) {
        if (prewedding_mPhotoMovie != null) {
            for (MovieSegment<T> segment : prewedding_mPhotoMovie.prewedding_getMovieSegments()) {
                segment.setViewport(l, t, r, b);
            }
        }
        if(prewedding_mCoverSegment !=null){
            prewedding_mCoverSegment.setViewport(l, t, r, b);
        }
        prewedding_mViewportRect.set(l, t, r, b);
    }

    public void prewedding_setPhotoMovie(PhotoMovie photoMovie) {
        prewedding_mPhotoMovie = photoMovie;
        if (prewedding_mViewportRect.width() > 0 && prewedding_mViewportRect.height() > 0) {
            prewedding_setMovieViewport(prewedding_mViewportRect.left, prewedding_mViewportRect.top, prewedding_mViewportRect.right, prewedding_mViewportRect.bottom);
        }
    }

    public PhotoMovie getPhotoMovie() {
        return prewedding_mPhotoMovie;
    }

    public void prewedding_enableDraw(boolean enableDraw) {
        prewedding_mEnableDraw = enableDraw;
    }

    public abstract void release();
    public abstract void release(List<MovieSegment<T>> segments);

    public void setOnReleaseListener(OnReleaseListener listener) {
        prewedding_mOnReleaseListener = listener;
    }

    public void setCoverSegment(MovieSegment<T> coverSegment){
        prewedding_mCoverSegment = coverSegment;
    }

    public interface OnReleaseListener {
        void onRelease();
    }
}