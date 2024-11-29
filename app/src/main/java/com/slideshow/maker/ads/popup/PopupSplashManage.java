package com.slideshow.maker.ads.popup;

import android.content.Context;
import android.os.Handler;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.ads.AdMobManage;
import com.slideshow.maker.ads.AdsInterListener;
import com.slideshow.maker.ads.FullScreenDialogManager;
import com.slideshow.maker.ads.PopupSplashListener;
import com.slideshow.maker.ads.log.LogFirebase;
import com.slideshow.maker.utils.NetworkUtils;
import com.slideshow.maker.utils.ThreadUtils;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

import org.jetbrains.annotations.NotNull;

public class PopupSplashManage {

    public InterstitialAd interstitialAd;
    public InterstitialAd interstitialAdHigh;


    private boolean adsShowed;

    private static volatile PopupSplashManage manage = null;

    public static PopupSplashManage getInstance() {
        if (manage == null) {
            synchronized (PopupSplashManage.class) {
                manage = new PopupSplashManage();
            }
        }
        return manage;
    }


    public boolean isCheckInter() {
        return interstitialAd != null;
    }


    public void loadPopupAds(String key, PopupSplashListener listener) {
        adsShowed = false;
        Context context = VideoMakerApp.getInstance().getApplicationContext();
        if (!NetworkUtils.INSTANCE.isNetworkAvailable(context)) {
            if (listener != null) listener.onLoadAdsSplash(false);
            return;
        }

        InterstitialAd.load(context, key, AdMobManage.getInstance().getAdsRequest(), new InterstitialAdLoadCallback() {
            @Override
            public void onAdLoaded(@NonNull InterstitialAd ads) {
                interstitialAd = ads;
                ads.setOnPaidEventListener(LogFirebase::logFromAdmob);
                if (listener != null) listener.onLoadAdsSplash(true);
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                // Handle the error
                interstitialAd = null;
                if (listener != null) listener.onLoadAdsSplash(false);
            }
        });
    }

    public void loadPopupAdsHigh(String key, PopupSplashListener listener) {
        adsShowed = false;
        Context context = VideoMakerApp.getInstance().getApplicationContext();
        if (!NetworkUtils.INSTANCE.isNetworkAvailable(context)) {
            if (listener != null) listener.onLoadAdsSplash(false);
            return;
        }
        System.out.println("PopupSplashManage" + 3);
        InterstitialAd.load(context, key, AdMobManage.getInstance().getAdsRequest(), new InterstitialAdLoadCallback() {
            @Override
            public void onAdLoaded(@NonNull InterstitialAd ads) {
                System.out.println("PopupSplashManage" + 1);
                interstitialAdHigh = ads;
                if (listener != null) listener.onLoadAdsSplash(true);
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                // Handle the error
                interstitialAdHigh = null;
                System.out.println("PopupSplashManage" + 2);
                if (listener != null) listener.onLoadAdsSplash(false);
            }
        });
    }

    public void showAdsPopup(AppCompatActivity activity, InterstitialAd ad, AdsInterListener adsInterListener) {
        if (checkShowAdsInScreen()) return;
        ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().showDialog(() -> {
            ad.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdFailedToShowFullScreenContent(@NonNull @NotNull com.google.android.gms.ads.AdError adError) {
                    super.onAdFailedToShowFullScreenContent(adError);
                    ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().hideDialog());
                    System.out.println("AdsWorkingListener_listener------------" + adsInterListener);
                    if (adsInterListener != null) adsInterListener.onAdDismissed();
                    interstitialAd = null;
                    interstitialAdHigh = null;
                    adsShowed = false;
                }

                @Override
                public void onAdShowedFullScreenContent() {
                    super.onAdShowedFullScreenContent();
                    adsShowed = true;
                }

                @Override
                public void onAdDismissedFullScreenContent() {
                    super.onAdDismissedFullScreenContent();
                    ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().hideDialog());
                    interstitialAd = null;
                    interstitialAdHigh = null;
                    adsShowed = false;
                    System.out.println("AdsWorkingListener_listener------------>>>>" + adsInterListener);
                    if (adsInterListener != null) adsInterListener.onAdDismissed();
                }

                @Override
                public void onAdImpression() {
                    super.onAdImpression();
                }

                @Override
                public void onAdClicked() {
                    super.onAdClicked();
                }
            });
            ad.show(activity);
        }));
        new Handler().postDelayed(() -> ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().handleShowAd()), 2000L);


    }

    public void onDestroy() {
        interstitialAd = null;
        interstitialAdHigh = null;
        manage = null;
    }

    public boolean checkShowAdsInScreen() {
        return adsShowed;
    }

}
