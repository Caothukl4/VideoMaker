package com.slideshow.maker.ads.popup;

import android.content.Context;
import android.os.Handler;

import androidx.annotation.NonNull;

import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.ads.AdMobManage;
import com.slideshow.maker.ads.AdsInterListener;
import com.slideshow.maker.ads.FullScreenDialogManager;
import com.slideshow.maker.ads.callback.AdCallback;
import com.slideshow.maker.ads.log.LogFirebase;
import com.slideshow.maker.base.WorkingManager;
import com.slideshow.maker.remote.FbRemoteConfig;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.NetworkUtils;
import com.slideshow.maker.utils.ThreadUtils;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.gson.Gson;

import org.jetbrains.annotations.NotNull;

public class PopupManage {

    public int countInterHomeClick;
    public int countInterSelectPhotoClick;

    private boolean adsShowed;

    private static volatile PopupManage manage = null;

    public static PopupManage getInstance() {
        if (manage == null) {
            synchronized (PopupManage.class) {
                if (manage == null) {
                    manage = new PopupManage();
                }
            }
        }
        return manage;
    }

    public void loadPopupAds(String key, AdCallback adCallback) {
        Context context = VideoMakerApp.getInstance().getApplicationContext();
        if (!NetworkUtils.INSTANCE.isNetworkAvailable(context)) {
            if (adCallback != null) adCallback.onNextAction();
            return;
        }
        InterstitialAd.load(context, key, AdMobManage.getInstance().getAdsRequest(), new InterstitialAdLoadCallback() {
            @Override
            public void onAdLoaded(@NonNull InterstitialAd ads) {
                ads.setOnPaidEventListener(LogFirebase::logFromAdmob);
                if (adCallback != null) adCallback.onInterstitialLoad(ads);
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                // Handle the error
                if (adCallback != null) adCallback.onAdFailedToLoad(loadAdError);
            }
        });
    }


    public void showAdsPopup(InterstitialAd interstitialAd, AdsInterListener listener) {
        if (FullScreenDialogManager.getInstance().isShowing) return;
        if (interstitialAd != null && WorkingManager.getTopActivity() != null) {
            ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().showDialog(() -> {
                interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                    @Override
                    public void onAdFailedToShowFullScreenContent(@NonNull @NotNull com.google.android.gms.ads.AdError adError) {
                        super.onAdFailedToShowFullScreenContent(adError);
                        ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().hideDialog());
                        System.out.println("AdsWorkingListener_listener------------" + listener);
                        if (listener != null) listener.onAdDismissed();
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
                        adsShowed = false;
                        System.out.println("AdsWorkingListener_listener------------>>>>" + listener);
                        if (listener != null) listener.onAdDismissed();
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
                interstitialAd.show(WorkingManager.getTopActivity());
            }));
            new Handler().postDelayed(() -> ThreadUtils.runOnMainThread(() -> FullScreenDialogManager.getInstance().handleShowAd()), 2000L);
        } else {
            listener.onAdDismissed();
        }
    }

    public void onDestroy() {
        countInterHomeClick = 0;
        countInterSelectPhotoClick = 0;
        manage = null;
    }

    public boolean checkShowAdsInScreen() {
        return adsShowed;
    }

    public boolean checkShowHomeItemClick() {
        String data = FbRemoteConfig.getRemoteConfig().getCountInterHomeClick();
        if (EmptyUtils.isEmpty(data)) {
            return false;
        } else {
            if (data.contains(",")) {
                String[] listStr = data.split(",");
                System.out.println("countInterHomeClick" + countInterHomeClick + "---" + new Gson().toJson(listStr));
                for (String content : listStr) {
                    if (Integer.parseInt(content.trim()) == countInterHomeClick) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean checkShowSelectPhotoClick() {
        String data = FbRemoteConfig.getRemoteConfig().getCountInterSelectPhotoClick();
        if (EmptyUtils.isEmpty(data)) {
            return false;
        } else {
            if (data.contains(",")) {
                String[] listStr = data.split(",");
                for (String content : listStr) {
                    if (Integer.parseInt(content.trim()) == countInterSelectPhotoClick) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
