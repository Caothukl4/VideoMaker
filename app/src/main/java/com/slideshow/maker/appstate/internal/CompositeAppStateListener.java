package com.slideshow.maker.appstate.internal;


import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import static androidx.annotation.RestrictTo.Scope.LIBRARY;
import com.slideshow.maker.appstate.AppStateListener;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@RestrictTo(LIBRARY)
class CompositeAppStateListener implements AppStateListener {

  @NonNull
  private final List<AppStateListener> listeners = new CopyOnWriteArrayList<>();

  @Override
  public void onAppDidEnterForeground() {
    for (AppStateListener listener : listeners) {
      listener.onAppDidEnterForeground();
    }
  }

  @Override
  public void onAppDidEnterBackground() {
    for (AppStateListener listener : listeners) {
      listener.onAppDidEnterBackground();
    }
  }

  void addListener(@NonNull AppStateListener listener) {
    listeners.add(listener);
  }

  void removeListener(@NonNull AppStateListener listener) {
    listeners.remove(listener);
  }
}
