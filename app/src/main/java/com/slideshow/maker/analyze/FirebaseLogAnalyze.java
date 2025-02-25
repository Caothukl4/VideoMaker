package com.slideshow.maker.analyze;

import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;

import com.google.firebase.analytics.FirebaseAnalytics;

public class FirebaseLogAnalyze {
    private static FirebaseAnalytics fbRemoteAnalytic;
    private static String testingDeviceIDs[] = {"8ab5946d3d65e893", "ada1247bfb6cfa5d"};

    public static FirebaseAnalytics getFirebaseAnalytics(Context context) {
        if (fbRemoteAnalytic == null) {
            fbRemoteAnalytic = FirebaseAnalytics.getInstance(context);
        }
        return fbRemoteAnalytic;
    }


    public static void logEvent(Context context, String eventName) {
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics(context);
        Bundle bundle = new Bundle();
        firebaseAnalytics.logEvent(eventName, bundle);
    }


    public static void logEvent(Context context, String eventName, String itemName) {
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics(context);
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, itemName);
        bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, itemName);
        firebaseAnalytics.logEvent(eventName, bundle);

    }
    private static String getDeviceID(Context c) {
        return Settings.Secure.getString(c.getContentResolver(), Settings.Secure.ANDROID_ID);
    }
}