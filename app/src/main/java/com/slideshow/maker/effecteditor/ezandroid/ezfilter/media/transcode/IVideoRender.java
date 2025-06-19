package com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.transcode;

import android.graphics.SurfaceTexture;


public interface IVideoRender {


    void drawFrame(long time);

    SurfaceTexture getSurfaceTexture();
}
