package com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.text.TextUtils;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FilterRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.GLRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.util.BitmapUtil;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.util.Path;


public class MultiBitmapInputRender extends FilterRender {

    protected int[] mTextureHandles;
    protected int[] mTextures;
    protected Bitmap[] mBitmaps;
    protected int mTextureNum = 1;

    protected Context mContext;
    protected int[] mResources;
    protected String[] mPaths;

    public MultiBitmapInputRender() {
    }

    public MultiBitmapInputRender(Context context, Bitmap[] bmps) {
        setImages(context, bmps);
    }

    public void setImages(Context context, Bitmap[] bmps) {
        mContext = context;
        if (bmps != null) {

            mTextureNum = bmps.length + 1;

            mTextureHandles = new int[bmps.length];
            mTextures = new int[bmps.length];
            mBitmaps = bmps;
        } else {
            mTextureNum = 1;
        }
    }

    public MultiBitmapInputRender(Context context, int[] bmpIds) {
        setImages(context, bmpIds);
    }

    public void setImages(Context context, int[] bmpIds) {
        mContext = context;
        if (bmpIds != null) {

            mTextureNum = bmpIds.length + 1;

            mTextureHandles = new int[bmpIds.length];
            mTextures = new int[bmpIds.length];
            mBitmaps = new Bitmap[bmpIds.length];
            mResources = bmpIds;
        } else {
            mTextureNum = 1;
        }
    }

    public MultiBitmapInputRender(Context context, String[] bmpPaths) {
        setImages(context, bmpPaths);
    }

    public void setImages(Context context, String[] bmpPaths) {
        mContext = context;
        if (bmpPaths != null) {

            mTextureNum = bmpPaths.length + 1;

            mTextureHandles = new int[bmpPaths.length];
            mTextures = new int[bmpPaths.length];
            mBitmaps = new Bitmap[bmpPaths.length];
            mPaths = bmpPaths;
        } else {
            mTextureNum = 1;
        }
    }

    private void destroyTextures() {
        if (mTextures != null) {


            for (int i = 0; i < mTextures.length; i++) {
                if (mTextures[i] != 0) {
                    int[] tex = new int[1];
                    tex[0] = mTextures[i];
                    GLES20.glDeleteTextures(1, tex, 0);
                    mTextures[i] = 0;
                }
            }
        }










    }

    @Override
    public void destroy() {
        super.destroy();
        destroyTextures();
    }

    @Override
    public void onTextureAcceptable(int texture, GLRender source) {
        mTextureIn = texture;

        if (mTextureNum > 1) {

            for (int i = 0; i < mTextures.length; i++) {
                if (mTextures[i] == 0) {
                    String key = "";
                    if (mResources != null) {
                        int resource = mResources[i];
                        key = Path.DRAWABLE.wrap("" + resource);
                    } else if (mPaths != null) {
                        key = mPaths[i];
                    }


                    if (mBitmaps[i] == null || mBitmaps[i].isRecycled()) {
                        if (mBitmapCache != null) {
                            Bitmap cachedBitmap = mBitmapCache.get(key);
                            if (cachedBitmap == null || cachedBitmap.isRecycled()) {
                                mBitmaps[i] = BitmapUtil.loadBitmap(mContext, key);
                                if (!TextUtils.isEmpty(key) && mBitmaps[i] != null && !mBitmaps[i].isRecycled()) {
                                    mBitmapCache.put(key, mBitmaps[i]);
                                }
                            } else {
                                mBitmaps[i] = cachedBitmap;
                            }
                        } else {
                            mBitmaps[i] = BitmapUtil.loadBitmap(mContext, key);
                        }
                    }
                    if (mBitmaps[i] != null && !mBitmaps[i].isRecycled()) {
                        mTextures[i] = BitmapUtil.bindBitmap(mBitmaps[i]);
                    }
                }
            }
        }

        setWidth(source.getWidth());
        setHeight(source.getHeight());
        onDrawFrame();
    }

    @Override
    protected void initShaderHandles() {
        super.initShaderHandles();
        for (int i = 0; i < mTextureNum - 1; i++) {

            mTextureHandles[i] = GLES20.glGetUniformLocation(mProgramHandle, UNIFORM_TEXTURE + (i + 2));
        }
    }

    @Override
    protected void bindShaderTextures() {
        super.bindShaderTextures();
        for (int i = 0; i < mTextureNum - 1; i++) {
            if (mTextures[i] != 0) {
                int tex = GLES20.GL_TEXTURE1 + i;
                GLES20.glActiveTexture(tex);
                GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, mTextures[i]);
                GLES20.glUniform1i(mTextureHandles[i], i + 1);
            }
        }
    }
}
