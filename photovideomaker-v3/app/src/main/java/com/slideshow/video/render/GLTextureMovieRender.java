package com.slideshow.video.render;

import android.opengl.GLES20;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

import com.slideshow.video.util._MLog;


public class GLTextureMovieRender extends GLSurfaceMovieRenderer {

    private static final String TAG = "GLTextureMovieRender";
    protected GLTextureView prewedding_mGLTextureView;

    public GLTextureMovieRender(GLTextureView glTextureView) {
        prewedding_mGLTextureView = glTextureView;
        prewedding_mGLTextureView.setEGLContextClientVersion(2);
        prewedding_mGLTextureView.setRenderer(new GLTextureView.Renderer() {
            @Override
            public void onSurfaceCreated(GL10 gl, EGLConfig config) {
                if (prewedding_mMovieFilter != null) {
                    prewedding_mMovieFilter.release();
                }
                if(prewedding_mCoverSegment !=null){
                    prewedding_mCoverSegment.release();
                }
                prewedding_releaseTextures();
                prewedding_mNeedRelease.set(false);
                prewedding_mSurfaceCreated = true;
                prewedding_prepare();
            }

            @Override
            public void onSurfaceChanged(GL10 gl, int width, int height) {
                prewedding_setViewport(width, height);
            }

            @Override
            public boolean onDrawFrame(GL10 gl) {
                if (prewedding_mNeedRelease.get()) {
                    prewedding_mNeedRelease.set(false);
                    prewedding_releaseGLResources();
                    return false;
                }
                GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
                prewedding_drawMovieFrame(prewedding_mElapsedTime);
                return true;
            }

            @Override
            public void onSurfaceDestroyed() {
                prewedding_mSurfaceCreated = false;
                prewedding_mNeedRelease.set(false);
            }
        });
        prewedding_mGLTextureView.setRenderMode(GLTextureView.RENDERMODE_WHEN_DIRTY);
    }

    @Override
    public void drawFrame(int elapsedTime) {
        prewedding_mElapsedTime = elapsedTime;
        if (prewedding_mRenderToRecorder) {
            onDrawFrame(null);
            return;
        }
        if (prewedding_mSurfaceCreated) {
            prewedding_mGLTextureView.requestRender();
        } else {
            _MLog.e(TAG, "Surface not created!");
        }
    }

    @Override
    public void release() {
        prewedding_mNeedRelease.set(true);
        if (prewedding_mSurfaceCreated) {
            prewedding_mGLTextureView.requestRender();
        }
    }
}
