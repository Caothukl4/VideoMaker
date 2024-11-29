package com.slideshow.video.segment.VideoMakerlayer;

import android.graphics.RectF;

import java.util.ArrayList;
import java.util.List;

import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.BitmapInfo;

public abstract class MovieLayer {

    protected List<BitmapInfo> prewedding_mBitmapInfos = new ArrayList<BitmapInfo>();
    protected RectF prewedding_mViewprotRect = new RectF();

    protected MovieLayer prewedding_mParentLayer;
    protected AvailableRect[] prewedding_mBaseChildAvailableRect;
    protected float[] prewedding_NEXT_AVAILABLE_RECT;
    private String prewedding_subtitle;

    public abstract void prewedding_drawFrame(GLESCanvas canvas, float progress);

    public AvailableRect[] getChildLayerRects(float progress) {
        return prewedding_mBaseChildAvailableRect;
    }

    public void prewedding_setParentLayer(MovieLayer parentLayer) {
        prewedding_mParentLayer = parentLayer;
    }

    public void prewedding_setViewprot(int l, int t, int r, int b) {
        prewedding_mViewprotRect.set(l, t, r, b);
        if (prewedding_NEXT_AVAILABLE_RECT == null || prewedding_NEXT_AVAILABLE_RECT.length == 0 || prewedding_NEXT_AVAILABLE_RECT.length % 5 != 0) {
            AvailableRect availableRect = new AvailableRect();
            availableRect.prewedding_rectF = new RectF(prewedding_mViewprotRect);
            availableRect.prewedding_rotation = 0;
            prewedding_mBaseChildAvailableRect = new AvailableRect[]{availableRect};
            return;
        }
        prewedding_mBaseChildAvailableRect = new AvailableRect[prewedding_NEXT_AVAILABLE_RECT.length / 5];
        for (int i = 0; i < prewedding_NEXT_AVAILABLE_RECT.length; i += 5) {
            float x1 = prewedding_NEXT_AVAILABLE_RECT[i];
            float y1 = prewedding_NEXT_AVAILABLE_RECT[i + 1];
            float x2 = prewedding_NEXT_AVAILABLE_RECT[i + 2];
            float y2 = prewedding_NEXT_AVAILABLE_RECT[i + 3];
            float rotation = prewedding_NEXT_AVAILABLE_RECT[i + 4];

            AvailableRect availableRect = new AvailableRect();
            availableRect.prewedding_rectF = new RectF(
                    l + prewedding_mViewprotRect.width() * x1,
                    t + prewedding_mViewprotRect.height() * y1,
                    l + prewedding_mViewprotRect.width() * x2,
                    t + prewedding_mViewprotRect.height() * y2);
            availableRect.prewedding_rotation = rotation;
            prewedding_mBaseChildAvailableRect[i / 5] = availableRect;
        }
    }

    public abstract int prewedding_getRequiredPhotoNum();

    public void prewedding_allocPhotos(List<BitmapInfo> bitmapInfos) {
        prewedding_mBitmapInfos.clear();
        prewedding_mBitmapInfos.addAll(bitmapInfos);
    }

    public abstract void prepare();

    public abstract void release();
}
