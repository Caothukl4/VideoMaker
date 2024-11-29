package com.slideshow.maker.appstate.internal;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

import androidx.annotation.RestrictTo;
import static androidx.annotation.RestrictTo.Scope.LIBRARY;

@RestrictTo(LIBRARY)
class NoOpComponentCallbacks2 implements ComponentCallbacks2 {

  //@formatter:off
  @Override public void onTrimMemory(int level) {}
  @Override public void onConfigurationChanged(Configuration newConfig) {}
  @Override public void onLowMemory() {}
  //@formatter:on
}
