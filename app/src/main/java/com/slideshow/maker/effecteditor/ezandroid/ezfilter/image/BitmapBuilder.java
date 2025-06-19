package com.slideshow.maker.effecteditor.ezandroid.ezfilter.image;

import android.graphics.Bitmap;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.EZFilter;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FilterRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment.IFitView;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.IAdjustable;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.image.offscreen.OffscreenImage;



public class BitmapBuilder extends EZFilter.Builder {

    private Bitmap mBitmap;

    private BitmapInput mBitmapInput;

    public BitmapBuilder(Bitmap bitmap) {
        mBitmap = bitmap;
    }

    public Bitmap output() {

        OffscreenImage offscreenImage = new OffscreenImage(mBitmap);
        for (FilterRender filterRender : mFilterRenders) {
            offscreenImage.addFilterRender(filterRender);
        }
        return offscreenImage.capture();
    }

    public Bitmap output(int width, int height) {

        OffscreenImage offscreenImage = new OffscreenImage(mBitmap);
        for (FilterRender filterRender : mFilterRenders) {
            offscreenImage.addFilterRender(filterRender);
        }
        return offscreenImage.capture(width, height);
    }

    @Override
    public FBORender getStartPointRender(IFitView view) {
        if (mBitmapInput == null) {
            mBitmapInput = new BitmapInput(mBitmap);
        }
        return mBitmapInput;
    }

    @Override
    public float getAspectRatio(IFitView view) {
        return mBitmap.getWidth() * 1.0f / mBitmap.getHeight();
    }

    @Override
    public BitmapBuilder addFilter(FilterRender filterRender) {
        return (BitmapBuilder) super.addFilter(filterRender);
    }

    @Override
    public <T extends FilterRender & IAdjustable> BitmapBuilder addFilter(T filterRender, float progress) {
        return (BitmapBuilder) super.addFilter(filterRender, progress);
    }

    @Override
    public BitmapBuilder enableRecord(String outputPath, boolean recordVideo, boolean recordAudio) {
        return (BitmapBuilder) super.enableRecord(outputPath, recordVideo, recordAudio);
    }
}
