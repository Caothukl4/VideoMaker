package com.slideshow.video.segment;

import java.util.ArrayList;
import java.util.List;

import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.VideoMakerlayer.MovieLayer;


public abstract class AbsLayerSegment extends MulitBitmapSegment {

    protected MovieLayer[] prewedding_mLayers;

    public AbsLayerSegment() {
        super();
        prewedding_mLayers = initLayers();
    }

    public AbsLayerSegment(int duration) {
        super(duration);
        prewedding_mLayers = initLayers();
    }

    protected abstract MovieLayer[] initLayers();

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentProgress) {
        if (prewedding_mLayers == null || prewedding_mLayers.length == 0) {
            return;
        }

        for (int i = 0; i < prewedding_mLayers.length; i++) {
            prewedding_mLayers[i].prewedding_drawFrame(canvas, segmentProgress);
        }
    }

    @Override
    public void setViewport(int l, int t, int r, int b) {
        super.setViewport(l, t, r, b);
        for (int i = 0; prewedding_mLayers != null && i < prewedding_mLayers.length; i++) {
            prewedding_mLayers[i].prewedding_setViewprot(l, t, r, b);
        }
    }

    @Override
    public int getRequiredPhotoNum() {
        int num = 0;
        for (int i = 0; prewedding_mLayers != null && i < prewedding_mLayers.length; i++) {
            num += prewedding_mLayers[i].prewedding_getRequiredPhotoNum();
        }
        return num;
    }

    @Override
    protected void onDataPrepared() {
        prewedding_allocPhotoToLayers();
        for(int i = 0; prewedding_mLayers !=null && i< prewedding_mLayers.length; i++){
            prewedding_mLayers[i].prepare();
        }
    }

    protected void prewedding_allocPhotoToLayers() {
        if (prewedding_mPhotos.size() == 0 || prewedding_mLayers == null || prewedding_mLayers.length == 0) {
            return;
        }
        int index = 0;
        List<BitmapInfo> photoDatas = new ArrayList<BitmapInfo>();
        for (MovieLayer layer : prewedding_mLayers) {
            photoDatas.clear();
            int required = layer.prewedding_getRequiredPhotoNum();
            while (required > 0) {
                if (index >= prewedding_mPhotos.size()) {
                    index = 0;
                }
                photoDatas.add(prewedding_mPhotoDataMap.get(prewedding_mPhotos.get(index)));
                --required;
                ++index;
            }
            layer.prewedding_allocPhotos(photoDatas);
        }
    }

    @Override
    public void onRelease() {
        super.onRelease();
        for(int i = 0; prewedding_mLayers !=null && i< prewedding_mLayers.length; i++){
            prewedding_mLayers[i].release();
        }
    }

    @Override
    protected boolean checkPrepared() {
        return false;
    }
}
