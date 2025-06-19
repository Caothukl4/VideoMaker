package com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.cache;

import android.graphics.Bitmap;


public interface IBitmapCache {

    Bitmap get(String key);

    void put(String key, Bitmap bitmap);

    void clear();
}
