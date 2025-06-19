package com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.transcode;

import android.opengl.EGL14;
import android.view.Surface;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment.EGLEnvironment;


class InputSurface {

    private Surface mSurface;

    private EGLEnvironment mEgl;
    private EGLEnvironment.EglSurface mInputSurface;


    public InputSurface(Surface surface) {
        if (surface == null) {
            throw new NullPointerException();
        }
        mSurface = surface;


        mEgl = new EGLEnvironment(EGL14.eglGetCurrentContext(), false);

        mInputSurface = mEgl.createFromSurface(surface);

        mInputSurface.makeCurrent();
    }


    public void swapBuffers() {
        mInputSurface.swap();
    }

    public void setPresentationTime(long nsecs) {
        mEgl.setPresentationTime(nsecs, mInputSurface);
    }


    public void release() {

        mInputSurface.release();
        mEgl.release();

        mSurface.release();
        mSurface = null;
    }
}
