package com.slideshow.maker.effecteditor.ezandroid.ezfilter.core;

import android.opengl.GLES20;

import java.util.ArrayList;
import java.util.List;


public class FBORender extends GLRender {

    protected int[] mFrameBuffer;
    protected int[] mTextureOut;
    protected int[] mDepthRenderBuffer;

    protected final List<OnTextureAcceptableListener> mTargets = new ArrayList<>();

    public FBORender() {
        super();
    }

    @Override
    public void destroy() {
        super.destroy();
        if (mFrameBuffer != null) {
            GLES20.glDeleteFramebuffers(1, mFrameBuffer, 0);
            mFrameBuffer = null;
        }
        if (mDepthRenderBuffer != null) {
            GLES20.glDeleteRenderbuffers(1, mDepthRenderBuffer, 0);
            mDepthRenderBuffer = null;
        }
        if (mTextureOut != null) {
            GLES20.glDeleteTextures(1, mTextureOut, 0);
            mTextureOut = null;
        }
    }

    @Override
    public String toString() {
        return super.toString() + " Targets:" + mTargets.size();
    }

    @Override
    protected void drawFrame() {
        if (mTextureOut == null) {
            if (mWidth != 0 && mHeight != 0) {
                initFBO();
            } else {
                return;
            }
        }

        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, mFrameBuffer[0]);

        onDraw();

        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);

        synchronized (mTargets) {
            for (OnTextureAcceptableListener target : mTargets) {
                if (null != target && null != mTextureOut && mTextureOut.length > 0) {
                    target.onTextureAcceptable(mTextureOut[0], this);
                }
            }
        }
    }

    
    protected void onDraw() {
        super.drawFrame();
    }

    @Override
    protected void onRenderSizeChanged() {
        initFBO();
    }

    private void initFBO() {
        
        if (mTextureOut != null) {
            GLES20.glDeleteTextures(1, mTextureOut, 0);
            mTextureOut = null;
        }
        mTextureOut = new int[1];
        GLES20.glGenTextures(1, mTextureOut, 0);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, mTextureOut[0]);

        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                GLES20.GL_CLAMP_TO_EDGE);

        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA,
                getWidth(), getHeight(), 0, GLES20.GL_RGBA,
                GLES20.GL_UNSIGNED_BYTE, null);

        
        if (mFrameBuffer != null) {
            GLES20.glDeleteFramebuffers(1, mFrameBuffer, 0);
            mFrameBuffer = null;
        }
        if (mDepthRenderBuffer != null) {
            GLES20.glDeleteRenderbuffers(1, mDepthRenderBuffer, 0);
            mDepthRenderBuffer = null;
        }
        mFrameBuffer = new int[1];
        mDepthRenderBuffer = new int[1];
        GLES20.glGenFramebuffers(1, mFrameBuffer, 0);
        GLES20.glGenRenderbuffers(1, mDepthRenderBuffer, 0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, mFrameBuffer[0]);
        GLES20.glFramebufferTexture2D(GLES20.GL_FRAMEBUFFER,
                GLES20.GL_COLOR_ATTACHMENT0, GLES20.GL_TEXTURE_2D,
                mTextureOut[0], 0);
        GLES20.glBindRenderbuffer(GLES20.GL_RENDERBUFFER, mDepthRenderBuffer[0]);
        GLES20.glRenderbufferStorage(GLES20.GL_RENDERBUFFER,
                GLES20.GL_DEPTH_COMPONENT16, getWidth(), getHeight());
        GLES20.glFramebufferRenderbuffer(GLES20.GL_FRAMEBUFFER,
                GLES20.GL_DEPTH_ATTACHMENT, GLES20.GL_RENDERBUFFER,
                mDepthRenderBuffer[0]);
    }

    public List<OnTextureAcceptableListener> getTargets() {
        return mTargets;
    }

    public void addTarget(OnTextureAcceptableListener target) {
        synchronized (mTargets) {
            if (!mTargets.contains(target) && target != null) {
                mTargets.add(target);
            }
        }
    }

    public void removeTarget(OnTextureAcceptableListener target) {
        synchronized (mTargets) {
            mTargets.remove(target);
        }
    }

    public void clearTargets() {
        synchronized (mTargets) {
            mTargets.clear();
        }
    }
}
