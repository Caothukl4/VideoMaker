package com.slideshow.video.opengl;

import android.graphics.Bitmap;
import android.opengl.GLES20;

import com.slideshow.video.util.GLUtil;


public class BitmapTexture extends UploadedTexture {
    protected Bitmap prewedding_mContentBitmap;
    protected boolean prewedding_mIsRecycled;

    protected boolean prewedding_mRecycleDirectly = true;

    public BitmapTexture(Bitmap bitmap) {
        this(bitmap, false);
    }

    public BitmapTexture(Bitmap bitmap, boolean hasBorder) {
        super(hasBorder);

        prewedding_mIsRecycled = true;
        prewedding_mContentBitmap = bitmap;
        prewedding_mIsRecycled = false;
    }

    @Override
    public void recycle() {
        prewedding_mIsRecycled = true;
        if(prewedding_mRecycleDirectly) {
            if (prewedding_mId != GLUtil.NO_TEXTURE && GLES20.glIsTexture(prewedding_mId)) {
                GLES20.glDeleteTextures(1, new int[]{prewedding_mId}, 0);
                prewedding_mId = GLUtil.NO_TEXTURE;
            }
        }
        super.recycle();
    }

    public void setRecycleDirectly(boolean recycleDirectly) {
        this.prewedding_mRecycleDirectly = recycleDirectly;
    }

    @Override
    public void updateContent(GLESCanvas canvas) {
        
        if (prewedding_mIsRecycled) {
            return;
        }
        super.updateContent(canvas);
    }

    @Override
    protected void onFreeBitmap(Bitmap bitmap) {
        
    }

    @Override
    protected Bitmap onGetBitmap() {
        return prewedding_mContentBitmap;
    }

    public Bitmap getBitmap() {
        return prewedding_mContentBitmap;
    }
}
