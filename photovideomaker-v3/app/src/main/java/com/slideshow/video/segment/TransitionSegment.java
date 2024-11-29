package com.slideshow.video.segment;

import java.util.List;


public abstract class TransitionSegment<PRE extends MovieSegment, NEXT extends MovieSegment> extends MulitBitmapSegment {

    protected PRE prewedding_mPreSegment;
    protected NEXT prewedding_mNextSegment;

    @Override
    public void onPrepare() {
        List<MovieSegment> movieSegments = prewedding_mPhotoMovie.prewedding_getMovieSegments();
        int index = movieSegments.indexOf(this);
        if (index <= 0 || index == movieSegments.size() - 1) {
            throw new TransitionSegmentException("TransitionSegment must be in the middle of two other Segments");
        }
        prewedding_mPreSegment = (PRE) movieSegments.get(index - 1);
        prewedding_mNextSegment = (NEXT) movieSegments.get(index + 1);
        if (prewedding_mPreSegment instanceof TransitionSegment || prewedding_mNextSegment instanceof TransitionSegment) {
            throw new TransitionSegmentException("TransitionSegment must be in the middle of two other Segments");
        }
        prewedding_mNextSegment.setOnSegmentPrepareListener(new OnSegmentPrepareListener() {
            @Override
            public void onSegmentPrepared(boolean success) {
                onDataPrepared();
                prewedding_mNextSegment.setOnSegmentPrepareListener(null);
            }
        });
        prewedding_mNextSegment.prepare();
        prewedding_mPreSegment.enableRelease(false);
    }

    @Override
    public int getRequiredPhotoNum() {
        return 0;
    }

    private static class TransitionSegmentException extends RuntimeException {
        public TransitionSegmentException(String message) {
            super(message);
        }
    }

    @Override
    public void onRelease() {
        super.onRelease();
        if(prewedding_mPreSegment !=null) {
            prewedding_mPreSegment.enableRelease(true);
            prewedding_mPreSegment.release();
        }
    }

    @Override
    protected boolean checkPrepared() {
        return false;
    }
}
