package com.slideshow.maker.appstate.internal;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import static androidx.annotation.RestrictTo.Scope.LIBRARY;
import android.util.Log;

import java.util.concurrent.atomic.AtomicBoolean;

import static android.content.Intent.ACTION_SCREEN_OFF;
import static com.slideshow.maker.appstate.AppState.BACKGROUND;
import static com.slideshow.maker.appstate.AppState.FOREGROUND;

import com.slideshow.maker.appstate.AppState;
import com.slideshow.maker.appstate.AppStateListener;

@RestrictTo(LIBRARY)
public final class DefaultAppStateRecognizer implements AppStateRecognizer {

  private static final String TAG = "AppStateMonitor";

  @NonNull private final CompositeAppStateListener compositeListener = new CompositeAppStateListener();
  @NonNull private final ActivityLifecycleCallbacks activityStartedCallback = new ActivityStartedCallback();
  @NonNull private final ComponentCallbacks2 uiHiddenCallback = new UiHiddenCallback();
  @NonNull private final BroadcastReceiver screenOffBroadcastReceiver = new ScreenOffBroadcastReceiver();
  @NonNull private final AtomicBoolean isFirstLaunch = new AtomicBoolean(true);

  @NonNull private final Application app;

  @NonNull private AppState appState = BACKGROUND;
  private boolean isRunning;

  public DefaultAppStateRecognizer(@NonNull Application app) {
    this.app = app;
  }

  @Override
  public void addListener(@NonNull AppStateListener listener) {
    compositeListener.addListener(listener);
  }

  @Override
  public void removeListener(@NonNull AppStateListener listener) {
    compositeListener.removeListener(listener);
  }

  @Override
  public void start() {
    isRunning = true;

    app.registerActivityLifecycleCallbacks(activityStartedCallback);
    app.registerComponentCallbacks(uiHiddenCallback);
    app.registerReceiver(screenOffBroadcastReceiver, new IntentFilter(ACTION_SCREEN_OFF));
  }

  @Override
  public void stop() {
    if (!isRunning) {
      Log.w(TAG, "Attempted to stop already stopped AppStateMonitor. Ignoring this call.");
      return;
    }

    app.unregisterActivityLifecycleCallbacks(activityStartedCallback);
    app.unregisterComponentCallbacks(uiHiddenCallback);
    app.unregisterReceiver(screenOffBroadcastReceiver);

    isRunning = false;
  }

  @NonNull
  @Override
  public AppState getAppState() {
    return appState;
  }

  private boolean isAppInForeground() {
    return appState == FOREGROUND;
  }

  private boolean isAppInBackground() {
    return appState == BACKGROUND;
  }

  private void onAppDidEnterForeground() {
    appState = FOREGROUND;
    compositeListener.onAppDidEnterForeground();
  }

  private void onAppDidEnterBackground() {
    appState = BACKGROUND;
    compositeListener.onAppDidEnterBackground();
  }

  private class ActivityStartedCallback extends NoOpActivityLifecycleCallbacks {

    @Override
    public void onActivityStarted(Activity activity) {
      if (isFirstLaunch.compareAndSet(true, false)) {
        onAppDidEnterForeground();
        return;
      }

      if (isAppInBackground()) {
        onAppDidEnterForeground();
      }
    }
  }

  private class UiHiddenCallback extends NoOpComponentCallbacks2 {

    @Override
    public void onTrimMemory(int level) {
      if (level >= TRIM_MEMORY_UI_HIDDEN && isAppInForeground()) {
        onAppDidEnterBackground();
      }
    }
  }

  private class ScreenOffBroadcastReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
      if (isAppInForeground()) {
        onAppDidEnterBackground();
      }
    }
  }
}
