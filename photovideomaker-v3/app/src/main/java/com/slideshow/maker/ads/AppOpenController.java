package com.slideshow.maker.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.ProcessLifecycleOwner;

import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.ads.log.LogFirebase;
import com.slideshow.maker.features.splash.SplashActivity;
import com.slideshow.maker.remote.FbRemoteConfig;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.ThreadUtils;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.triple.photo.video.maker.R;

import javax.annotation.Nullable;

public class AppOpenController implements Application.ActivityLifecycleCallbacks, LifecycleObserver {

    private static volatile AppOpenController controller = null;
    private AppOpenAd appOpenAd = null;
    private boolean isLoadAds;
    public boolean isDisableShow;
    private Activity currentActivity;
    private Application myApplication;
    private boolean isInitialized;

    AppOpenController() {
        isDisableShow = false;
        isInitialized = false;
    }

    public static synchronized AppOpenController getInstance() {
        if (controller == null) {
            controller = new AppOpenController();
        }
        return controller;
    }

    /**
     * Request an ad
     */
    public void fetchAd(String key) {
        if (isAdAvailable() || EmptyUtils.isEmpty(key) || !FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.RESUME_APP).isOn()) {
            isLoadAds = false;
            return;
        }
        System.out.println("DKMMMM_ADS_OPEN" + "Loading...");
        /**
         * Called when an app open ad has loaded.
         *
         * @param ad the loaded app open ad.
         */
        /**
         * Called when an app open ad has failed to load.
         *
         * @param loadAdError the error.
         */
        // Handle the error.
        AppOpenAd.AppOpenAdLoadCallback loadCallback = new AppOpenAd.AppOpenAdLoadCallback() {
            /**
             * Called when an app open ad has loaded.
             *
             * @param ad the loaded app open ad.
             */
            @Override
            public void onAdLoaded(@Nullable AppOpenAd ad) {
                System.out.println("DKMMMM" + "Loaded");
                if (ad != null) {
                    ad.setOnPaidEventListener(LogFirebase::logFromAdmob);
                    appOpenAd = ad;
                }
                isLoadAds = false;
            }

            /**
             * Called when an app open ad has failed to load.
             *
             * @param loadAdError the error.
             */
            @Override
            public void onAdFailedToLoad(@Nullable LoadAdError loadAdError) {
                // Handle the error.
                isLoadAds = false;
                appOpenAd = null;
            }
        };

        AdRequest request = AdMobManage.getInstance().getAdsRequest();
        AppOpenAd.load(VideoMakerApp.getInstance().getApplicationContext(), key, request, loadCallback);
    }


    public void showAdIfAvailable() {
        if (FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.RESUME_APP).isOn()) {
            return;
        }

        if (currentActivity == null || currentActivity.getClass().getName().equals(SplashActivity.class.getName()) || currentActivity.getClass().getName().equals(AdActivity.class.getName()) || appOpenAd == null || isDisableShow || FullScreenDialogManager.getInstance().isShowing)
            return;
        if (!ProcessLifecycleOwner.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED))
            return;

        isDisableShow = true;
        Activity curActivity = currentActivity;
        FullScreenDialogManager.getInstance().showDialog(() -> {
            if (appOpenAd != null && curActivity != null) {
                FullScreenContentCallback fullScreenContentCallback = new FullScreenContentCallback() {
                    @Override
                    public void onAdDismissedFullScreenContent() {
                        // Set the reference to null so isAdAvailable() returns false.
                        appOpenAd = null;
                        isDisableShow = false;
                        ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().hideDialog());
                    }

                    @Override
                    public void onAdFailedToShowFullScreenContent(@Nullable AdError adError) {
                        appOpenAd = null;
                        isDisableShow = false;
                        ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().hideDialog());
                    }

                    @Override
                    public void onAdShowedFullScreenContent() {
                        isDisableShow = true;
                    }
                };
                appOpenAd.setFullScreenContentCallback(fullScreenContentCallback);
                appOpenAd.show(curActivity);
            } else {
                isDisableShow = false;
                ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().hideDialog());
            }
        });


        new Handler().postDelayed(() -> ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().handleShowAd()), 2000L);
    }

    /**
     * Utility method that checks if ad exists and can be shown.
     */
    public boolean isAdAvailable() {
        return appOpenAd != null;
    }

    public void onDestroy() {
        appOpenAd = null;
        controller = null;
    }

    public void init(Application application) {
        isInitialized = true;
        myApplication = application;
        application.registerActivityLifecycleCallbacks(this);
        ProcessLifecycleOwner.get().getLifecycle().addObserver(lifecycleEventObserver);
    }

    final private LifecycleEventObserver lifecycleEventObserver = (lifecycleOwner, event) -> {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        }
    };

    public void loadAdsBackgrounded() {
        if (!isAdAvailable() && !isLoadAds) {
            isLoadAds = true;
            String key = VideoMakerApp.getInstance().getApplicationContext().getString(R.string.key_ads_resume);
            //if(EmptyUtils.isNotEmpty(co))
            fetchAd(key);
        }
    }

    @Override
    public void onActivityCreated(@NonNull Activity activity, @androidx.annotation.Nullable Bundle savedInstanceState) {

    }

    @Override
    public void onActivityStarted(@NonNull Activity activity) {
        currentActivity = activity;
    }

    @Override
    public void onActivityResumed(@NonNull Activity activity) {
        currentActivity = activity;
        if (!activity.getClass().getName().equals(SplashActivity.class.getName()) && !activity.getClass().getName().equals(AdActivity.class.getName())) {
            loadAdsBackgrounded();
        }
    }

    @Override
    public void onActivityPaused(@NonNull Activity activity) {

    }

    @Override
    public void onActivityStopped(@NonNull Activity activity) {

    }

    @Override
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {

    }

    @Override
    public void onActivityDestroyed(@NonNull Activity activity) {
        currentActivity = null;
    }

    public void onStart() {
        if (!isInitialized) {
            return;
        }
        if (currentActivity == null) {
            return;
        }
        showAdIfAvailable();
    }
}
