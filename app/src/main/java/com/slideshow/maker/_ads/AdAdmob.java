package com.slideshow.maker._ads;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;


import com.slideshow.maker.Activitie.SelectedPhotoActivity;
import com.slideshow.maker.features.home.HomeActivity;
import com.slideshow.maker.features.photo.ListPhotoActivity;
import com.slideshow.maker.imagepickerlib.ui.imagepicker.ImagePickerActivity;
import com.triple.photo.video.maker.R;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.zhihu.matisse.internal.ui.SelectedPreviewActivity;

public class AdAdmob {

    private ProgressDialog progressDialog;
    private boolean isAdShown = false; // Flag to track if the ad has been shown
    private boolean isAppInBackground = true; // Track if app is in background
    private boolean shouldShowAd = true; // Flag to control ad display

    public AdAdmob(Activity activity) {
        MobileAds.initialize(activity, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {
            }
        });
    }

    public void setShouldShowAd(boolean shouldShow) {
        this.shouldShowAd = shouldShow;
    }

    public void BannerAd(final RelativeLayout adLayout, Activity activity) {
        // ... existing code ...
    }

    public void FullscreenAd(final Activity activity) {
        Log.d("Simple name", activity.getClass().getSimpleName());
        // Check if the current activity is ListPhotoActivity


        // Only show the ad if the app was previously in the background
        if (isAppInBackground && shouldShowAd) {
            Ad_Popup(activity);
            AdRequest adRequest = new AdRequest.Builder().build();

            InterstitialAd.load(activity, activity.getString(R.string.FullscreenAdID), adRequest,
                    new InterstitialAdLoadCallback() {
                        @Override
                        public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                            // Check if activity is still valid before showing the ad
                            if (!activity.isFinishing() && !activity.isDestroyed()) {
                                interstitialAd.show(activity);
                            }
                            progressDialog.dismiss();
                            isAdShown = true; // Set flag to true when the ad is shown
                        }

                        @Override
                        public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                            progressDialog.dismiss();
                            Log.e("AdMob", "Fullscreen Ad failed to load: " + loadAdError.getMessage());
                        }
                    });
        }
    }

    private void Ad_Popup(Context mContext) {
        progressDialog = ProgressDialog.show(mContext, "", "Ad Loading . . .", true);
        progressDialog.setCancelable(true);
        progressDialog.show();
    }

    // Call this method when the app goes to background
    public void onAppBackgrounded() {
        isAppInBackground = true;
    }

    // Call this method when the app comes back to foreground
    public void onAppForegrounded() {
        isAppInBackground = false;
        // If an ad was shown, reset the flag
        if (isAdShown) {
            isAdShown = false; // Reset after showing
        }
    }
}
