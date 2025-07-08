package com.slideshow.maker.ads;

import static com.vungle.ads.VunglePrivacySettings.setGDPRStatus;

import android.app.Activity;
import android.util.Log;

import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;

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
                Log.w(TAG, String.format("%s: %s", consentError.getErrorCode(), consentError.getMessage()));
            }
            if (googleMobileAdsConsentManager.canRequestAds()) {
                RequestConfiguration configuration = new RequestConfiguration.Builder()
                        .setTagForChildDirectedTreatment(RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED)
                        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED)
                        .build();
                MobileAds.setRequestConfiguration(configuration);
                PangleMediationAdapter.setGDPRConsent(PAGConstant.PAGGDPRConsentType.PAG_GDPR_CONSENT_TYPE_CONSENT);
//                PangleMediationAdapter.setPAConsent(PAGConstant.PAGPAConsentType.PAG_PA_CONSENT_TYPE_CONSENT);
                intMediation(true);
                initializeMobileAdsSdk();
                if (onReloadAds != null) onReloadAds.reloadAds(true);
            } else {
                intMediation(false);
                if (onReloadAds != null) onReloadAds.onDismiss();
            }
        });
    }

    private void intMediation(boolean canRequestAds){
        setGDPRStatus(canRequestAds, null);
    }

    private void initializeMobileAdsSdk() {
        if (isMobileAdsInitializeCalled.getAndSet(true)) {
            return;
        }

        RequestConfiguration configuration = new RequestConfiguration.Builder()
                .setTagForChildDirectedTreatment(RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED)
                .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED)
                .build();
        MobileAds.setRequestConfiguration(configuration);
        PangleMediationAdapter.setGDPRConsent(PAGConstant.PAGGDPRConsentType.PAG_GDPR_CONSENT_TYPE_CONSENT);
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
