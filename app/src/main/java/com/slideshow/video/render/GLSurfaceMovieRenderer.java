package com.slideshow.video.render;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

import com.slideshow.video.opengl.GLES20Canvas;
import com.slideshow.video.opengl.GLESCanvas;


public class GLSurfaceMovieRenderer extends GLMovieRenderer implements GLSurfaceView.Renderer {

    private GLSurfaceView prewedding_mGLSurfaceView;

    protected volatile boolean prewedding_mSurfaceCreated;

    protected boolean prewedding_mRenderToRecorder = false;


    public GLSurfaceMovieRenderer() {
        super();
    }


    public GLSurfaceMovieRenderer(GLSurfaceMovieRenderer movieRenderer) {
        super(movieRenderer);
    }

    protected AtomicBoolean prewedding_mNeedRelease = new AtomicBoolean(false);

    public GLSurfaceMovieRenderer(GLSurfaceView glSurfaceView) {
        super();
        prewedding_mGLSurfaceView = glSurfaceView;
        prewedding_mGLSurfaceView.setEGLContextClientVersion(2);
        prewedding_mGLSurfaceView.setRenderer(this);
        prewedding_mGLSurfaceView.setRenderMode(GLSurfaceView.RENDERMODE_WHEN_DIRTY);
    }

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        prewedding_mSurfaceCreated = true;
        prewedding_mNeedRelease.set(false);
        //资源起其实已经销毁了，这里只是告知其保存的纹理已经不可用，需要重建
        if (prewedding_mMovieFilter != null) {
            prewedding_mMovieFilter.release();
        }
        if(prewedding_mCoverSegment !=null){
            prewedding_mCoverSegment.release();
        }
        prewedding_releaseTextures();
        prewedding_prepare();
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int width, int height) {
        prewedding_setViewport(width, height);
    }

    @Override
    public void onDrawFrame(GL10 gl) {
        if(prewedding_mNeedRelease.get()){
            prewedding_mNeedRelease.set(false);
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
            prewedding_drawMovieFrame(prewedding_mElapsedTime);
            prewedding_releaseGLResources();
            return;
        }
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        prewedding_drawMovieFrame(prewedding_mElapsedTime);
    }

    public void prewedding_prepare() {
        GLES20.glClearColor(0, 0, 0, 1);
        GLESCanvas canvas = new GLES20Canvas();
        setPainter(canvas);
        if(prewedding_mCurrentSegment !=null){
            prewedding_mCurrentSegment.prepare();
        }
    }

    public void prewedding_setViewport(int width, int height) {
        GLES20.glViewport(0, 0, width, height);
        prewedding_mPainter.setSize(width, height);
        prewedding_setMovieViewport(0, 0, width, height);
    }

    @Override
    public void drawFrame(int elapsedTime) {
        prewedding_mElapsedTime = elapsedTime;
        if (prewedding_mSurfaceCreated && !prewedding_mRenderToRecorder) {
            prewedding_mGLSurfaceView.requestRender();
        } else {
            onDrawFrame(null);
        }
    }

    @Override
    public void release() {
        if(prewedding_mGLSurfaceView !=null) {
            prewedding_mNeedRelease.set(true);
            if (prewedding_mSurfaceCreated) {
                prewedding_mGLSurfaceView.requestRender();
            }
        }
    }

    public void prewedding_releaseInGLThread(){
        prewedding_releaseGLResources();
    }

    public boolean prewedding_isSurfaceCreated() {
        return prewedding_mSurfaceCreated;
    }

    public void prewedding_setRenderToRecorder(boolean renderToRecorder){
        prewedding_mRenderToRecorder = renderToRecorder;
    }

}
