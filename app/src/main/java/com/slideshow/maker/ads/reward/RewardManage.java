package com.slideshow.maker.ads.reward;

import android.os.Handler;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.slideshow.maker.ads.AdMobManage;
import com.slideshow.maker.ads.AdsInterListener;
import com.slideshow.maker.ads.FullScreenDialogManager;
import com.slideshow.maker.ads.log.LogFirebase;
import com.slideshow.maker.utils.ThreadUtils;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

public class RewardManage {
    private static volatile RewardManage manage = null;

    public static RewardManage getInstance() {
        if (manage == null) {
            synchronized (RewardManage.class) {
                manage = new RewardManage();
            }
        }
        return manage;
    }

    private int countAds;

    private RewardedAd rewardedAd;
    private boolean isLoadingAds;

    public void onReset() {
        rewardedAd = null;
        countAds = 0;
    }

    public void loadVideoAds(AppCompatActivity activity, String key) {
        ThreadUtils.runOnMainThread(() -> {
            System.out.println("loadVideoAds_0");
            if (!isLoadingAds && rewardedAd == null && countAds <= 3) {
                isLoadingAds = true;
                System.out.println("loadVideoAds_1");


                AdRequest request = AdMobManage.getInstance().getAdsRequest();
                RewardedAd.load(activity, key, request, new RewardedAdLoadCallback() {
                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        // Handle the error.
                        rewardedAd = null;
                        isLoadingAds = false;
                        countAds = countAds + 1;
                        loadVideoAds(activity, key);
                        System.out.println("loadVideoAds_1" + loadAdError.getMessage());
                        System.out.println("loadVideoAds_1" + rewardedAd);
                    }

                    @Override
                    public void onAdLoaded(@NonNull RewardedAd ad) {
                        ad.setOnPaidEventListener(LogFirebase::logFromAdmob);
                        rewardedAd = ad;
                        isLoadingAds = false;
                        System.out.println("loadVideoAds_1" + rewardedAd);
                    }
                });
            }
        });
    }

    public void showVideoAdsRewarded(AppCompatActivity activity, AdsInterListener adsAppListener) {
        if (FullScreenDialogManager.getInstance().isShowing) return;
        if (rewardedAd != null) {
            ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().showDialog(() -> {
                if (rewardedAd != null) {
                    ThreadUtils.runOnMainThread(() -> {
                        showAdsRewarded(activity, adsAppListener);
                    });
                } else {
                    adsAppListener.onAdDismissed();
                }
            }));
            new Handler().postDelayed(() -> ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().handleShowAd()), 2000L);
        } else {
            adsAppListener.onAdDismissed();
        }
    }

    private void showAdsRewarded(AppCompatActivity activity, AdsInterListener adsAppListener) {
        rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
            @Override
            public void onAdClicked() {
                // Called when a click is recorded for an ad.

            }

            @Override
            public void onAdDismissedFullScreenContent() {
                // Called when ad is dismissed.
                // Set the ad reference to null so you don't show the ad a second time.
                rewardedAd = null;
                countAds = 0;
                ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().hideDialog());
                if (adsAppListener != null) adsAppListener.onAdDismissed();
            }

            @Override
            public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                rewardedAd = null;
                ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().hideDialog());
                if (adsAppListener != null) adsAppListener.onAdDismissed();
            }

            @Override
            public void onAdImpression() {

                // Called when an impression is recorded for an ad.
            }

            @Override
            public void onAdShowedFullScreenContent() {
                // Called when ad is shown.
            }
        });
        rewardedAd.show(activity, rewardItem -> {
            // Handle the reward.

        });
    }

    public void onDestroy() {
        rewardedAd = null;
        manage = null;
    }
}
