package com.slideshow.maker.ads.log;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;

import com.slideshow.maker.VideoMakerApp;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.AppEventsLogger;
import com.google.android.gms.ads.AdValue;

import java.math.BigDecimal;
import java.util.Currency;

public class LogFirebase {

    public static void logFromAdmob(@NonNull AdValue adValue) {
        Context context = VideoMakerApp.getInstance().getApplicationContext();
//        logFbEventTest(context);
        try {
            Bundle params = new Bundle();
            params.putDouble("value", (double) adValue.getValueMicros() / 1000000);
            params.putDouble("precision", adValue.getPrecisionType());
            params.putString("currency", adValue.getCurrencyCode());
            AppEventsLogger facebookLogger = AppEventsLogger.newLogger(context);
            facebookLogger.logPurchase(
                    new BigDecimal(adValue.getValueMicros() / 1000000),
                    Currency.getInstance(adValue.getCurrencyCode()),
                    params
            );
//            Bundle bundle = new Bundle();
//            bundle.putSerializable(AppEventsConstants.EVENT_NAME_PURCHASED, new LogData(adValue));
//            logFbEvent(context, AppEventsConstants.EVENT_NAME_PURCHASED, bundle);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void logFbEvent(Context context, String appEventConst, Bundle parameters) {
        AppEventsLogger facebookLogger = AppEventsLogger.newLogger(context);
        facebookLogger.logEvent(appEventConst, parameters);
    }

    private static void logFbEventTest(Context context) {
        //Event fb_success
        AppEventsLogger facebookLogger = AppEventsLogger.newLogger(context);
        System.out.println("logFbEventTest_sentFriendRequest");
        facebookLogger.logEvent("sentFriendRequest");
        Bundle params = new Bundle();
        params.putString(AppEventsConstants.EVENT_PARAM_SUCCESS, "Test");
        facebookLogger.logEvent(AppEventsConstants.EVENT_PARAM_SUCCESS, params);
    }
}
