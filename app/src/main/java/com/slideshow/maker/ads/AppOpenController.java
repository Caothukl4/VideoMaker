package com.slideshow.maker.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.ProcessLifecycleOwner;

import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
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

import java.util.LinkedList;
import java.util.Queue;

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
        if (isAdAvailable() || EmptyUtils.isEmpty(key) || !FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.APP_RESUME_APP_OPEN).isOn()) {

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

    public void fetchAdWithId(String key, String key2, String key3) {
        if (isAdAvailable() || EmptyUtils.isEmpty(key) || !FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.APPOPENSPLASH).isOn()) {
            if (adsInterListener != null) adsInterListener.onAdDismissed();
            isLoadAds = false;
            return;
        }

        Queue<String> adKeysQueue = new LinkedList<>();
        if (FbRemoteConfig_v2.INSTANCE.findKeyConfig(key)) {
            adKeysQueue.add(key);

        }
        if (FbRemoteConfig_v2.INSTANCE.findKeyConfig(key2)) {
            adKeysQueue.add(key2);

        }
        if (FbRemoteConfig_v2.INSTANCE.findKeyConfig(key3)) {
            adKeysQueue.add(key3);

        }


        loadNextAd(adKeysQueue);
    }

    private void loadNextAd(Queue<String> adKeysQueue) {
        if (adKeysQueue.isEmpty()) {
            System.out.println("DKMMMM_ADS_OPEN: No more ads to load.");
            isLoadAds = false;
            if (adsInterListener != null) adsInterListener.onAdDismissed();

            return;
        }

        String adKey = adKeysQueue.poll();
        System.out.println("DKMMMM_ADS_OPEN: Loading ad with key: " + adKey);

        AppOpenAd.AppOpenAdLoadCallback loadCallback = new AppOpenAd.AppOpenAdLoadCallback() {
            @Override
            public void onAdLoaded(@Nullable AppOpenAd ad) {


                new Handler().postDelayed(() -> ThreadUtils.runOnMainThread(() -> {

                            System.out.println("DKMMMM_ADS_OPEN: Ad loaded successfully with key: " + adKey);
                            if (ad != null) {
                                ad.setOnPaidEventListener(LogFirebase::logFromAdmob);
                                appOpenAd = ad;
                                appOpenAd.show(currentActivity);
                                appOpenAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                    @Override
                                    public void onAdDismissedFullScreenContent() {
                                        if (adsInterListener != null) adsInterListener.onAdDismissed();
                                    }
                                });
                            }
                            isLoadAds = false;
                        }
                ), 3000L);


            }

            @Override
            public void onAdFailedToLoad(@Nullable LoadAdError loadAdError) {
                System.out.println("DKMMMM_ADS_OPEN: Failed to load ad with key: " + adKey + ". Error: " + loadAdError);
                // Attempt to load the next ad
                loadNextAd(adKeysQueue);
            }
        };

        AdRequest request = AdMobManage.getInstance().getAdsRequest();
        AppOpenAd.load(VideoMakerApp.getInstance().getApplicationContext(), adKey, request, loadCallback);
    }


    private AdsInterListener adsInterListener;

    public void SetAdsListener(AdsInterListener adsInterListener) {
        this.adsInterListener = adsInterListener;
    }

    public void DeleteAdsListener() {
        this.adsInterListener = null;
    }

    public void showAdIfAvailable() {
        if (currentActivity.getClass().getSimpleName().equals("ImagePickerActivity")) {
            Log.d("AdMob", "Skipping ad display in ListPhotoActivity.");
            return; // Skip ad if we are in ListPhotoActivity
        }
        if (!FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.APP_RESUME_APP_OPEN).isOn() || currentActivity == null || isDisableShow || appOpenAd == null) {
            if (adsInterListener != null) adsInterListener.onAdDismissed();

            return;

        }

        if (!ProcessLifecycleOwner.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            if (adsInterListener != null) adsInterListener.onAdDismissed();

            return;
        }

        isDisableShow = true;
//        FullScreenDialogManager.getInstance().showDialog(() -> {
        if (appOpenAd != null && currentActivity != null) {
            // Only show the ad if the activity is in a valid state
            if (!currentActivity.isFinishing() && !currentActivity.isDestroyed()) {
                appOpenAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                    @Override
                    public void onAdDismissedFullScreenContent() {
//                            FullScreenDialogManager.getInstance().hideDialog();
                        appOpenAd = null;
                        isDisableShow = false;
                        if (adsInterListener != null) adsInterListener.onAdDismissed();
                    }

                    @Override
                    public void onAdFailedToShowFullScreenContent(@Nullable AdError adError) {
//                            FullScreenDialogManager.getInstance().hideDialog();
                        appOpenAd = null;
                        isDisableShow = false;
                        if (adsInterListener != null) adsInterListener.onAdDismissed();

                    }

                    @Override
                    public void onAdShowedFullScreenContent() {
                        isDisableShow = true; // Prevent showing again until dismissed
                    }
                });
                appOpenAd.show(currentActivity);
            } else {
//                    FullScreenDialogManager.getInstance().hideDialog();
                isDisableShow = false;
                if (adsInterListener != null) adsInterListener.onAdDismissed();

            }
        }
//        });

//        new Handler().postDelayed(() -> ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().handleShowAd()), 200L);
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
            String key = VideoMakerApp.getInstance().getApplicationContext().getString(R.string.app_resume_app_open);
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
