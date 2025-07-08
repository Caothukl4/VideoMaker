package com.slideshow.maker;

import static com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.WebView;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.multidex.MultiDex;
import androidx.multidex.MultiDexApplication;

import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.LoggingBehavior;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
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
    private Activity currentActivity;

    public static VideoMakerApp getInstance() {
        return instance;
    }

    /**
     * Set locale and install MultiDex on app launch.
     */
    @Override
    public void attachBaseContext(Context context) {
        super.attachBaseContext(LanguageUtils.getInstance().setLocale(context));
        MultiDex.install(this);
    }

    /**
     * Update app locale when device configuration changes (e.g., orientation, language).
     */
    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        LanguageUtils.getInstance().setLocale(this);
    }

    /**
     * Main entry point of the app.
     * Initializes Firebase, Facebook SDK, storage, and other global components.
     */
    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;

        // Init storage
        StorageLocal.init(this).build();

        // Save country code
        if (StorageLocal.get("countryLocate") == null) {
            Configuration config = getResources().getConfiguration();
            Locale locale = config.getLocales().get(0);
            String country = locale.getCountry();
            StorageLocal.put("countryLocate", country);
        }

        // Delay heavy init
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // Ads config

            // Firebase + Facebook init
            initializeFirebaseAndFacebook();

            // Facebook Ads (Audience Network)
            AudienceNetworkInitializeHelper.initialize(this, BuildConfig.DEBUG);

            // Fix WebView crash on Android P+
            fixWebViewIssueForAndroidP();

            // Observe app foreground/background
            ProcessLifecycleOwner.get().getLifecycle().addObserver(lifecycleEventObserver);

        }, 0);

        // Track current activity
        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            @Override public void onActivityCreated(Activity activity, Bundle savedInstanceState) {}

            @Override public void onActivityStarted(Activity activity) {
                currentActivity = activity;
            }

            @Override public void onActivityResumed(Activity activity) {
                currentActivity = activity;
                logScreenToFirebase(activity);
            }

            @Override public void onActivityPaused(Activity activity) {
                if (currentActivity == activity) currentActivity = null;
            }

            @Override public void onActivityStopped(Activity activity) {
                if (currentActivity == activity) currentActivity = null;
            }

            @Override public void onActivitySaveInstanceState(Activity activity, Bundle outState) {}
            @Override public void onActivityDestroyed(Activity activity) {}
        });
    }

    /**
     * Initializes Firebase Analytics and Crashlytics, as well as Facebook SDK.
     */
    private void initializeFirebaseAndFacebook() {
        firebaseAnalytics = FirebaseAnalytics.getInstance(this);
        firebaseAnalytics.setAnalyticsCollectionEnabled(!BuildConfig.DEBUG);
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(!BuildConfig.DEBUG);

        FacebookSdk.sdkInitialize(getApplicationContext());
        FacebookSdk.setAutoInitEnabled(true);
        FacebookSdk.fullyInitialize();
        FacebookSdk.setAdvertiserIDCollectionEnabled(true);
        FacebookSdk.setAutoLogAppEventsEnabled(true);
        FacebookSdk.setIsDebugEnabled(true);
        FacebookSdk.addLoggingBehavior(LoggingBehavior.APP_EVENTS);
        AppEventsLogger.activateApp(this);
    }

    /**
     * Fix WebView data directory issue on Android P and above when using multiple processes.
     */
    private void fixWebViewIssueForAndroidP() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            String processName = getProcessName();
            String packageName = getPackageName();
            if (!packageName.equals(processName)) {
                WebView.setDataDirectorySuffix(processName);
            }
        }
    }

    /**
     * Logs current screen to Firebase Analytics.
     */
    private void logScreenToFirebase(Activity activity) {
        if (firebaseAnalytics != null) {
            Bundle params = new Bundle();
            params.putString(FirebaseAnalytics.Param.SCREEN_NAME, activity.getClass().getSimpleName());
            params.putString(FirebaseAnalytics.Param.SCREEN_CLASS, activity.getClass().getSimpleName());
            firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, params);
        }
    }

    /**
     * Observer for app lifecycle (foreground/background).
     * Shows AppOpen ads when app comes to foreground, excluding splash and ad activities.
     */
    private final LifecycleEventObserver lifecycleEventObserver = (lifecycleOwner, event) -> {
        if (event == Lifecycle.Event.ON_START) {
            if (currentActivity != null
                    && !(currentActivity instanceof SplashActivity)
                    && !(currentActivity instanceof AdActivity)) {

                OpenAdManager openAdManager = new OpenAdManager(
                        currentActivity,
                        List.of("ca-app-pub-9407055650066012/4808007531"),
                        new AdLoad_AppOpenCallback() {
                            @Override
                            public void onAdFailedToLoad(@NonNull LoadAdError error) {
                                Log.e("OpenAd", "Ad failed to load: " + error.getMessage());
                            }

                            @Override
                            public void onAdLoaded() {
                                Log.d("OpenAd", "Ad successfully loaded.");
                            }

                            @Override
                            public void onPaidEvent(@NonNull AdValue value, @NonNull String adUnitId, @NonNull AppOpenAd ad) {
                                Log.d("OpenAd", "Ad paid event triggered.");
                            }
                        }
                );

                if (find_remoteConfig_ad(AdConfig.APP_RESUME_APP_OPEN).isOn()) {
                    openAdManager.loadAndShowAds(() -> null);
                }
            }
        }
    };
}
