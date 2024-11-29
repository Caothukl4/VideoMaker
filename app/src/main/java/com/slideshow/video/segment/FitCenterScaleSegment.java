package com.slideshow.video.segment;

import com.slideshow.video.opengl.GLESCanvas;


public class FitCenterScaleSegment extends FitCenterSegment {

    private final float prewedding_mScaleFrom;
    private final float prewedding_mScaleTo;

    private float prewedding_mProgress;

    public FitCenterScaleSegment(int duration, float scaleFrom, float scaleTo) {
        super(duration);
        prewedding_mScaleFrom = scaleFrom;
        prewedding_mScaleTo = scaleTo;
    }

    @Override
    protected void onDataPrepared() {
        super.onDataPrepared();
    }

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentProgress) {
        prewedding_mProgress = segmentProgress;
        if (!prewedding_mDataPrepared) {
            return;
        }
        drawBackground(canvas);
        float scale = prewedding_mScaleFrom + (prewedding_mScaleTo - prewedding_mScaleFrom) * prewedding_mProgress;

        drawContent(canvas, scale);
    }

    @Override
    public void drawContent(GLESCanvas canvas, float scale) {
        super.drawContent(canvas, scale);
    }

    @Override
    public void drawBackground(GLESCanvas canvas) {
        super.drawBackground(canvas);
    }
}
