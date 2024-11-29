package com.slideshow.maker.ads;

import android.view.View;


public interface AdsAppListener {

    void onLoaded(boolean isLoaded);

    void onClick();

    default void bindingViewAds(View view) {

    }

    default void onAdDismissed() {

    }
}
