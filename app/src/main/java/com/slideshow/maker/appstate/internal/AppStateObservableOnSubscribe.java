package com.slideshow.maker.appstate.internal;


import static com.slideshow.maker.appstate.AppState.BACKGROUND;
import static com.slideshow.maker.appstate.AppState.FOREGROUND;
import static androidx.annotation.RestrictTo.Scope.LIBRARY;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

import com.slideshow.maker.appstate.AppState;
import com.slideshow.maker.appstate.AppStateListener;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Cancellable;

@RestrictTo(LIBRARY)
public final class AppStateObservableOnSubscribe implements ObservableOnSubscribe<AppState> {

    @NonNull
    private final AppStateRecognizer recognizer;

    public AppStateObservableOnSubscribe(@NonNull AppStateRecognizer recognizer) {
        this.recognizer = recognizer;
    }

    @Override
    public void subscribe(@NonNull final ObservableEmitter<AppState> appStateEmitter) throws Exception {
        final AppStateListener appStateListener = new AppStateListener() {
            @Override
            public void onAppDidEnterForeground() {
                appStateEmitter.onNext(FOREGROUND);
            }

            @Override
            public void onAppDidEnterBackground() {
                appStateEmitter.onNext(BACKGROUND);
            }
        };

        appStateEmitter.setCancellable(new Cancellable() {
            @Override
            public void cancel() throws Exception {
                recognizer.removeListener(appStateListener);
                recognizer.stop();
            }
        });

        recognizer.addListener(appStateListener);
        recognizer.start();
    }
}