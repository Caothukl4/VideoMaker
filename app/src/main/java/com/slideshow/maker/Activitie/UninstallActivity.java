package com.slideshow.maker.Activitie;



//import static com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2.configData;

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
    private Button btnCancel, btnUninstall;
    private String uninstallReason = "";
    private final String currentScreen = "UninstallApp";
    private long adRequestTime = 0;
    List<String> interAds = new ArrayList<>();
    List<String> adUnitIdsPre = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uninstall);

        interAds.add(getString(R.string.AM_uninstall_inter));
        adUnitIdsPre.add(getString(R.string.AM_uninstall_native));
        preloadNativeAds();

        InterAdManager_preloadLiveData.INSTANCE.preloadAd(
                this,
                interAds,
                new AdLoad_InterstitialCallback() {
                    @Override
                    public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
                        VideoMakerApp.getAdEventTracker().logAdRequested(logAdRequested.getAdUnitId(),"interstitial",logAdRequested.getAdType(),currentScreen);
                    }

                    @Override
                    public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull InterstitialAd interstitialAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
                        VideoMakerApp.getAdEventTracker().logOnPaidEvent(logAdRevenue.getAdUnitId(),"interstitial",logAdRevenue.getRevenue(),logAdRevenue.getCurrency(),logAdRevenue.getAdType(),currentScreen);
                        VideoMakerApp.getRoasManager().addAdRevenue("interstitial",logAdRevenue.getRevenue());
                    }

                    @Override
                    public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
                        VideoMakerApp.getAdEventTracker().logAdLoaded(logAdLoaded.getAdUnitId(),"interstitial",logAdLoaded.getAdType(),currentScreen);

                        Log.d("MovieActivity", "RewardId:" + s);
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
                        VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.getAdUnitId(),"interstitial",logAdLoadFailure.getAdType(),currentScreen,logAdLoadFailure.getErrorCode(),logAdLoadFailure.getErrorMessage());
                    }
                }
        );



        if (find_remoteConfig_ad(AdConfig.INTER_UNINSTALL).isOn()) {
            InterAdManager_preloadLiveData.INSTANCE.showPreloadedAd(this,
                    getString(R.string.AM_uninstall_inter),
                    new AdShow_InterstitialCallback() {
                        @Override
                        public void onAdClicked(String s, AdData.LogAdClick logAdClick) {
                            // tracking
                        }

                        @Override
                        public void onAdDismissed(String s, AdData.LogAdClosed logAdClosed) {
                            // QUAN TRỌNG: Chỉ thiết lập UI sau khi quảng cáo đóng
                            setupUI();
                            loadNativeAd();
                        }

                        @Override
                        public void onAdFailedToShow(String s, AdError adError, AdData.LogAdShowFailure logAdShowFailure) {
                            // Nếu không hiển thị được quảng cáo, thiết lập UI
                            setupUI();
                            loadNativeAd();
                        }

                        @Override
                        public void onAdImpression(String s, AdData.LogAdImpression logAdImpression, AdData.LogBidderPerformance logBidderPerformance) {}

                        @Override
                        public void onAdShowed(String s) {}
                    },
                    true);
        } else {
            // Nếu quảng cáo không được bật, thiết lập UI ngay lập tức
            setupUI();
            loadNativeAd();
        }
    }

    private void preloadNativeAds() {

        NativeAdManager_preloadLiveData.INSTANCE.preloadAd(this, adUnitIdsPre, new AdLoad_NativeCallback() {
            @Override
            public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
                VideoMakerApp.getAdEventTracker().logAdRequested(logAdRequested.getAdUnitId(),"native",logAdRequested.getAdType(),currentScreen);
            }

            @Override
            public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression) {
                VideoMakerApp.getRoasManager().addAdImpression("native");
                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.getAdUnitId(),"native",logAdImpression.getRevenue(),logAdImpression.getCurrency(),logAdImpression.getAdType(),currentScreen);

            }

            @Override
            public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull NativeAd nativeAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
                VideoMakerApp.getRoasManager().addAdRevenue("native",logAdRevenue.getRevenue());

                VideoMakerApp.getAdEventTracker().logOnPaidEvent(logAdRevenue.getAdUnitId(),"native",logAdRevenue.getRevenue(),logAdRevenue.getCurrency(),logAdRevenue.getAdType(),currentScreen);

            }

            @Override
            public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {

                VideoMakerApp.getAdEventTracker().logAdLoaded(logAdLoaded.getAdUnitId(),"native",logAdLoaded.getAdType(),currentScreen);

            }

            @Override
            public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {

                VideoMakerApp.getAdEventTracker().logAdFailed(logAdLoadFailure.getAdUnitId(),"native",logAdLoadFailure.getAdType(),currentScreen,logAdLoadFailure.getErrorCode(),logAdLoadFailure.getErrorMessage());

            }

            @Override
            public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                VideoMakerApp.getRoasManager().addAdClick("native");
                VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                VideoMakerApp.getAdEventTracker().logAdClick(logAdClick.getAdUnitId(),"native",logAdClick.getAdType(),currentScreen);
            }


        });
    }

    private Config_ad find_remoteConfig_ad(AdConfig nameConfig) {
        Config_data_ad configData = FbRemoteConfig_v2.getAdConfigData(); // <-- Dùng getter

        if (configData != null && configData.getListConfig() != null) {
            for (Config_ad config : configData.getListConfig()) {
                if (config.getNameConfig().equals(nameConfig.getConfigName())) {
                    return config;
                }
            }
        }

        return new Config_ad(
                nameConfig.getConfigName(),
                false,
                "native",
                "#000000",
                NativeAdManager.NativeAdType.NORMAL,
                "#FFFFFF",
                "#000000",
                "#FF00FF",
                "Default description",
                null
        );
    }



    private void setupUI() {
        radioGroup = findViewById(R.id.reasons_group);
        btnCancel = findViewById(R.id.btn_cancel);
        btnUninstall = findViewById(R.id.btn_uninstall);

        btnUninstall.setEnabled(false);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton selectedRadio = findViewById(checkedId);
            uninstallReason = selectedRadio.getText().toString();
            btnUninstall.setEnabled(true);

            for (int i = 0; i < group.getChildCount(); i++) {
                View child = group.getChildAt(i);
                if (child instanceof RadioButton) {
                    RadioButton rb = (RadioButton) child;
                    rb.setTextColor(rb.getId() == checkedId ? Color.WHITE : Color.parseColor(getResources().getString(R.color.black)));
                }
            }

            btnUninstall.setBackgroundResource(R.drawable.uninstall_background);
            btnUninstall.setTextColor(Color.WHITE);

            btnCancel.setBackgroundResource(R.drawable.cancel_background);
            btnCancel.setTextColor(Color.parseColor(getResources().getString(R.color.colorPrimary)));
        });


        btnCancel.setOnClickListener(v -> finish());

        btnUninstall.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivity(intent);
            finish();
        });

    }


    private void loadNativeAd() {
        Config_ad adconfig = FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.NATIVE_UNINSTALL);

        NativeAdManager.NativeAdProperties nativeAdProperties =
                new NativeAdManager.NativeAdProperties(
                        adconfig.getCtaColor(),
                        adconfig.getBackGroundColor(),
                        adconfig.getTextContentColor(),
                        adconfig.getTextCTAColor()
                );

        List<String> adUnitIdsNative = new ArrayList<>();

        if (adconfig.isOn()) {
            adRequestTime = SystemClock.elapsedRealtime();

            NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                    this,
                    findViewById(R.id.bannerAds),
                    adconfig.getLayoutTemplate(),
                    nativeAdProperties,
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
                            VideoMakerApp.getRoasManager().addAdRevenue("native", logPaid.getRevenue());
                            VideoMakerApp.getAdEventTracker().logOnPaidEvent(
                                    logPaid.getAdUnitId(),
                                    "native",
                                    logPaid.getRevenue(),
                                    logPaid.getCurrency(),
                                    logPaid.getAdType(),
                                    currentScreen
                            );
                        }


                        @Override
                        public void onAdClick(String adId, AdData.LogAdClick logImpression) {
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                            VideoMakerApp.getRoasManager().addAdClick("native");
                            VideoMakerApp.getAdEventTracker().logAdClick(
                                    logImpression.getAdUnitId(),
                                    "native",
                                    logImpression.getAdType(),
                                    currentScreen
                            );
                        }

                        @Override
                        public void onAdFailedToLoad(String adId, LoadAdError adError, AdData.LogAdLoadFailure logAdLoadFailure) {
                            VideoMakerApp.getAdEventTracker().logAdFailed(
                                    logAdLoadFailure.getAdUnitId(),
                                    "native",
                                    logAdLoadFailure.getAdType(),
                                    currentScreen,
                                    logAdLoadFailure.getErrorCode(),
                                    logAdLoadFailure.getErrorMessage()
                            );
                        }

                        @Override
                        public void onAdImpression(String adId, AdData.LogAdImpression logImpression) {
                            VideoMakerApp.getRoasManager().addAdImpression("native");
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                            VideoMakerApp.getAdEventTracker().logAdImpression(
                                    logImpression.getAdUnitId(),
                                    "native",
                                    logImpression.getRevenue(),
                                    logImpression.getCurrency(),
                                    logImpression.getAdType(),
                                    currentScreen
                            );
                        }

                        @Override
                        public void onAdLoaded(String adId, ResponseInfo responseInfo, AdData.LogAdLoaded logSuccess) {
                            VideoMakerApp.getAdEventTracker().logAdLoaded(
                                    logSuccess.getAdUnitId(),
                                    "native",
                                    logSuccess.getAdType(),
                                    currentScreen
                            );
                        }


                        @Override
                        public void onRequest(String adUnitId, AdData.LogAdRequested logger) {
                            VideoMakerApp.getAdEventTracker().logAdRequested(
                                    logger.getAdUnitId(),
                                    "native",
                                    logger.getAdType(),
                                    currentScreen
                            );
                        }
                    }
            );
        }
    }
}
