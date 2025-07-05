package com.slideshow.maker;

import static com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.multidex.MultiDex;
import androidx.multidex.MultiDexApplication;

import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.LoggingBehavior;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.library.ads.code.admanager.AdLoad_AppOpenCallback;
import com.library.ads.code.admanager.OpenAdManager;
import com.slideshow.maker.ads.AdsConsentManager;
import com.slideshow.maker.features.splash.SplashActivity;
import com.slideshow.maker.storage.data.StorageLocal;
import com.slideshow.maker.utils.LanguageUtils;
import com.triple.photo.video.maker.BuildConfig;

import java.util.List;
import java.util.Locale;

public class VideoMakerApp extends MultiDexApplication {

    private volatile static VideoMakerApp instance = null;
    private FirebaseAnalytics firebaseAnalytics;

    public static VideoMakerApp getInstance() {
        return instance;
    }

    @Override
    public void attachBaseContext(Context context) {
        super.attachBaseContext(LanguageUtils.getInstance().setLocale(context));
        MultiDex.install(this);
    }

    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        LanguageUtils.getInstance().setLocale(this);
    }

    private Activity currentActivity;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
//        AdsConsentManager.getInstance().init(this, object : AdsConsentManager.OnReloadAds {
//            override fun reloadAds(canRequestAds: Boolean) = initDataX()
//            override fun onDismiss() = initDataX()
//        })
        AudienceNetworkInitializeHelper.initialize(this, BuildConfig.DEBUG);
        firebaseAnalytics = FirebaseAnalytics.getInstance(this);
        firebaseAnalytics.setAnalyticsCollectionEnabled(!BuildConfig.DEBUG);
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(!BuildConfig.DEBUG);

        // Facebook SDK setup
        FacebookSdk.sdkInitialize(getApplicationContext());
        FacebookSdk.setAutoInitEnabled(true);
        FacebookSdk.fullyInitialize();
        FacebookSdk.setAdvertiserIDCollectionEnabled(true);
        FacebookSdk.setAutoLogAppEventsEnabled(true);
        FacebookSdk.setIsDebugEnabled(true);
        FacebookSdk.addLoggingBehavior(LoggingBehavior.APP_EVENTS);
        AppEventsLogger.activateApp(this);

        // WebView process name fix for Android P+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            String processName = getProcessName();
            String packageName = this.getPackageName();
            if (!packageName.equals(processName)) {
                WebView.setDataDirectorySuffix(processName);
            }
        }

        // Init local storage
        StorageLocal.init(this).build();
        if (StorageLocal.get("countryLocate") == null) {
            Configuration locateConfig = getResources().getConfiguration();
            Locale locale = locateConfig.getLocales().get(0);
            String country = locale.getCountry();
            StorageLocal.put("countryLocate", country);
        }

        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {}

            @Override
            public void onActivityStarted(Activity activity) {
                currentActivity=activity;
            }

            @Override
            public void onActivityResumed(Activity activity) {
                currentActivity=activity;
                Bundle params = new Bundle();
                params.putString(FirebaseAnalytics.Param.SCREEN_NAME, activity.getClass().getSimpleName());
                params.putString(FirebaseAnalytics.Param.SCREEN_CLASS, activity.getClass().getSimpleName());
                firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, params);
            }

            @Override
            public void onActivityPaused(Activity activity) {
                if(currentActivity==activity){
                    currentActivity=null;
                }
            }

            @Override
            public void onActivityStopped(Activity activity) {
                if(currentActivity==activity){
                    currentActivity=null;
                }
            }

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {}

            @Override
            public void onActivityDestroyed(Activity activity) {}
        });
        ProcessLifecycleOwner.get().getLifecycle().addObserver(lifecycleEventObserver);
    }
    final private LifecycleEventObserver lifecycleEventObserver = (lifecycleOwner, event) -> {
        if (event == Lifecycle.Event.ON_START) {
            if (currentActivity != null && !(currentActivity instanceof SplashActivity) && !(currentActivity instanceof AdActivity)) {
                OpenAdManager openAdManager = new OpenAdManager(
                        currentActivity,
                        List.of("ca-app-pub-9407055650066012/4808007531"),
                        new AdLoad_AppOpenCallback() {
                            @Override
                            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                Log.e("OpenAd", "Ad failed to load: " + loadAdError.getMessage());
                            }

                            @Override
                            public void onAdLoaded() {
                                Log.d("OpenAd", "Ad loaded successfully.");
                            }

                            @Override
                            public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull AppOpenAd appOpenAd) {
                                Log.d("OpenAd", "Ad paid event triggered.");
                            }
                        }
                );
                if (find_remoteConfig_ad(AdConfig.APP_RESUME_APP_OPEN).isOn()) {
                    openAdManager.loadAndShowAds(()->null);
                }
            }
        }
    };
}
