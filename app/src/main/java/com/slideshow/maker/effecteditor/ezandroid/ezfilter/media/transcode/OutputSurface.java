package com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.transcode;

import android.graphics.SurfaceTexture;
import android.view.Surface;


public class OutputSurface implements SurfaceTexture.OnFrameAvailableListener {

    private SurfaceTexture mSurfaceTexture;
    private Surface mSurface;
    private final Object mFrameSyncObject = new Object();
    private boolean mFrameAvailable;
    private IVideoRender mTextureRender;

    public OutputSurface(IVideoRender render) {
        mTextureRender = render;
        setup();
    }

    private void setup() {
        mSurfaceTexture = mTextureRender.getSurfaceTexture();
        mSurfaceTexture.setOnFrameAvailableListener(this);
        mSurface = new Surface(mSurfaceTexture);
    }


    public void release() {
        mSurface.release();
        mTextureRender = null;
        mSurface = null;
        mSurfaceTexture = null;
    }

    public Surface getSurface() {
        return mSurface;
    }

    public void awaitNewImage() {
        final int TIMEOUT_MS = 10000;
        synchronized (mFrameSyncObject) {
            while (!mFrameAvailable) {
                try {


                    mFrameSyncObject.wait(TIMEOUT_MS);
                    if (!mFrameAvailable) {

                        throw new RuntimeException("Surface frame wait timed out");
                    }
                } catch (InterruptedException ie) {

                    throw new RuntimeException(ie);
                }
            }
            mFrameAvailable = false;
        }

        mSurfaceTexture.updateTexImage();
    }


    public void drawImage(long time) {
        mTextureRender.drawFrame(time);
    }

    @Override
    public void onFrameAvailable(SurfaceTexture st) {
        synchronized (mFrameSyncObject) {
            if (mFrameAvailable) {
                throw new RuntimeException("mFrameAvailable already set, frame could be dropped");
            }
            mFrameAvailable = true;
            mFrameSyncObject.notifyAll();
        }
    }
}
