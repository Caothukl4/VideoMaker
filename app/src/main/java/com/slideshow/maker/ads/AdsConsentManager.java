package com.slideshow.maker.ads;

import static com.vungle.ads.VunglePrivacySettings.setGDPRStatus;

import android.app.Activity;
import android.util.Log;

import com.google.android.gms.ads.MobileAds;

import java.util.concurrent.atomic.AtomicBoolean;

public class AdsConsentManager {

    private Activity context;
    private final AtomicBoolean isMobileAdsInitializeCalled = new AtomicBoolean(false);
    private GoogleMobileAdsConsentManager googleMobileAdsConsentManager;
    private static volatile AdsConsentManager controller = null;
    private static final String TAG = "AdsConsentManager";
    private boolean isLoadAdsConsent;


    public static AdsConsentManager getInstance() {
        if (controller == null) {
            synchronized (AdsConsentManager.class) {
                if (controller == null) {
                    controller = new AdsConsentManager();
                }
            }
        }
        return controller;
    }

    public void init(Activity context, OnReloadAds onReloadAds) {
        this.context = context;
        if (isLoadAdsConsent) return;
        isLoadAdsConsent = true;
        if (googleMobileAdsConsentManager != null && googleMobileAdsConsentManager.canRequestAds()) {
            return;
        }
        googleMobileAdsConsentManager = GoogleMobileAdsConsentManager.getInstance(context);
        googleMobileAdsConsentManager.gatherConsent(context, onReloadAds, consentError -> {
            if (consentError != null) {
                // Consent not obtained in current session.
                Log.w(TAG, String.format("%s: %s", consentError.getErrorCode(), consentError.getMessage()));
            }
            if (googleMobileAdsConsentManager.canRequestAds()) {
                intMediation(true);
                initializeMobileAdsSdk();
                if (onReloadAds != null) onReloadAds.reloadAds(true);
            } else {
                intMediation(false);
                if (onReloadAds != null) onReloadAds.onDismiss();
            }
//            if (googleMobileAdsConsentManager != null && googleMobileAdsConsentManager.isPrivacyOptionsRequired()) {
//                googleMobileAdsConsentManager.showPrivacyOptionsForm(context, formError -> {
//                    System.out.println("isLoadAdsConsent" + "formError");
//                    if (onReloadAds != null) onReloadAds.reloadAds(false);
//                });
//            }
        });
    }

    private void intMediation(boolean canRequestAds){
        setGDPRStatus(canRequestAds, null);
    }

    private void initializeMobileAdsSdk() {
        if (isMobileAdsInitializeCalled.getAndSet(true)) {
            return;
        }

        // Initialize the Mobile Ads SDK.
        MobileAds.initialize(context, initializationStatus -> {
        });
    }

    private OnReloadAds onReloadAds;


    public interface OnReloadAds {
        void reloadAds(boolean canRequestAds);

        void onDismiss();
    }

    public void onDestroy() {
        googleMobileAdsConsentManager = null;
        controller = null;
    }
}
