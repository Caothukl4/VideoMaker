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
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import com.library.ads.code.admanager_v1_9.analyticsManager.AdEventTracker;
import com.library.ads.code.admanager_v1_9.analyticsManager.ROASReportingManager;
import com.library.ads.code.admanager_v1_9.analyticsManager.UserSegmentationManager;
import com.slideshow.maker.features.intro.IntroActivity;
import com.slideshow.maker.storage.data.StorageLocal;
import com.facebook.LoggingBehavior;
import com.slideshow.maker.utils.LanguageUtils;
import com.tiktok.TikTokBusinessSdk;
import com.triple.photo.video.maker.BuildConfig;
import com.triple.photo.video.maker.R;

import org.json.JSONObject;

import java.util.Locale;



public class  VideoMakerApp extends MultiDexApplication {

    private volatile static VideoMakerApp instance = null;
    private static ROASReportingManager roasManager;
    private static UserSegmentationManager userSegmentationManager;
    private static AdEventTracker adEventTracker;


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
    public static ROASReportingManager getRoasManager() {
        return roasManager;
    }

    public static UserSegmentationManager getUserSegmentationManager() {
        return userSegmentationManager;
    }

    public static AdEventTracker getAdEventTracker(){
        return adEventTracker;
    }

    public void onCreate() {
        super.onCreate();
        instance = this;
        FacebookSdk.sdkInitialize(getApplicationContext());
        FacebookSdk.setAutoInitEnabled(true);
        FacebookSdk.fullyInitialize();
        FacebookSdk.setAdvertiserIDCollectionEnabled(true);
        FacebookSdk.setAutoLogAppEventsEnabled(true);
        FacebookSdk.setIsDebugEnabled(true);
        FacebookSdk.addLoggingBehavior(LoggingBehavior.APP_EVENTS);

        //inir analytic manager
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this);
        roasManager = new ROASReportingManager(this);
        userSegmentationManager = new UserSegmentationManager(this);
        adEventTracker = new AdEventTracker(firebaseAnalytics);
        FirebaseAnalytics.getInstance(this).setAnalyticsCollectionEnabled(!BuildConfig.DEBUG);
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(!BuildConfig.DEBUG);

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
