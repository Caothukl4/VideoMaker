package com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.RenderPipeline;



public class TextureFitView extends GLTextureView implements IFitView {

    private RenderPipeline mPipeline;

    private FitViewHelper mHelper;

    public TextureFitView(final Context context) {
        this(context, null);
        init();
    }

    public TextureFitView(final Context context, AttributeSet attr) {
        super(context, attr);
        init();
    }

    private void init() {
        setDebugFlags(GLSurfaceView.DEBUG_CHECK_GL_ERROR
                | GLSurfaceView.DEBUG_LOG_GL_CALLS);
        setEGLContextClientVersion(2);
        mHelper = new FitViewHelper();

        mPipeline = new RenderPipeline();
        setRenderer(mPipeline);
        setRenderMode(RENDERMODE_WHEN_DIRTY);
    }


    @Override
    public void initRenderPipeline(FBORender startPointRender) {

        if (startPointRender != null) {
            mPipeline.setStartPointRender(startPointRender);
        }
    }


    @Override
    public RenderPipeline getRenderPipeline() {
        return mPipeline;
    }


    @Override
    public void setScaleType(FitViewHelper.ScaleType scaleType) {
        mHelper.setScaleType(scaleType);
    }


    @Override
    public boolean setAspectRatio(float ratio, int maxWidth, int maxHeight) {
        boolean change = mHelper.setAspectRatio(ratio, maxWidth, maxHeight);
        if (mPipeline != null) {
            mPipeline.setRenderSize(getPreviewWidth(), getPreviewHeight());
        }
        return change;
    }


    @Override
    public boolean setRotate90Degrees(int numOfTimes) {
        boolean change = mHelper.setRotate90Degrees(numOfTimes);
        if (mPipeline != null) {
            mPipeline.setRotate90Degrees(mHelper.getRotation90Degrees());
            mPipeline.setRenderSize(getPreviewWidth(), getPreviewHeight());
        }
        return change;
    }


    public float getAspectRatio() {
        return mHelper.getAspectRatio();
    }


    public int getRotation90Degrees() {
        return mHelper.getRotation90Degrees();
    }


    @Override
    public int getPreviewWidth() {
        return mHelper.getPreviewWidth();
    }


    @Override
    public int getPreviewHeight() {
        return mHelper.getPreviewHeight();
    }

    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {
        int previewWidth = MeasureSpec.getSize(widthSpec);
        int previewHeight = MeasureSpec.getSize(heightSpec);

        
        mHelper.calculatePreviewSize(previewWidth, previewHeight);
        super.onMeasure(MeasureSpec.makeMeasureSpec(mHelper.getPreviewWidth(), MeasureSpec.EXACTLY),
                MeasureSpec.makeMeasureSpec(mHelper.getPreviewHeight(), MeasureSpec.EXACTLY));
    }
}
