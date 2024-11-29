package com.slideshow.maker.model;

import com.google.android.gms.ads.nativead.NativeAd;

public class SliderItem {
    public int id;
    public String url;

    public SliderItem(int id) {
        this.id = id;
    }

    public SliderItem(String url) {
        this.url = url;
    }

    private NativeAd nativeAd;


    public SliderItem(int id, NativeAd nativeAd) {
        this.id = id;
        this.nativeAd = nativeAd;
    }

    public NativeAd getNativeAd() {
        return nativeAd;
    }

    public void setNativeAd(NativeAd nativeAd) {
        this.nativeAd = nativeAd;
    }
}
