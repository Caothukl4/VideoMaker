package com.slideshow.maker.effecteditor.ezandroid.ezfilter.core;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.cache.IBitmapCache;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.cache.LruBitmapCache;


public class FilterRender extends FBORender {
    public static int ownfilterType;
    protected IBitmapCache mBitmapCache = LruBitmapCache.getSingleInstance();
    public void setBitmapCache(IBitmapCache iBitmapCache) {
        this.mBitmapCache = iBitmapCache;
    }
    public IBitmapCache getBitmapCache() {
        return this.mBitmapCache;
    }
    public void setOwnfilterType(int i) {
        ownfilterType = i;
    }

}
