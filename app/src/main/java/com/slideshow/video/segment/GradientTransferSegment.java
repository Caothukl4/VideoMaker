package com.slideshow.video.segment;

import android.opengl.GLES20;

import com.slideshow.video.opengl.GLESCanvas;


public class GradientTransferSegment extends TransitionSegment<FitCenterScaleSegment, FitCenterScaleSegment> {

    private final float prewedding_mPreScaleFrom;
    private final float prewedding_mPreScaleTo;
    private final float prewedding_mNextScaleFrom;
    private final float prewedding_mNextScaleTo;

    public GradientTransferSegment(int duration,
                                   float preScaleFrom, float preScaleTo,
                                   float nextScaleFrom, float nextScaleTo) {
        prewedding_mPreScaleFrom = preScaleFrom;
        prewedding_mPreScaleTo = preScaleTo;
        prewedding_mNextScaleFrom = nextScaleFrom;
        prewedding_mNextScaleTo = nextScaleTo;
        prewedding_setDuration(duration);
    }

    @Override
    protected void onDataPrepared() {

    }

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentProgress) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);

        float nextScale = prewedding_mNextScaleFrom + (prewedding_mNextScaleTo - prewedding_mNextScaleFrom) * segmentProgress;
        prewedding_mNextSegment.drawContent(canvas, nextScale);


        float preScale = prewedding_mPreScaleFrom + (prewedding_mPreScaleTo - prewedding_mPreScaleFrom) * segmentProgress;
        float alpha = 1 - segmentProgress;
        prewedding_mPreSegment.drawBackground(canvas);
        canvas.save();
        canvas.setAlpha(alpha);
        prewedding_mPreSegment.drawContent(canvas, preScale);
        canvas.restore();
    }
}
