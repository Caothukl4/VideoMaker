package com.slideshow.maker.effecteditor.ezandroid.ezfilter.multi;

import android.opengl.GLES20;


import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.GLRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.RenderPipeline;

import java.util.ArrayList;
import java.util.List;


public class MultiInput extends FBORender {

    protected int mNumOfInputs;
    protected int[] mMultiTextureHandle;
    protected int[] mMultiTexture;
    protected List<FBORender> mStartPointRenders;
    protected List<FBORender> mEndPointRenders;

    protected List<RenderPipeline> mRenderPipelines;

    public MultiInput(int numOfInputs) {
        super();
        this.mNumOfInputs = numOfInputs;
        mMultiTextureHandle = new int[numOfInputs - 1];
        mMultiTexture = new int[numOfInputs - 1];
        mStartPointRenders = new ArrayList<>(numOfInputs);
        mEndPointRenders = new ArrayList<>(numOfInputs);
        mRenderPipelines = new ArrayList<>(numOfInputs);
    }

    @Override
    public synchronized void onTextureAcceptable(int texture, GLRender source) {
        int pos = mEndPointRenders.lastIndexOf(source);
        if (pos <= 0) {
            mTextureIn = texture;
        } else {
            this.mMultiTexture[pos - 1] = texture;
        }
    }

    @Override
    protected void initShaderHandles() {
        super.initShaderHandles();
        for (int i = 0; i < mNumOfInputs - 1; i++) {

            mMultiTextureHandle[i] = GLES20.glGetUniformLocation(mProgramHandle, UNIFORM_TEXTURE + (i + 2));
        }
    }

    @Override
    protected void bindShaderValues() {
        super.bindShaderValues();
        for (int i = 0; i < mNumOfInputs - 1; i++) {
            if (mMultiTexture[i] != 0) {
                int tex = GLES20.GL_TEXTURE1 + i;
                GLES20.glActiveTexture(tex);
                GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, mMultiTexture[i]);
                GLES20.glUniform1i(mMultiTextureHandle[i], i + 1);
            }
        }
    }

    public void clearRegisteredFilters() {
        for (FBORender render : mEndPointRenders) {
            render.removeTarget(this);
        }
        mStartPointRenders.clear();
        mEndPointRenders.clear();
        mRenderPipelines.clear();
    }

    public void registerFilter(FBORender filter) {
        if (!mStartPointRenders.contains(filter)) {
            FBORender endRender = new FBORender();
            endRender.addTarget(this);
            mStartPointRenders.add(filter);
            mEndPointRenders.add(endRender);
            RenderPipeline renderPipeline = new RenderPipeline();
            renderPipeline.onSurfaceCreated(null, null);
            renderPipeline.onSurfaceChanged(null, filter.getWidth(), filter.getHeight());
            renderPipeline.setStartPointRender(filter);
            renderPipeline.addEndPointRender(endRender);
            renderPipeline.startRender();
            mRenderPipelines.add(renderPipeline);
        }
    }

    public List<FBORender> getStartPointRenders() {
        return mStartPointRenders;
    }

    public List<FBORender> getEndPointRenders() {
        return mEndPointRenders;
    }

    public List<RenderPipeline> getRenderPipelines() {
        return mRenderPipelines;
    }

    @Override
    public void onDrawFrame() {
        for (RenderPipeline pipeline : mRenderPipelines) {
            pipeline.onDrawFrame(null);
        }
        super.onDrawFrame();
    }

    @Override
    public void destroy() {
        super.destroy();
        for (RenderPipeline pipeline : mRenderPipelines) {
            pipeline.onSurfaceDestroyed();
        }
    }
}
