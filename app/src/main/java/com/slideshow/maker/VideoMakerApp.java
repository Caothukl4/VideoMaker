package com.slideshow.maker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;

import androidx.annotation.NonNull;
import androidx.multidex.MultiDex;
import androidx.multidex.MultiDexApplication;

import com.slideshow.maker.ads.AdsManager;
import com.slideshow.maker.storage.data.StorageLocal;
import com.facebook.FacebookSdk;
import com.facebook.LoggingBehavior;
import com.slideshow.maker.utils.LanguageUtils;
import com.tiktok.TikTokBusinessSdk;
import com.triple.photo.video.maker.R;

public class VideoMakerApp extends MultiDexApplication {

    private volatile static VideoMakerApp instance = null;

    public static VideoMakerApp getInstance() {
        return instance;
    }


    public void attachBaseContext(Context context) {
        super.attachBaseContext(LanguageUtils.getInstance().setLocale(context));
        MultiDex.install(this);
    }

    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        LanguageUtils.getInstance().setLocale(this);
    }

    @SuppressLint("CheckResult")
    public void onCreate() {
        super.onCreate();
        instance = this;
        FacebookSdk.addLoggingBehavior(LoggingBehavior.APP_EVENTS);
        FacebookSdk.setAutoLogAppEventsEnabled(true);
        FacebookSdk.setAdvertiserIDCollectionEnabled(true);
        FacebookSdk.setAutoInitEnabled(true);
        FacebookSdk.fullyInitialize();
        FacebookSdk.setIsDebugEnabled(true);
        FacebookSdk.addLoggingBehavior(LoggingBehavior.APP_EVENTS);

        if (!TikTokBusinessSdk.isInitialized()) {
//            String correctToken = this.getResources().getString(R.string.correct_tiktok_business_app_access_token);

            TikTokBusinessSdk.TTConfig ttConfig =
                    new TikTokBusinessSdk.TTConfig(this)
                            .disableLaunchLogging()
                            .setAppId(getPackageName())
                            .setTTAppId(getString(R.string.tiktok_app_id))
                            // you may switch between setting a wrong token or not setting token at call
//                            .setAccessToken(correctToken)
                            .setLogLevel(TikTokBusinessSdk.LogLevel.DEBUG);
            TikTokBusinessSdk.initializeSdk(ttConfig);
        }
        StorageLocal.init(this).build();

                            

        //        RxAppStateMonitor.monitor(this).subscribe(appState -> {
//            switch (appState) {
//                case FOREGROUND -> {
//                    AppOpenController.getInstance().showAppForegrounded();
//                    System.out.println("AppStateMonitor" + "FOREGROUND");
//                }
//                case BACKGROUND -> {
//                    AppOpenController.getInstance().loadAutoOpenApp();
//                    System.out.println("AppStateMonitor" + "BACKGROUND");
//                }
//            }
//        });
        /**
         *  AppStateMonitor appStateMonitor = AppStateMonitor.create(this);
         *         appStateMonitor.addListener(new AppStateListener() {
         *             @Override
         *             public void onAppDidEnterForeground() {
         *             System.out.println("AppStateMonitor" + 1);
         *             }
         *
         *             @Override
         *             public void onAppDidEnterBackground() {
         *                 System.out.println("AppStateMonitor" + 2);
         *             }
         *         });
         *         appStateMonitor.start();
         */
    }
    
}
