package com.slideshow.video.opengl;

import javax.microedition.khronos.opengles.GL11;

import com.slideshow.video.util._MLog;

public class RawTexture extends BasicTexture {
    private static final String TAG = "RawTexture";

    private final boolean mOpaque;
    private boolean mIsFlipped;

    public RawTexture(int width, int height, boolean opaque) {
        mOpaque = opaque;
        prewedding_setSize(width, height);
    }

    @Override
    public boolean isOpaque() {
        return mOpaque;
    }

    @Override
    public boolean isFlippedVertically() {
        return mIsFlipped;
    }

    public void setIsFlippedVertically(boolean isFlipped) {
        mIsFlipped = isFlipped;
    }

    public void prepare(GLESCanvas canvas) {
        GLId glId = canvas.getGLId();
        prewedding_mId = glId.generateTexture();
        canvas.initializeTextureSize(this, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE);
        canvas.setTextureParameters(this);
        prewedding_mState = STATE_LOADED;
        prewedding_setAssociatedCanvas(canvas);
    }

    @Override
    protected boolean onBind(GLESCanvas canvas) {
        if (isLoaded()) {
            return true;
        }
        _MLog.w(TAG, "lost the content due to context change");
        return false;
    }

    @Override
    public void yield() {
    }

    @Override
    protected int getTarget() {
        return GL11.GL_TEXTURE_2D;
    }
}
