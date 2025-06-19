package com.slideshow.maker.effecteditor.ezandroid.ezfilter.view.glview;

import android.graphics.Canvas;
import android.view.Surface;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment.IGLEnvironment;



public class GLViewHelper {

    private Surface mSurface;
    private IGLEnvironment mRender;

    public void setSurface(Surface surface) {
        mSurface = surface;
    }

    public void setGLEnvironment(IGLEnvironment render) {
        mRender = render;
    }

    public Canvas drawStart(Canvas canvas) {
        if (mSurface != null) {
            return mSurface.lockCanvas(null);
        }
        return null;
    }

    public void drawEnd(Canvas surfaceCanvas) {
        if (mSurface != null && surfaceCanvas != null) {
            mSurface.unlockCanvasAndPost(surfaceCanvas);

            if (mRender != null) {
                mRender.requestRender();
            }
        }
    }
}
