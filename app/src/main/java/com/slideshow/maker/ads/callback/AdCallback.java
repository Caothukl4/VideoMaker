package com.slideshow.maker.ads.callback;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardItem;

public interface AdCallback {

    default void onNextAction() {
    }

    default void onAdClosed() {
    }

    default void onAdFailedToLoad(@Nullable AdError adError) {
    }

    default void onAdFailedToShow(@Nullable AdError adError) {
    }

    default void onAdLeftApplication() {
    }

    default void onAdLoaded() {

    }

    // ad splash loaded when showSplashIfReady = false
    default void onAdSplashReady() {

    }

    default void onInterstitialLoad(@Nullable InterstitialAd interstitialAd) {

    }

    default void onAdClicked() {
    }

    default void onAdImpression() {
    }


    default void onNativeAdLoaded(@NonNull NativeAd nativeAd) {

    }

    default void onUserEarnedReward(@NonNull RewardItem rewardItem) {

    }

    default void onInterstitialShow() {

    }
}
