package com.slideshow.video.opengl;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;

public interface GLESCanvas {

    GLId getGLId();


    void setSize(int width, int height);

    void clearBuffer();

    void clearBuffer(float[] argb);

    void setAlpha(float alpha);

    float getAlpha();

    void multiplyAlpha(float alpha);

    void translate(float x, float y, float z);

    void translate(float x, float y);

    void scale(float sx, float sy, float sz);

    void rotate(float angle, float x, float y, float z);

    void multiplyMatrix(float[] matrix, int offset);

    void save();

    void save(int saveFlags);

    int SAVE_FLAG_ALL = 0xFFFFFFFF;
    int SAVE_FLAG_ALPHA = 0x01;
    int SAVE_FLAG_MATRIX = 0x02;


    void restore();


    void drawLine(float x1, float y1, float x2, float y2, GLPaint paint);


    void drawRect(float x1, float y1, float x2, float y2, GLPaint paint);

    void fillRect(float x, float y, float width, float height, int color);

    void drawTexture(
            BasicTexture texture, int x, int y, int width, int height);

    void drawMesh(BasicTexture tex, int x, int y, int xyBuffer,
                         int uvBuffer, int indexBuffer, int indexCount);

    void drawTexture(BasicTexture texture, RectF source, RectF target);

    void drawTexture(BasicTexture texture, float[] mTextureTransform,
                            int x, int y, int w, int h);


    void drawMixed(BasicTexture from, int toColor,
                          float ratio, int x, int y, int w, int h);


    void drawMixed(BasicTexture from, int toColor,
                          float ratio, RectF src, RectF target);


    boolean unloadTexture(BasicTexture texture);

    void deleteBuffer(int bufferId);


    void deleteRecycledResources();

    
    void dumpStatisticsAndClear();

    void beginRenderTarget(RawTexture texture);

    void endRenderTarget();


    void setTextureParameters(BasicTexture texture);


    void initializeTextureSize(BasicTexture texture, int format, int type);


    void initializeTexture(BasicTexture texture, Bitmap bitmap);


    void texSubImage2D(BasicTexture texture, int xOffset, int yOffset,
                              Bitmap bitmap,
                              int format, int type);


    int uploadBuffer(java.nio.FloatBuffer buffer);


    int uploadBuffer(java.nio.ByteBuffer buffer);


    void recoverFromLightCycle();


    void getBounds(Rect bounds, int x, int y, int width, int height);


    void unbindArrayBuffer();

    void rebindArrayBuffer();

}
