package com.slideshow.video.segment;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;

import com.slideshow.video.opengl.GLESCanvas;


public class MoveTransitionSegment extends TransitionSegment<FitCenterSegment, FitCenterSegment> {

    public static int DIRECTION_HORIZON = 0;
    public static int DIRECTION_VERTICAL = 1;

    private final float prewedding_mScaleFrom = 1f;
    private final int prewedding_mDirection;
    private final float prewedding_mScaleTo = 0.7f;
    private final TimeInterpolator prewedding_mInterpolator = new DecelerateInterpolator(1);

    public MoveTransitionSegment(int direction, int duration) {
        prewedding_mDirection = direction;
        prewedding_setDuration(duration);
    }

    @Override
    protected void onDataPrepared() {
        prewedding_mNextSegment.onDataPrepared();
    }

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentProgress) {
        segmentProgress = prewedding_mInterpolator.getInterpolation(segmentProgress);

        canvas.fillRect(0, 0, prewedding_mViewportRect.width(), prewedding_mViewportRect.height(), prewedding_mPreSegment.getBackgroundColor());

        canvas.save();
        canvas.setAlpha(1 - segmentProgress);
        float scale = prewedding_mScaleFrom + (prewedding_mScaleTo - prewedding_mScaleFrom) * segmentProgress;
        prewedding_mPreSegment.drawContent(canvas, scale);
        canvas.restore();

        if (prewedding_mDirection == DIRECTION_VERTICAL) {
            canvas.save();
            canvas.translate(0, (1 - segmentProgress) * prewedding_mViewportRect.height());
            prewedding_mNextSegment.drawContent(canvas, 1f);
            canvas.restore();
        } else {
            canvas.save();
            canvas.translate((1 - segmentProgress) * prewedding_mViewportRect.width(), 0);
            prewedding_mNextSegment.drawContent(canvas, 1f);
            canvas.restore();
        }
    }

    @Override
    public void onPrepare() {
        super.onPrepare();
    }

    @Override
    public void setViewport(int l, int t, int r, int b) {
        super.setViewport(l, t, r, b);
    }

}
