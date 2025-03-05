package com.slideshow.maker.analyze;

import android.app.Activity;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.firebase.analytics.FirebaseAnalytics;

public class AnalyticsHelper {

    private static AnalyticsHelper instance;
    private final FirebaseAnalytics firebaseAnalytics;

    private AnalyticsHelper(Activity activity) {
        firebaseAnalytics = FirebaseAnalytics.getInstance(activity);
    }

    /**
     * Get singleton instance of AnalyticsHelper
     * @param activity Current activity
     * @return AnalyticsHelper instance
     */
    public static synchronized AnalyticsHelper getInstance(Activity activity) {
        if (instance == null) {
            instance = new AnalyticsHelper(activity);
        }
        return instance;
    }

    /**
     * Log a screen view event
     * @param screenName Name of the screen being viewed
     * @param screenClass Class name of the screen being viewed
     */
    public void logScreenView(String screenName, String screenClass) {
        Bundle params = new Bundle();
        params.putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName);
        params.putString(FirebaseAnalytics.Param.SCREEN_CLASS, screenClass);
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, params);
    }

    /**
     * Log a button click event
     * @param buttonId ID of the button
     * @param buttonName Name of the button
     * @param screenName Name of the screen where button was clicked
     */
    public void logButtonClick(String buttonId, String buttonName, String screenName) {
        Bundle params = new Bundle();
        params.putString("button_id", buttonId);
        params.putString("button_name", buttonName);
        params.putString("screen_name", screenName);
        firebaseAnalytics.logEvent("button_click", params);
    }

    /**
     * Log ad request event
     * @param adUnitId Ad unit ID
     * @param adFormat Format of the ad (banner, interstitial, rewarded, etc.)
     */
    public void logAdRequested(String adUnitId, String adFormat) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", adUnitId);
        params.putString("ad_format", adFormat);
        firebaseAnalytics.logEvent("ad_requested", params);
    }

    /**
     * Log ad load event
     * @param adUnitId Ad unit ID
     * @param adFormat Format of the ad
     * @param loadTime Time taken to load the ad in milliseconds
     * @param isSuccess Whether the ad loaded successfully
     */
    public void logAdLoaded(String adUnitId, String adFormat, long loadTime, boolean isSuccess) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", adUnitId);
        params.putString("ad_format", adFormat);
        params.putLong("load_time_ms", loadTime);
        params.putBoolean("is_success", isSuccess);
        firebaseAnalytics.logEvent("ad_loaded", params);
    }

    /**
     * Log ad impression event
     * @param adUnitId Ad unit ID
     * @param adFormat Format of the ad
     */
    public void logAdImpression(String adUnitId, String adFormat) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", adUnitId);
        params.putString("ad_format", adFormat);
        firebaseAnalytics.logEvent("ad_impression", params);
    }

    /**
     * Log ad click event
     * @param adUnitId Ad unit ID
     * @param adFormat Format of the ad
     */
    public void logAdClick(String adUnitId, String adFormat) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", adUnitId);
        params.putString("ad_format", adFormat);
        firebaseAnalytics.logEvent("ad_click", params);
    }

    /**
     * Log ad closed event
     * @param adUnitId Ad unit ID
     * @param adFormat Format of the ad
     * @param duration Duration the ad was shown in milliseconds
     */
    public void logAdClosed(String adUnitId, String adFormat, long duration) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", adUnitId);
        params.putString("ad_format", adFormat);
        params.putLong("duration_ms", duration);
        firebaseAnalytics.logEvent("ad_closed", params);
    }

    /**
     * Log when rewarded ad is completed
     * @param adUnitId Ad unit ID
     * @param rewardType Type of reward given
     * @param rewardAmount Amount of reward given
     */
    public void logRewardEarned(String adUnitId, String rewardType, int rewardAmount) {
        Bundle params = new Bundle();
        params.putString("ad_unit_id", adUnitId);
        params.putString("reward_type", rewardType);
        params.putInt("reward_amount", rewardAmount);
        firebaseAnalytics.logEvent("reward_earned", params);
    }

    /**
     * Log in-app purchase event
     * @param itemId Item identifier
     * @param itemName Item name
     * @param currency Currency of the purchase
     * @param price Price of the item
     */
    public void logPurchase(String itemId, String itemName, String currency, double price) {
        Bundle params = new Bundle();
        params.putString(FirebaseAnalytics.Param.ITEM_ID, itemId);
        params.putString(FirebaseAnalytics.Param.ITEM_NAME, itemName);
        params.putString(FirebaseAnalytics.Param.CURRENCY, currency);
        params.putDouble(FirebaseAnalytics.Param.PRICE, price);
        params.putString(FirebaseAnalytics.Param.TRANSACTION_ID, "T" + System.currentTimeMillis());
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.PURCHASE, params);
    }

    /**
     * Set user properties for segmentation
     * @param userId User identifier
     * @param userType Type of user (free, premium, etc.)
     */
    public void setUserProperties(String userId, String userType) {
        firebaseAnalytics.setUserId(userId);
        firebaseAnalytics.setUserProperty("user_type", userType);
    }

    /**
     * Log custom event with parameters
     * @param eventName Name of the custom event
     * @param params Bundle of parameters for the event
     */
    public void logCustomEvent(String eventName, @Nullable Bundle params) {
        firebaseAnalytics.logEvent(eventName, params);
    }
}