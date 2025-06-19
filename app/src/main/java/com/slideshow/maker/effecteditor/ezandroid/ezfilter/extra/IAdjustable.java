package com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra;


public interface IAdjustable {


    void adjust(float progress);


    default float getProgress() {
        return 0;
    }
}
