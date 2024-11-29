package com.slideshow.maker.appstate;

import android.app.Application;

import androidx.annotation.NonNull;

import com.slideshow.maker.appstate.internal.AppStateObservableOnSubscribe;
import com.slideshow.maker.appstate.internal.DefaultAppStateRecognizer;

import io.reactivex.Observable;

public final class RxAppStateMonitor {

    /**
     * Creates a new {@link Observable} that emits {@link AppState} items
     * whenever the app goes into background and comes back into foreground.
     *
     * @param app the application to monitor for app state changes
     * @return a new {@link Observable} that emits app state changes
     */
    @NonNull
    public static Observable<AppState> monitor(@NonNull Application app) {
        return Observable.create(new AppStateObservableOnSubscribe(new DefaultAppStateRecognizer(app)));
    }
}