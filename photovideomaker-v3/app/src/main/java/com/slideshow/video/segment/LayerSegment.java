package com.slideshow.video.segment;

import com.slideshow.video.segment.VideoMakerlayer.MovieLayer;


public class LayerSegment extends AbsLayerSegment {

    public LayerSegment(MovieLayer[] layers, int duration) {
        super(duration);
        prewedding_mLayers = layers;
    }

    @Override
    protected MovieLayer[] initLayers() {
        return prewedding_mLayers;
    }
}
