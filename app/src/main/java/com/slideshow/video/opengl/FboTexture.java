package com.slideshow.video.opengl;

import android.opengl.GLES20;

import javax.microedition.khronos.opengles.GL11;

import com.slideshow.video.record.gles.GlUtil;


public class FboTexture extends BasicTexture {

    private int prewedding_mFrameBuffer;
    private boolean prewedding_mIsFlipped;
    private int prewedding_mRenderBuffer;

    public FboTexture() {
    }

    @Override
    protected boolean onBind(GLESCanvas canvas) {
        return true;
    }

    @Override
    protected int getTarget() {
        return GL11.GL_TEXTURE_2D;
    }

    @Override
    public boolean isOpaque() {
        return true;
    }

    @Override
    public void prewedding_setSize(int width, int height) {
        super.prewedding_setSize(width, height);
        prepareFrameBuffer(width, height);
    }

    public void setId(int id) {
        prewedding_mId = id;
    }

    private void prepareFrameBuffer(int width, int height) {
        GlUtil.checkGlError("prepareFramebuffer start");

        int[] values = new int[1];

        GLES20.glGenTextures(1, values, 0);
        GlUtil.checkGlError("glGenTextures");
        int offscreenTexture = values[0];   
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, offscreenTexture);
        GlUtil.checkGlError("glBindTexture " + offscreenTexture);

        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, width, height, 0,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, null);

        GLES20.glTexParameterf(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameterf(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                GLES20.GL_CLAMP_TO_EDGE);
        GlUtil.checkGlError("glTexParameter");

        GLES20.glGenFramebuffers(1, values, 0);
        GlUtil.checkGlError("glGenFramebuffers");
        int framebuffer = values[0];    
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffer);
        GlUtil.checkGlError("glBindFramebuffer " + framebuffer);

        GLES20.glGenRenderbuffers(1, values, 0);
        GlUtil.checkGlError("glGenRenderbuffers");
        prewedding_mRenderBuffer = values[0];    
        GLES20.glBindRenderbuffer(GLES20.GL_RENDERBUFFER, prewedding_mRenderBuffer);
        GlUtil.checkGlError("glBindRenderbuffer " + prewedding_mRenderBuffer);

        GLES20.glRenderbufferStorage(GLES20.GL_RENDERBUFFER, GLES20.GL_DEPTH_COMPONENT16,
                width, height);
        GlUtil.checkGlError("glRenderbufferStorage");

        GLES20.glFramebufferRenderbuffer(GLES20.GL_FRAMEBUFFER, GLES20.GL_DEPTH_ATTACHMENT,
                GLES20.GL_RENDERBUFFER, prewedding_mRenderBuffer);
        GlUtil.checkGlError("glFramebufferRenderbuffer");
        GLES20.glFramebufferTexture2D(GLES20.GL_FRAMEBUFFER, GLES20.GL_COLOR_ATTACHMENT0,
                GLES20.GL_TEXTURE_2D, offscreenTexture, 0);
        GlUtil.checkGlError("glFramebufferTexture2D");

        int status = GLES20.glCheckFramebufferStatus(GLES20.GL_FRAMEBUFFER);
        if (status != GLES20.GL_FRAMEBUFFER_COMPLETE) {
            throw new RuntimeException("Framebuffer not complete, status=" + status);
        }

        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);

        GlUtil.checkGlError("prepareFramebuffer done");
        prewedding_mFrameBuffer = framebuffer;
        prewedding_mId = offscreenTexture;
    }

    public int prewedding_getFrameBuffer() {
        return prewedding_mFrameBuffer;
    }

    public void setIsFlippedVertically(boolean isFlipped) {
        prewedding_mIsFlipped = isFlipped;
    }

    @Override
    public boolean isFlippedVertically() {
        return prewedding_mIsFlipped;
    }

    public void prewedding_release() {
        if (prewedding_mId != 0 && GLES20.glIsTexture(prewedding_mId)) {
            GLES20.glDeleteTextures(1, new int[]{prewedding_mId}, 0);
        }
        if (prewedding_mRenderBuffer != 0 && GLES20.glIsRenderbuffer(prewedding_mRenderBuffer)) {
            GLES20.glDeleteRenderbuffers(1, new int[]{prewedding_mRenderBuffer}, 0);
        }
        if (prewedding_mFrameBuffer != 0 && GLES20.glIsFramebuffer(prewedding_mFrameBuffer)) {
            GLES20.glDeleteFramebuffers(1, new int[]{prewedding_mFrameBuffer}, 0);
            prewedding_mFrameBuffer = 0;
        }
    }
}
