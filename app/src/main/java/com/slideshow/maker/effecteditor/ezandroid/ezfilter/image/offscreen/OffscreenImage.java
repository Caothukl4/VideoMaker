package com.slideshow.maker.effecteditor.ezandroid.ezfilter.image.offscreen;

import static javax.microedition.khronos.opengles.GL10.GL_RGBA;
import static javax.microedition.khronos.opengles.GL10.GL_UNSIGNED_BYTE;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.os.Build;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.GLRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.RenderPipeline;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment.EGLEnvironment;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.image.BitmapInput;

import java.nio.IntBuffer;
import java.util.List;


@TargetApi(Build.VERSION_CODES.JELLY_BEAN_MR1)
public class OffscreenImage {

    private RenderPipeline mPipeline;

    private EGLEnvironment mEgl;
    private EGLEnvironment.EglSurface mInputSurface;

    private int mWidth;
    private int mHeight;

    private Bitmap mBitmap;

    public OffscreenImage(Bitmap bitmap) {
        mBitmap = bitmap;

        initRenderSize();
        initPipeline();
    }

    private void initRenderSize() {
        mWidth = mBitmap.getWidth();
        mHeight = mBitmap.getHeight();


        mEgl = new EGLEnvironment(EGL14.eglGetCurrentContext(), false);

        mInputSurface = mEgl.createOffscreen(mWidth, mHeight);

        mInputSurface.makeCurrent();
    }

    private void initPipeline() {
        BitmapInput bitmapInput = new BitmapInput(mBitmap);
        mPipeline = new RenderPipeline();
        mPipeline.onSurfaceCreated(null, null);
        mPipeline.setStartPointRender(bitmapInput);
        mPipeline.addEndPointRender(new GLRender());
    }

    public void addFilterRender(FBORender filterRender) {
        mPipeline.addFilterRender(filterRender);
    }

    public void removeFilterRender(FBORender filterRender) {
        mPipeline.removeFilterRender(filterRender);
    }

    public List<FBORender> getFilterRenders() {
        return mPipeline.getFilterRenders();
    }

    public int getWidth() {
        return mWidth;
    }

    public int getHeight() {
        return mHeight;
    }

    public Bitmap capture(int width, int height) {
        mPipeline.onSurfaceChanged(null, width, height);
        mPipeline.startRender();
        mPipeline.onDrawFrame(null);

        int[] iat = new int[mWidth * mHeight];
        IntBuffer ib = IntBuffer.allocate(width * height);
        GLES20.glReadPixels(0, 0, width, height, GL_RGBA, GL_UNSIGNED_BYTE, ib);

        int[] ia = ib.array();
        for (int i = 0; i < mHeight; i++) {
            System.arraycopy(ia, i * mWidth, iat, (mHeight - i - 1) * mWidth, mWidth);
        }
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmap.copyPixelsFromBuffer(IntBuffer.wrap(iat));

        mPipeline.onSurfaceDestroyed();


        mInputSurface.release();
        mEgl.release();
        return bitmap;
    }

    public Bitmap capture() {
        return capture(mWidth, mHeight);
    }
}
