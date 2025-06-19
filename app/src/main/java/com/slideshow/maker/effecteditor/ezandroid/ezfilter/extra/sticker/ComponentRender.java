package com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.sticker;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.opengl.GLES20;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.cache.IBitmapCache;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.util.BitmapUtil;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.sticker.model.Component;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.sticker.model.ScreenAnchor;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;


public class ComponentRender {

    private Context mContext;
    private Component mComponent;
    private IBitmapCache mBitmapCache;

    private int mTexture;


    private int mLastIndex = -1;

    private long mStartTime = -1;


    private FloatBuffer mRenderVertices;


    private ScreenAnchor mScreenAnchor;

    public ComponentRender(Context context, Component component) {
        mContext = context;
        mComponent = component;


        mRenderVertices = ByteBuffer.allocateDirect(32)
                .order(ByteOrder.nativeOrder())
                .asFloatBuffer();
    }


    public void setBitmapCache(IBitmapCache bitmapCache) {
        mBitmapCache = bitmapCache;
    }


    public void setScreenAnchor(ScreenAnchor screenAnchor) {
        mScreenAnchor = screenAnchor;
    }


    public void updateRenderVertices(int width, int height) {
        PointF screenLeftPoint = mScreenAnchor.getLeftAnchorPoint();
        PointF screenRightPoint = mScreenAnchor.getRightAnchorPoint();
        PointF textureLeftPoint = mComponent.textureAnchor.getLeftAnchorPoint();
        PointF textureRightPoint = mComponent.textureAnchor.getRightAnchorPoint();

        float w = mComponent.width;
        float h = mComponent.height;


        float rate = distanceOf(screenLeftPoint, screenRightPoint) / distanceOf(textureLeftPoint, textureRightPoint);
        textureLeftPoint.x = textureLeftPoint.x * rate;
        textureLeftPoint.y = textureLeftPoint.y * rate;
        textureRightPoint.x = textureRightPoint.x * rate;
        textureRightPoint.y = textureRightPoint.y * rate;
        w = w * rate;
        h = h * rate;


        PointF leftTop = new PointF(screenLeftPoint.x - textureLeftPoint.x, screenLeftPoint.y + textureLeftPoint.y);
        PointF leftBottom = new PointF(leftTop.x, leftTop.y - h);
        PointF rightTop = new PointF(leftTop.x + w, leftTop.y);
        PointF rightBottom = new PointF(rightTop.x, leftBottom.y);


        double angle;
        if (mScreenAnchor.roll == ScreenAnchor.INVALID_VALUE) {

            PointF beforeRotatePoint = new PointF(leftTop.x + textureRightPoint.x, leftTop.y - textureRightPoint.y);

            float a = distanceOf(screenLeftPoint, beforeRotatePoint);
            float b = distanceOf(screenLeftPoint, screenRightPoint);
            float c = distanceOf(beforeRotatePoint, screenRightPoint);

            angle = Math.acos((a * a + b * b - c * c) / (2 * a * b));


            if (screenRightPoint.x < beforeRotatePoint.x && screenRightPoint.y < 2 * screenLeftPoint.y - beforeRotatePoint.y) {
                angle = -angle;
            }
        } else {
            angle = (180.0 - mScreenAnchor.roll) / 180.0 * 3.14;
        }


        leftTop = getRotateVertices(leftTop, screenLeftPoint, angle);
        leftBottom = getRotateVertices(leftBottom, screenLeftPoint, angle);
        rightTop = getRotateVertices(rightTop, screenLeftPoint, angle);
        rightBottom = getRotateVertices(rightBottom, screenLeftPoint, angle);


        leftTop = transVerticesToOpenGL(leftTop, width, height);
        leftBottom = transVerticesToOpenGL(leftBottom, width, height);
        rightTop = transVerticesToOpenGL(rightTop, width, height);
        rightBottom = transVerticesToOpenGL(rightBottom, width, height);


        float vertices[] = new float[8];
        vertices[0] = rightBottom.x;
        vertices[1] = rightBottom.y;
        vertices[2] = leftBottom.x;
        vertices[3] = leftBottom.y;
        vertices[4] = rightTop.x;
        vertices[5] = rightTop.y;
        vertices[6] = leftTop.x;
        vertices[7] = leftTop.y;

        mRenderVertices.clear();
        mRenderVertices.put(vertices);
    }


    public void onDraw(int textureHandle, int positionHandle, int textureCoordHandle, FloatBuffer textureVertices) {
        mRenderVertices.position(0);
        textureVertices.position(0);

        if (mStartTime == -1) {
            mStartTime = System.currentTimeMillis();
        }
        long currentTime = System.currentTimeMillis();
        long position = (currentTime - mStartTime) % mComponent.duration;

        int currentIndex = Math.round((mComponent.length - 1) * 1.0f / mComponent.duration * position);

        String path = mComponent.resources.get(currentIndex);
        Bitmap bitmap = mBitmapCache.get(path);
        if (bitmap == null || bitmap.isRecycled()) {
            bitmap = BitmapUtil.loadBitmap(mContext, path, mComponent.width, mComponent.height);
            if (bitmap != null && !bitmap.isRecycled()) {








                mBitmapCache.put(path, bitmap);
            } else {
                return;
            }
        }


        if (mLastIndex != currentIndex) {
            if (mTexture != 0) {
                int[] tex = new int[1];
                tex[0] = mTexture;
                GLES20.glDeleteTextures(1, tex, 0);
                mTexture = 0;
            }
            mTexture = BitmapUtil.bindBitmap(bitmap);
        }

        GLES20.glActiveTexture(GLES20.GL_TEXTURE2);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, mTexture);
        GLES20.glUniform1i(textureHandle, 2);

        GLES20.glVertexAttribPointer(positionHandle, 2, GLES20.GL_FLOAT, false, 0, mRenderVertices);
        GLES20.glVertexAttribPointer(textureCoordHandle, 2, GLES20.GL_FLOAT, false, 0, textureVertices);

        GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4);

        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);

        mLastIndex = currentIndex;
    }


    public void destroy() {
        if (mTexture != 0) {
            int[] tex = new int[1];
            tex[0] = mTexture;
            GLES20.glDeleteTextures(1, tex, 0);
            mTexture = 0;
        }
    }

    private PointF getRotateVertices(PointF point, PointF anchorPoint, double angle) {
        return new PointF(
                (float) ((point.x - anchorPoint.x) * Math.cos(angle) -
                        (point.y - anchorPoint.y) * Math.sin(angle) + anchorPoint.x),
                (float) ((point.x - anchorPoint.x) * Math.sin(angle) +
                        (point.y - anchorPoint.y) * Math.cos(angle) + anchorPoint.y));
    }

    private PointF transVerticesToOpenGL(PointF point, float width, float height) {
        return new PointF((point.x - width / 2) / (width / 2),
                (point.y - height / 2) / (height / 2));
    }

    private float distanceOf(PointF p0, PointF p1) {
        return (float) Math.sqrt((p0.x - p1.x) * (p0.x - p1.x) + (p0.y - p1.y) * (p0.y - p1.y));
    }
}
