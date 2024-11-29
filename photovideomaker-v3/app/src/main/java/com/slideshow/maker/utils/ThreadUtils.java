package com.slideshow.maker.utils;

import io.reactivex.Completable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;

public class ThreadUtils {

    public static void runOnMainThread(Action action) {
        //https://github.com/ReactiveX/RxJava/wiki/Error-Handling-Operators
        Completable
                .fromAction(action)
                .subscribeOn(Schedulers.trampoline())
                .observeOn(Schedulers.trampoline())
                .onErrorComplete(error -> true).subscribe();
    }

    public static void ioThread(Action action) {
        Completable.fromAction(action).subscribeOn(Schedulers.io()).observeOn(Schedulers.trampoline()).subscribe();
    }
}
