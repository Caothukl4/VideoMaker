package com.slideshow.video.timer;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;

import com.slideshow.video.PhotoMovie;

public class MovieTimer implements IMovieTimer, ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {
    private final ValueAnimator prewedding_mAnimator;
    private boolean prewedding_mLoop;
    private MovieListener prewedding_mMovieListener;
    private boolean prewedding_mPaused;
    private long prewedding_mPausedPlayTime;
    private final PhotoMovie prewedding_mPhotoMovie;

    public void onAnimationRepeat(Animator animator) {
    }

    public MovieTimer(PhotoMovie photoMovie) {
        this.prewedding_mPhotoMovie = photoMovie;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 1);
        this.prewedding_mAnimator = ofInt;
        ofInt.setInterpolator(new LinearInterpolator());
        this.prewedding_mAnimator.addUpdateListener(this);
        this.prewedding_mAnimator.addListener(this);
        this.prewedding_mAnimator.setDuration(Long.MAX_VALUE);
    }

    public void start() {
        if (!this.prewedding_mPaused) {
            this.prewedding_mAnimator.start();
        } else {
            this.prewedding_mAnimator.start();
        }
    }

    public void pause() {
        if (!this.prewedding_mPaused) {
            this.prewedding_mPaused = true;
            this.prewedding_mPausedPlayTime = this.prewedding_mAnimator.getCurrentPlayTime();
            this.prewedding_mAnimator.cancel();
        }
    }

    public void setMovieListener(MovieListener movieListener) {
        this.prewedding_mMovieListener = movieListener;
    }

    public int getCurrentPlayTime() {
        return (int) this.prewedding_mPausedPlayTime;
    }

    public void setLoop(boolean z) {
        this.prewedding_mLoop = z;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (!this.prewedding_mPaused && valueAnimator.isRunning()) {
            long currentPlayTime = valueAnimator.getCurrentPlayTime();
            if (currentPlayTime >= ((long) this.prewedding_mPhotoMovie.prewedding_getDuration())) {
                this.prewedding_mAnimator.removeUpdateListener(this);
                this.prewedding_mAnimator.removeListener(this);
                this.prewedding_mAnimator.end();
                MovieListener movieListener = this.prewedding_mMovieListener;
                if (movieListener != null) {
                    movieListener.onMovieEnd();
                }
                this.prewedding_mAnimator.addUpdateListener(this);
                this.prewedding_mAnimator.addListener(this);
                if (this.prewedding_mLoop) {
                    this.prewedding_mAnimator.start();
                    return;
                }
                return;
            }
            MovieListener movieListener2 = this.prewedding_mMovieListener;
            if (movieListener2 != null) {
                movieListener2.onMovieUpdate((int) currentPlayTime);
            }
        }
    }

    public void onAnimationStart(Animator animator) {
        MovieListener movieListener = this.prewedding_mMovieListener;
        if (movieListener != null) {
            if (this.prewedding_mPaused) {
                movieListener.onMovieResumed();
            } else {
                movieListener.onMovieStarted();
            }
        }
        if (this.prewedding_mPaused) {
            this.prewedding_mAnimator.setCurrentPlayTime(this.prewedding_mPausedPlayTime);
        }
        this.prewedding_mPaused = false;
        this.prewedding_mPausedPlayTime = 0;
    }

    public void onAnimationEnd(Animator animator) {
        MovieListener movieListener = this.prewedding_mMovieListener;
        if (movieListener == null) {
            return;
        }
        if (this.prewedding_mPaused) {
            movieListener.onMoviePaused();
        } else {
            movieListener.onMovieEnd();
        }
    }

    public void onAnimationCancel(Animator animator) {
        this.prewedding_mPausedPlayTime = this.prewedding_mAnimator.getCurrentPlayTime();
    }
}
