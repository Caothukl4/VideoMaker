package com.slideshow.video.opengl;

import android.opengl.GLES20;

import java.util.WeakHashMap;

import com.slideshow.video.util._MLog;


public abstract class BasicTexture implements Texture {

    private static final String TAG = "BasicTexture";
    protected static final int UNSPECIFIED = -1;

    protected static final int STATE_UNLOADED = 0;
    protected static final int STATE_LOADED = 1;
    protected static final int STATE_ERROR = -1;

    private static final int MAX_TEXTURE_SIZE = 4096;

    protected int prewedding_mId = -1;
    protected int prewedding_mState;

    protected int prewedding_mWidth = UNSPECIFIED;
    protected int prewedding_mHeight = UNSPECIFIED;

    protected int prewedding_mTextureWidth;
    protected int prewedding_mTextureHeight;

    private boolean prewedding_mHasBorder;

    protected GLESCanvas prewedding_mCanvasRef = null;
    private static final WeakHashMap<BasicTexture, Object> prewedding_sAllTextures = new WeakHashMap<BasicTexture, Object>();
    private static final ThreadLocal prewedding_sInFinalizer = new ThreadLocal();

    protected BasicTexture(GLESCanvas canvas, int id, int state) {
        prewedding_setAssociatedCanvas(canvas);
        prewedding_mId = id;
        prewedding_mState = state;
        synchronized (prewedding_sAllTextures) {
            prewedding_sAllTextures.put(this, null);
        }
    }

    protected BasicTexture() {
        this(null, 0, STATE_UNLOADED);
    }

    protected void prewedding_setAssociatedCanvas(GLESCanvas canvas) {
        prewedding_mCanvasRef = canvas;
    }


    public void prewedding_setSize(int width, int height) {
        prewedding_mWidth = width;
        prewedding_mHeight = height;
        prewedding_mTextureWidth = width;
        prewedding_mTextureHeight = height;
        if (prewedding_mTextureWidth > MAX_TEXTURE_SIZE || prewedding_mTextureHeight > MAX_TEXTURE_SIZE) {
            _MLog.w(TAG, String.format("texture is too large: %d x %d",
                    prewedding_mTextureWidth, prewedding_mTextureHeight), new Exception());
        }
    }

    public boolean isFlippedVertically() {
        return false;
    }

    public int getId() {
        return prewedding_mId;
    }

    @Override
    public int getWidth() {
        return prewedding_mWidth;
    }

    @Override
    public int getHeight() {
        return prewedding_mHeight;
    }

    public int getTextureWidth() {
        return prewedding_mTextureWidth;
    }

    public int getTextureHeight() {
        return prewedding_mTextureHeight;
    }


    public boolean hasBorder() {
        return prewedding_mHasBorder;
    }

    protected void setBorder(boolean hasBorder) {
        prewedding_mHasBorder = hasBorder;
    }

    @Override
    public void draw(GLESCanvas canvas, int x, int y) {
        canvas.drawTexture(this, x, y, getWidth(), getHeight());
    }

    @Override
    public void draw(GLESCanvas canvas, int x, int y, int w, int h) {
        canvas.drawTexture(this, x, y, w, h);
    }


    protected abstract boolean onBind(GLESCanvas canvas);

    protected abstract int getTarget();

    public boolean isLoaded() {
        return prewedding_mState == STATE_LOADED && GLES20.glIsTexture(prewedding_mId);
    }

    public void recycle() {
        freeResource();
    }


    public void yield() {
        freeResource();
    }

    private void freeResource() {
        GLESCanvas canvas = prewedding_mCanvasRef;
        if (canvas != null && prewedding_mId != -1) {
            canvas.unloadTexture(this);
            prewedding_mId = -1; 
        }
        prewedding_mState = STATE_UNLOADED;
        prewedding_setAssociatedCanvas(null);
    }

    @Override
    protected void finalize() {
        prewedding_sInFinalizer.set(BasicTexture.class);
        recycle();
        prewedding_sInFinalizer.set(null);
    }


    public static boolean inFinalizer() {
        return prewedding_sInFinalizer.get() != null;
    }

    public static void yieldAllTextures() {
        synchronized (prewedding_sAllTextures) {
            for (BasicTexture t : prewedding_sAllTextures.keySet()) {
                t.yield();
            }
        }
    }

    public static void invalidateAllTextures() {
        synchronized (prewedding_sAllTextures) {
            for (BasicTexture t : prewedding_sAllTextures.keySet()) {
                t.prewedding_mState = STATE_UNLOADED;
                t.prewedding_setAssociatedCanvas(null);
            }
        }
    }
}
