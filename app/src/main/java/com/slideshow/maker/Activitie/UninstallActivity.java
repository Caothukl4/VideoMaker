package com.slideshow.maker.Activitie;



//import static com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.configData;

import static com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.find_remoteConfig_ad;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_InterstitialCallback;
import com.library.ads.code.admanager.AdLoad_NativeCallback;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.NativeAdManager;
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData;
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData;
import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.remotev2.Config_ad;
import com.slideshow.maker.remotev2.Config_data_ad;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.List;

public class UninstallActivity extends AppCompatActivity {

    private RadioGroup radioGroup;
    private AppCompatButton btnCancel, btnUninstall;
    private String uninstallReason = "";
    private final String currentScreen = "UninstallApp";
    private long adRequestTime = 0;
    List<String> interAds = new ArrayList<>();
    List<String> adUnitIdsPre = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uninstall);

        adUnitIdsPre.add(getString(R.string.AM_uninstall_native));
        adUnitIdsPre.add(getString(R.string.AM_uninstall_native_high));

        preloadNativeAds();


        interAds.add(getString(R.string.AM_uninstall_inter_high));
        interAds.add(getString(R.string.AM_uninstall_inter));

        if (!interAds.isEmpty()) {
            InterAdManager_preloadLiveData.INSTANCE.loadAndShowHighLow(
                    this,
                    interAds,
                    new AdShow_InterstitialCallback() {
                        @Override
                        public void onAdShowed(@NonNull String s) {}

                        @Override
                        public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {}

                        @Override
                        public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                            setupUI();
                        }

                        @Override
                        public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
                            setupUI();
                        }

                        @Override
                        public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {}
                    }
            );
        } else {
            setupUI();

        }
    }


    private void preloadNativeAds() {

        NativeAdManager_preloadLiveData.INSTANCE.preloadAd(this, adUnitIdsPre, new AdLoad_NativeCallback() {
            @Override
            public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
            }

            @Override
            public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression) {


            }

            @Override
            public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull NativeAd nativeAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {

            }

            @Override
            public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
                loadNativeAd();
            }

            @Override
            public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {


            }

            @Override
            public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
            }

        });
    }



    private void setupUI() {
        radioGroup = findViewById(R.id.reasons_group);
        btnCancel = findViewById(R.id.btn_cancel);
        btnUninstall = findViewById(R.id.btn_uninstall);
        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton selectedRadio = findViewById(checkedId);
            uninstallReason = selectedRadio.getText().toString();

            for (int i = 0; i < group.getChildCount(); i++) {
                View child = group.getChildAt(i);
                if (child instanceof RadioButton) {
                    RadioButton rb = (RadioButton) child;
                    rb.setTextColor(rb.getId() == checkedId
                            ? Color.WHITE
                            : ContextCompat.getColor(this, R.color.black));
                }
            }

            btnUninstall.setBackgroundResource(R.drawable.uninstall_background);
            btnUninstall.setTextColor(Color.WHITE);

            btnCancel.setBackgroundResource(R.drawable.cancel_background);
            btnCancel.setTextColor(ContextCompat.getColor(this, R.color.colorPrimary));
        });

        if (radioGroup.getChildCount() > 0) {
            RadioButton firstRadio = (RadioButton) radioGroup.getChildAt(0);
            radioGroup.check(firstRadio.getId());
        }

        btnCancel.setOnClickListener(v -> finish());

        btnUninstall.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivity(intent);
            finish();
        });
    }


    private void loadNativeAd() {
        Config_ad adconfig = find_remoteConfig_ad(AdConfig.NATIVE_UNINSTALL);

        NativeAdManager.NativeAdProperties nativeAdProperties =
                new NativeAdManager.NativeAdProperties(
                        adconfig.getCtaColor(),
                        adconfig.getBackGroundColor(),
                        adconfig.getTextContentColor(),
                        adconfig.getTextCTAColor()
                );

        adRequestTime = SystemClock.elapsedRealtime();

        NativeAdManager_preloadLiveData.INSTANCE.showAdsHighNomal(
                this,
                findViewById(R.id.bannerAds),
                adconfig.getLayoutTemplate(),
                Config_ad.nativeAdPropertiesDefault,
                getString(R.string.AM_uninstall_native_high),
                getString(R.string.AM_uninstall_native),
                    new AdLoad_NativeCallback() {
                        @Override
                        public void onPaidEvent(
                                @NonNull AdValue adValue,
                                @NonNull String adUnitId,
                                @NonNull com.google.android.gms.ads.nativead.NativeAd ad,
                                @NonNull AdData.LogAdRevenue logPaid,
                                @NonNull AdData.LogBiddingAuction logBiddingAuction
                        ) {
                        }


                        @Override
                        public void onAdClick(String adId, AdData.LogAdClick logImpression) {

                        }

                        @Override
                        public void onAdFailedToLoad(String adId, LoadAdError adError, AdData.LogAdLoadFailure logAdLoadFailure) {

                        }

                        @Override
                        public void onAdImpression(String adId, AdData.LogAdImpression logImpression) {

                        }

                        @Override
                        public void onAdLoaded(String adId, ResponseInfo responseInfo, AdData.LogAdLoaded logSuccess) {

                        }


                        @Override
                        public void onRequest(String adUnitId, AdData.LogAdRequested logger) {

                        }
                    }
            );
        }
    }
