package com.slideshow.maker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.Log;
import android.webkit.WebView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.multidex.MultiDex;
import androidx.multidex.MultiDexApplication;

import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsLogger;
import com.google.firebase.FirebaseApp;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import com.slideshow.maker.features.intro.IntroActivity;
import com.slideshow.maker.storage.data.StorageLocal;
import com.facebook.LoggingBehavior;
import com.slideshow.maker.utils.LanguageUtils;
import com.tiktok.TikTokBusinessSdk;
import com.triple.photo.video.maker.R;

import org.json.JSONObject;

import java.util.Locale;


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

    public void onCreate() {
        super.onCreate();
        instance = this;
//
//        // Khởi tạo Facebook SDK
//        FacebookSdk.sdkInitialize(this);
//        AppEventsLogger.activateApp(this);
//        FirebaseApp.initializeApp(this);
//        AppEventsLogger.activateApp(this);
//        // Khởi tạo InMobi SDK
//        // Khởi tạo InMobi SDK
//        JSONObject config = new JSONObject();
//        InMobiSdk.init(this, getString(R.string.inmobi_account_id),config, new SdkInitializationListener() {
//            @Override
//            public void onInitializationComplete(@Nullable Error error) {
//                if (error == null) {
//                    // SDK đã khởi tạo thành công
//                    System.out.println("InMobi SDK initialized successfully.");
//                } else {
//                    // Có lỗi khi khởi tạo SDK
//                    System.err.println("InMobi SDK initialization failed: " + error.getMessage());
//                }
//            }
//        });
////        AppMetricaConfig config = AppMetricaConfig.newConfigBuilder(getString(R.string.id_appmetriaca)).build();
////        AppMetrica.activate(this, config);
////        AppMetrica.enableActivityAutoTracking(this);
//        if (!TikTokBusinessSdk.isInitialized()) {
////            String correctToken = this.getResources().getString(R.string.correct_tiktok_business_app_access_token);
//
//            TikTokBusinessSdk.TTConfig ttConfig =
//                    new TikTokBusinessSdk.TTConfig(this)
//                            .disableLaunchLogging()
//                            .setAppId(getPackageName())
//                            .setTTAppId(getString(R.string.tiktok_app_id))
//                            // you may switch between setting a wrong token or not setting token at call
////                            .setAccessToken(correctToken)
//                            .setLogLevel(TikTokBusinessSdk.LogLevel.DEBUG);
//            TikTokBusinessSdk.initializeSdk(ttConfig);
//        }
        FacebookSdk.sdkInitialize(getApplicationContext());
        FacebookSdk.setAutoInitEnabled(true);
        FacebookSdk.fullyInitialize();
        FacebookSdk.setAdvertiserIDCollectionEnabled(true);
        FacebookSdk.setAutoLogAppEventsEnabled(true);
        FacebookSdk.setIsDebugEnabled(true);
        FacebookSdk.addLoggingBehavior(LoggingBehavior.APP_EVENTS);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            String processName = getProcessName();
            String packageName = this.getPackageName();
            if (!packageName.equals(processName)) {
                WebView.setDataDirectorySuffix(processName);
            }
        }


        StorageLocal.init(this).build();
        if (StorageLocal.get("countryLocate") == null) {
            Configuration locateConfig = getResources().getConfiguration();
            Locale locale = locateConfig.getLocales().get(0); // Locale đầu tiên
            String country = locale.getCountry();
            StorageLocal.put("countryLocate", country);
        }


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
