package com.slideshow.maker.effecteditor.ezandroid.ezfilter.core;

import android.opengl.GLES20;
import android.util.Log;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment.Renderer;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.output.BitmapOutput;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.output.BufferOutput;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.util.L;

import java.util.ArrayList;
import java.util.List;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;



public class RenderPipeline implements Renderer {

    private volatile boolean mIsRendering;

    private int mWidth;
    private int mHeight;

    private int mCurrentRotation;

    private FBORender mStartPointRender;
    private final List<FBORender> mFilterRenders = new ArrayList<>();
    private final List<GLRender> mEndPointRenders = new ArrayList<>();

    private final List<BufferOutput> mOutputs = new ArrayList<>();

    private final List<GLRender> mRendersToDestroy = new ArrayList<>();

    private final List<OnSurfaceListener> mOnSurfaceListeners = new ArrayList<>();

    private final List<OnFilterRendersChangedListener> mRendersChangedListeners = new ArrayList<>();

    private float mBackgroundRed;
    private float mBackgroundGreen;
    private float mBackgroundBlue;
    private float mBackgroundAlpha = 1f;

    public RenderPipeline() {
    }

    @Override
    public void onSurfaceCreated(GL10 gl10, EGLConfig eglConfig) {
        if (L.LOG_PIPELINE_CREATE) {
            Log.e("RenderPipeline", this + " onSurfaceCreated");
        }

        synchronized (mOnSurfaceListeners) {
            for (OnSurfaceListener listener : mOnSurfaceListeners) {
                listener.onSurfaceCreated(gl10, eglConfig);
            }
        }
    }

    @Override
    public void onSurfaceChanged(GL10 gl10, int width, int height) {
        if (L.LOG_PIPELINE_CHANGE) {
            Log.e("RenderPipeline", this + " onSurfaceChanged:" + width + "x" + height);
        }

        setRenderSize(width, height);

        synchronized (mOnSurfaceListeners) {
            for (OnSurfaceListener listener : mOnSurfaceListeners) {
                listener.onSurfaceChanged(gl10, width, height);
            }
        }
    }

    public void setBackgroundRed(float red) {
        mBackgroundRed = red;
    }

    public void setBackgroundGreen(float green) {
        mBackgroundGreen = green;
    }

    public void setBackgroundBlue(float blue) {
        mBackgroundBlue = blue;
    }

    public void setBackgroundAlpha(float alpha) {
        mBackgroundAlpha = alpha;
    }

    @Override
    public void onDrawFrame(GL10 gl10) {
        if (L.LOG_PIPELINE_DRAW) {
            Log.e("RenderPipeline", this + " onDrawFrame:" + mWidth + "x" + mHeight + " " + isRendering());
        }

        if (gl10 != null) {
            GLES20.glClearColor(mBackgroundRed, mBackgroundGreen, mBackgroundBlue, mBackgroundAlpha);
            GLES20.glClear(GLES20.GL_DEPTH_BUFFER_BIT | GLES20.GL_COLOR_BUFFER_BIT);
        }

        if (isRendering()) {
            if (mStartPointRender != null) {
                mStartPointRender.onDrawFrame();
            }
            synchronized (mRendersToDestroy) {
                for (GLRender renderer : mRendersToDestroy) {
                    if (renderer != null) {
                        renderer.destroy();
                    }
                }
                mRendersToDestroy.clear();
            }
        }
    }

    @Override
    public void onSurfaceDestroyed() {
        if (L.LOG_PIPELINE_DESTROY) {
            Log.e("RenderPipeline", this + " onSurfaceDestroyed " + Thread.currentThread().getName());
        }

        if (mStartPointRender != null) {
            mStartPointRender.clearTargets();
            mStartPointRender.destroy();
        }
        mStartPointRender = null;

        synchronized (mFilterRenders) {
            for (FBORender filterRender : mFilterRenders) {
                filterRender.destroy();
            }
            mFilterRenders.clear();
        }

        synchronized (mOutputs) {
            for (BufferOutput bufferOutput : mOutputs) {
                bufferOutput.destroy();
            }
            mOutputs.clear();
        }

        synchronized (mEndPointRenders) {
            for (GLRender endPointRender : mEndPointRenders) {
                endPointRender.destroy();
            }
            mEndPointRenders.clear();
        }

        synchronized (mOnSurfaceListeners) {
            for (OnSurfaceListener listener : mOnSurfaceListeners) {
                listener.onSurfaceDestroyed();
            }
        }
    }

    public interface OnSurfaceListener {

        default void onSurfaceCreated(GL10 gl, EGLConfig config) {
        }

        default void onSurfaceChanged(GL10 gl, int width, int height) {
        }

        default void onSurfaceDestroyed() {
        }
    }

    public interface OnFilterRendersChangedListener {

        default void onFilterRendersChanged() {
        }
    }


    public synchronized void clean() {



        mCurrentRotation = 0;

        if (mStartPointRender != null) {
            mStartPointRender.clearTargets();
            addRenderToDestroy(mStartPointRender);
        }
        mStartPointRender = null;

        synchronized (mFilterRenders) {
            for (FBORender filterRender : mFilterRenders) {
                addRenderToDestroy(filterRender);
            }
            mFilterRenders.clear();
        }

        synchronized (mOutputs) {
            for (BufferOutput bufferOutput : mOutputs) {
                addRenderToDestroy(bufferOutput);
            }
            mOutputs.clear();
        }

        synchronized (mEndPointRenders) {
            for (GLRender endPointRender : mEndPointRenders) {
                addRenderToDestroy(endPointRender);
            }
            mEndPointRenders.clear();
        }

        synchronized (mRendersChangedListeners) {
            for (OnFilterRendersChangedListener listener : mRendersChangedListeners) {
                listener.onFilterRendersChanged();
            }
        }


    }


    public void addRenderToDestroy(GLRender render) {
        synchronized (mRendersToDestroy) {
            mRendersToDestroy.add(render);
        }
    }

    public void addOnFilterRendersChangedListener(OnFilterRendersChangedListener listener) {
        synchronized (mRendersChangedListeners) {
            if (!mRendersChangedListeners.contains(listener)) {
                mRendersChangedListeners.add(listener);
            }
        }
    }

    public void removeOnFilterRendersChangedListener(OnFilterRendersChangedListener listener) {
        synchronized (mRendersChangedListeners) {
            if (mRendersChangedListeners.contains(listener)) {
                mRendersChangedListeners.remove(listener);
            }
        }
    }

    public void clearOnFilterRendersChangedListener() {
        synchronized (mRendersChangedListeners) {
            mRendersChangedListeners.clear();
        }
    }


    public void addOnSurfaceListener(OnSurfaceListener listener) {
        synchronized (mOnSurfaceListeners) {
            if (!mOnSurfaceListeners.contains(listener)) {
                mOnSurfaceListeners.add(listener);
            }
        }
    }


    public void removeOnSurfaceListener(OnSurfaceListener listener) {
        synchronized (mOnSurfaceListeners) {
            if (mOnSurfaceListeners.contains(listener)) {
                mOnSurfaceListeners.remove(listener);
            }
        }
    }


    public void clearOnSurfaceListener() {
        synchronized (mOnSurfaceListeners) {
            mOnSurfaceListeners.clear();
        }
    }

    public int getHeight() {
        return mHeight;
    }

    public int getWidth() {
        return mWidth;
    }


    public void setRotate90Degrees(int numOfTimes) {
        mCurrentRotation = numOfTimes;
        synchronized (mEndPointRenders) {
            for (GLRender endPointRender : mEndPointRenders) {
                endPointRender.resetRotate();
                endPointRender.setRotate90Degrees(numOfTimes);
            }
        }

        synchronized (mOutputs) {
            for (BufferOutput bufferOutput : mOutputs) {
                bufferOutput.setRotate90Degrees(numOfTimes);
            }
        }
    }

    public void setRenderSize(int width, int height) {
        mWidth = width;
        mHeight = height;

        updateEndPointRender();
    }

    private void updateEndPointRender() {
        synchronized (mEndPointRenders) {
            for (GLRender endPointRender : mEndPointRenders) {

                endPointRender.setRenderSize(mWidth, mHeight);

            }
        }
    }


    public boolean isRendering() {
        return mIsRendering;
    }


    public void setRendering(boolean rendering) {
        mIsRendering = rendering;
    }


    public void startRender() {
        mIsRendering = true;
    }


    public void pauseRender() {
        mIsRendering = false;
    }


    public FBORender getStartPointRender() {
        return mStartPointRender;
    }


    public List<FBORender> getFilterRenders() {
        return mFilterRenders;
    }


    public List<GLRender> getEndPointRenders() {
        return mEndPointRenders;
    }


    public synchronized void setStartPointRender(FBORender startPointRenderer) {
        if (startPointRenderer != null && mStartPointRender != startPointRenderer) {



            if (mStartPointRender != null) {
                synchronized (mStartPointRender.getTargets()) {
                    for (OnTextureAcceptableListener render : mStartPointRender.getTargets()) {
                        startPointRenderer.addTarget(render);
                    }
                }
                mStartPointRender.clearTargets();
                addRenderToDestroy(mStartPointRender);
                mStartPointRender = startPointRenderer;
            } else {
                mStartPointRender = startPointRenderer;
                synchronized (mEndPointRenders) {
                    for (GLRender endPointRender : mEndPointRenders) {
                        mStartPointRender.addTarget(endPointRender);
                    }
                }
            }


        }
    }


    public synchronized void addEndPointRender(GLRender endPointRender) {
        synchronized (mEndPointRenders) {
            if (endPointRender != null && !mEndPointRenders.contains(endPointRender)
                    && mStartPointRender != null) {



                endPointRender.resetRotate();
                endPointRender.setRotate90Degrees(mCurrentRotation);

                if (mFilterRenders.isEmpty()) {
                    mStartPointRender.addTarget(endPointRender);
                } else {
                    FBORender filterRender = mFilterRenders.get(mFilterRenders.size() - 1);
                    filterRender.addTarget(endPointRender);
                }

                mEndPointRenders.add(endPointRender);

                updateEndPointRender();


            }
        }
    }


    public synchronized void removeEndPointRender(GLRender endPointRender) {
        synchronized (mEndPointRenders) {
            if (endPointRender != null && mEndPointRenders.contains(endPointRender)
                    && mStartPointRender != null) {



                mEndPointRenders.remove(endPointRender);

                if (mFilterRenders.isEmpty()) {
                    mStartPointRender.removeTarget(endPointRender);
                } else {
                    FBORender filterRender = mFilterRenders.get(mFilterRenders.size() - 1);
                    filterRender.removeTarget(endPointRender);
                }
                addRenderToDestroy(endPointRender);


            }
        }
    }


    public synchronized void clearEndPointRenders() {
        synchronized (mEndPointRenders) {
            if (mStartPointRender != null && !mEndPointRenders.isEmpty()) {



                if (mFilterRenders.isEmpty()) {
                    for (GLRender endPointRender : mEndPointRenders) {
                        mStartPointRender.removeTarget(endPointRender);
                    }
                } else {
                    FBORender filterRender = mFilterRenders.get(mFilterRenders.size() - 1);
                    for (GLRender endPointRender : mEndPointRenders) {
                        filterRender.removeTarget(endPointRender);
                    }
                }
                for (GLRender endPointRender : mEndPointRenders) {
                    addRenderToDestroy(endPointRender);
                }
                mEndPointRenders.clear();


            }
        }
    }

    public synchronized void addOutput(FBORender filterRender, BufferOutput bufferOutput) {
        synchronized (mOutputs) {
            if (bufferOutput != null && !mOutputs.contains(bufferOutput)
                    && mStartPointRender != null) {



                bufferOutput.clearTargets();
                bufferOutput.resetRotate();
                bufferOutput.setRotate90Degrees(mCurrentRotation);

                filterRender.addTarget(bufferOutput);
                mOutputs.add(bufferOutput);


            }
        }
    }

    public synchronized void removeOutput(FBORender filterRender, BufferOutput bufferOutput) {
        synchronized (mOutputs) {
            if (filterRender != null && mOutputs.contains(bufferOutput)
                    && mStartPointRender != null) {



                mOutputs.remove(bufferOutput);

                filterRender.removeTarget(bufferOutput);
                addRenderToDestroy(bufferOutput);


            }
        }
    }


    public synchronized void addFilterRender(int index, FBORender filterRender) {
        synchronized (mFilterRenders) {
            if (filterRender != null && !mFilterRenders.contains(filterRender)
                    && mStartPointRender != null) {



                filterRender.clearTargets();

                if (mFilterRenders.isEmpty()) {
                    mStartPointRender.addTarget(filterRender);

                    synchronized (mEndPointRenders) {
                        for (GLRender endPointRender : mEndPointRenders) {
                            mStartPointRender.removeTarget(endPointRender);
                            filterRender.addTarget(endPointRender);
                        }
                    }
                } else {
                    if (index == 0) {

                        FBORender nextRender = mFilterRenders.get(0);
                        mStartPointRender.removeTarget(nextRender);
                        filterRender.addTarget(nextRender);
                        mStartPointRender.addTarget(filterRender);
                    } else if (index > mFilterRenders.size() - 1) {

                        FBORender prevRender = mFilterRenders.get(mFilterRenders.size() - 1);
                        prevRender.addTarget(filterRender);
                        synchronized (mEndPointRenders) {
                            for (GLRender endPointRender : mEndPointRenders) {
                                prevRender.removeTarget(endPointRender);
                                filterRender.addTarget(endPointRender);
                            }
                        }
                    } else {

                        FBORender prevRender = mFilterRenders.get(index - 1);
                        FBORender nextRender = mFilterRenders.get(index);
                        prevRender.removeTarget(nextRender);
                        prevRender.addTarget(filterRender);
                        filterRender.addTarget(nextRender);
                    }
                }
                if (index > mFilterRenders.size() - 1) {
                    mFilterRenders.add(filterRender);
                } else {
                    mFilterRenders.add(index, filterRender);
                }

                synchronized (mRendersChangedListeners) {
                    for (OnFilterRendersChangedListener listener : mRendersChangedListeners) {
                        listener.onFilterRendersChanged();
                    }
                }


            }
        }
    }


    public synchronized void addFilterRender(FBORender filterRender) {
        addFilterRender(mFilterRenders.size(), filterRender);
    }


    public synchronized void removeFilterRender(FBORender filterRender) {
        synchronized (mFilterRenders) {
            if (filterRender != null && mFilterRenders.contains(filterRender)
                    && mStartPointRender != null) {



                int index = mFilterRenders.indexOf(filterRender);
                mFilterRenders.remove(filterRender);
                if (mFilterRenders.isEmpty()) {

                    mStartPointRender.removeTarget(filterRender);
                    synchronized (mEndPointRenders) {
                        for (GLRender endPointRender : mEndPointRenders) {
                            filterRender.removeTarget(endPointRender);
                            mStartPointRender.addTarget(endPointRender);
                        }
                    }
                } else {
                    if (index == 0) {
                        FBORender nextRender = mFilterRenders.get(0);
                        mStartPointRender.removeTarget(filterRender);
                        filterRender.removeTarget(nextRender);
                        mStartPointRender.addTarget(nextRender);
                    } else if (index > mFilterRenders.size() - 1) {
                        FBORender prevRender = mFilterRenders.get(mFilterRenders.size() - 1);
                        prevRender.removeTarget(filterRender);
                        synchronized (mEndPointRenders) {
                            for (GLRender endPointRender : mEndPointRenders) {
                                filterRender.removeTarget(endPointRender);
                                prevRender.addTarget(endPointRender);
                            }
                        }
                    } else {
                        FBORender prevRender = mFilterRenders.get(index - 1);
                        FBORender nextRender = mFilterRenders.get(index);
                        prevRender.removeTarget(filterRender);
                        filterRender.removeTarget(nextRender);
                        prevRender.addTarget(nextRender);
                    }
                }
                addRenderToDestroy(filterRender);

                synchronized (mRendersChangedListeners) {
                    for (OnFilterRendersChangedListener listener : mRendersChangedListeners) {
                        listener.onFilterRendersChanged();
                    }
                }


            }
        }
    }


    public synchronized void clearFilterRenders() {
        synchronized (mFilterRenders) {
            if (mStartPointRender != null && !mFilterRenders.isEmpty()) {



                if (mFilterRenders.size() == 1) {
                    FBORender filterRender = mFilterRenders.get(0);
                    mStartPointRender.removeTarget(filterRender);
                    synchronized (mEndPointRenders) {
                        for (GLRender endPointRender : mEndPointRenders) {
                            filterRender.removeTarget(endPointRender);
                            mStartPointRender.addTarget(endPointRender);
                        }
                    }
                } else {
                    FBORender firstFilterRender = mFilterRenders.get(0);
                    FBORender lastFilterRender = mFilterRenders.get(mFilterRenders.size() - 1);
                    mStartPointRender.removeTarget(firstFilterRender);
                    synchronized (mEndPointRenders) {
                        for (GLRender endPointRender : mEndPointRenders) {
                            lastFilterRender.removeTarget(endPointRender);
                            mStartPointRender.addTarget(endPointRender);
                        }
                    }
                }
                for (FBORender filterRender : mFilterRenders) {
                    addRenderToDestroy(filterRender);
                }
                mFilterRenders.clear();

                synchronized (mRendersChangedListeners) {
                    for (OnFilterRendersChangedListener listener : mRendersChangedListeners) {
                        listener.onFilterRendersChanged();
                    }
                }


            }
        }
    }


    public void output(final BitmapOutput.BitmapOutputCallback callback) {
        output(callback, true);
    }


    public void output(final BitmapOutput.BitmapOutputCallback callback, boolean withFilter) {
        output(callback, mWidth, mHeight, withFilter);
    }


    public void output(final BitmapOutput.BitmapOutputCallback callback, int width, int height, boolean withFilter) {
        FBORender render;
        if (withFilter && !mFilterRenders.isEmpty()) {
            render = mFilterRenders.get(mFilterRenders.size() - 1);
        } else {
            render = mStartPointRender;
        }

        final FBORender fRender = render;
        final BitmapOutput bitmapOutput = new BitmapOutput();
        bitmapOutput.setRenderSize(width, height);
        bitmapOutput.setBitmapOutputCallback(bitmap -> {
            if (callback != null) {
                callback.bitmapOutput(bitmap);
            }

            removeOutput(fRender, bitmapOutput);
        });
        addOutput(render, bitmapOutput);
    }
}
