package com.slideshow.maker;

import android.content.Context;
import android.util.Log;

import com.facebook.ads.AdSettings;
import com.facebook.ads.AudienceNetworkAds;
import com.triple.photo.video.maker.BuildConfig;

public class AudienceNetworkInitializeHelper implements AudienceNetworkAds.InitListener {

    /**
     * Initializes Facebook Audience Network ads.
     * Recommended to be called from Application.onCreate().
     *
     * @param context Application or Activity context.
     * @param debug Enable debug mode if true.
     */
    public static void initialize(Context context, boolean debug) {
        if (!AudienceNetworkAds.isInitialized(context)) {
            if (debug) {
                AdSettings.turnOnSDKDebugger(context);
                AdSettings.setTestMode(true);
                AdSettings.setIntegrationErrorMode(AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE);
            }

            AudienceNetworkAds
                    .buildInitSettings(context)
                    .withInitListener(new AudienceNetworkInitializeHelper())
                    .initialize();
        }
    }

    @Override
    public void onInitialized(AudienceNetworkAds.InitResult result) {
        Log.d(AudienceNetworkAds.TAG, "Audience Network Initialization: " + result.getMessage());
        if (!result.isSuccess()) {
            Log.e(AudienceNetworkAds.TAG, "Initialization failed: " + result.getMessage());
        }
    }
}
