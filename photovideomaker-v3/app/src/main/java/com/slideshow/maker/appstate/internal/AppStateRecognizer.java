package com.slideshow.maker.appstate.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import static androidx.annotation.RestrictTo.Scope.LIBRARY;

import com.slideshow.maker.appstate.AppState;
import com.slideshow.maker.appstate.AppStateListener;

@RestrictTo(LIBRARY)
public interface AppStateRecognizer {

  void addListener(@NonNull AppStateListener listener);

  void removeListener(@NonNull AppStateListener listener);

  void start();

  void stop();

  @NonNull
  AppState getAppState();
}
