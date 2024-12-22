package com.slideshow.maker.ads.nativev2;

import android.view.View;

import com.slideshow.maker.ads.natip.NativeSmallViewLight;


public interface AdsNativeListener {

    void onLoaded(boolean isLoaded, NativeSmallViewLight nativeCustom);

    void onClick();

    default void bindingViewAds(View view) {

    }

    default void onAdDismissed() {

    }
}
