package com.slideshow.maker.ads;

import android.content.Context;
import android.os.Bundle;

import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.ads.callback.AdCallback;
import com.slideshow.maker.ads.popup.PopupManage;
//import com.slideshow.maker.features.intro.AdsIntroUtils;
//import com.slideshow.maker.remote.FbRemoteConfig;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.ThreadUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.triple.photo.video.maker.BuildConfig;
import com.triple.photo.video.maker.R;

import java.util.Objects;

public class AdMobManage implements AdsAppListener {

    private static volatile AdMobManage manage = null;
    private final Context context;

    public static AdMobManage getInstance() {
        if (manage == null) {
            synchronized (AdMobManage.class) {
                if (manage == null) {
                    manage = new AdMobManage();
                }
            }
        }
        return manage;
    }


    public void loadPopupAds(String key, AdCallback adCallback) {
        ThreadUtils.runOnMainThread(() -> PopupManage.getInstance().loadPopupAds(key, adCallback));
    }

    public void showAdsPopup(InterstitialAd interstitialAd, AdsInterListener listener) {
        ThreadUtils.runOnMainThread(() -> PopupManage.getInstance().showAdsPopup(interstitialAd, listener));
    }

    public AdMobManage() {
        context = VideoMakerApp.getInstance().getApplicationContext();
    }

    public AdRequest getAdsRequest() {
        return new AdRequest.Builder()
                .addNetworkExtrasBundle(FacebookMediationAdapter.class, new Bundle()).build();
    }

    public void onDestroy() {
        popupLoadedListener = null;
        AppOpenController.getInstance().onDestroy();
        PopupManage.getInstance().onDestroy();
//        Objects.requireNonNull(AdsIntroUtils.Companion.getInstance()).onDestroy();
        AdsConsentManager.getInstance().onDestroy();
        manage = null;
    }

    public String getKeyOpenAppBeta() {
        return context.getString(BuildConfig.DEBUG ? R.string.id_test_ads_open_beta : R.string.id_ads_open_beta);
    }

    public String getKeyPopup(boolean isSplash) {
        return context.getString(BuildConfig.DEBUG ? R.string.id_test_ads_popup : R.string.id_ads_popup);
    }

    public String getKeyNative() {
        return context.getString(BuildConfig.DEBUG ? R.string.id_test_ads_native : R.string.id_ads_native);
    }

    public String getKeyBanner() {
        return context.getString(BuildConfig.DEBUG ? R.string.id_test_ads_banner : R.string.id_ads_banner);
    }

    public String getKeyBannerCollapsible() {
        return context.getString(BuildConfig.DEBUG ? R.string.id_test_collapsible : R.string.id_ads_collapsible);
    }

    @Override
    public void onLoaded(boolean isLoaded) {
        if (this.popupLoadedListener != null) this.popupLoadedListener.onLoaded(isLoaded);
    }

    @Override
    public void onClick() {

    }


    private PopupLoadedListener popupLoadedListener;

    public void setPopupLoadedListener(PopupLoadedListener listener) {
        this.popupLoadedListener = listener;
    }

    public boolean checkLoadInterHome() {
//        if (EmptyUtils.isEmpty(FbRemoteConfig.getRemoteConfig().getCountInterHomeClick()))
//            return false;
        return false;
    }

    public interface PopupLoadedListener {
        void onLoaded(boolean isLoaded);
    }

}
