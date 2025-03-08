package com.slideshow.maker.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.ArraySet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_NativeCallback;
import com.library.ads.code.admanager.NativeAdManager;
import com.library.ads.code.admanager_livedata_reloadImprove.NativeAdManager_preloadLiveData;
import com.slideshow.maker.analyze.AnalyticsHelper;
import com.slideshow.maker.remotev2.Config_ad;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LoadingDialogAppV2 extends Dialog {
    private boolean hasRun = false;
    Activity prewedding_context;
    List<String> adUnitIdsPre = new ArrayList<>();
   public static List<String> adUnitIdsPree = Arrays.asList("ca-app-pub-9407055650066012/1159925039");
    private static final MutableLiveData<Boolean> events = new MutableLiveData<>();

    public static LiveData<Boolean> getEvent() {
        return events;
    }
    AnalyticsHelper analyticsHelper;
    private long  adRequestTime = 0;
    private int dpToPx(int dp) {
        return (int) (dp * getContext().getResources().getDisplayMetrics().density);
    }

    public LoadingDialogAppV2(Activity activity, Runnable onComplete) {
        super(activity);
        this.prewedding_context = activity;
        setContentView(R.layout.loading_dialogapp_v2);
        getWindow().setLayout(dpToPx(350), ViewGroup.LayoutParams.WRAP_CONTENT);
        getWindow().setBackgroundDrawableResource(R.drawable.bg_loading);
        adUnitIdsPre.add("ca-app-pub-9407055650066012/8241169285");
        analyticsHelper=AnalyticsHelper.getInstance(activity);
        // Tìm ViewGroup để hiển thị quảng cáo
        ViewGroup adContainer = findViewById(R.id.bannerAdsExit);

        // Load quảng cáo
        Config_ad config_ad = FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.POP_UP_LOADING);
        NativeAdManager.NativeAdProperties config = new NativeAdManager.NativeAdProperties(
                config_ad.getCtaColor(),
                config_ad.getBackGroundColor(),
                config_ad.getTextContentColor(),
                config_ad.getTextCTAColor()
        );
        adRequestTime = SystemClock.elapsedRealtime();
//        analyticsHelper.logAdRequested(getContext().getString(R.string.AM_Popup_Saving_Process_native), "native");

        NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(getContext(), adContainer,
                NativeAdManager.NativeAdType.MEDIUM_CTA_RIGHT, config, getContext().getString(R.string.pop_up_loading), new AdLoad_NativeCallback() {

                    @Override
                    public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
                        analyticsHelper.logAdRequested(logAdRequested);
                    }

                    @Override
                    public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression) {
                        analyticsHelper.logAdImpression(logAdImpression);
                    }

                    @Override
                    public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull NativeAd nativeAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
                        analyticsHelper.logAdRevenue(logAdRevenue);

                    }

                    @Override
                    public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
                        long loadTime = SystemClock.elapsedRealtime() - adRequestTime;
                        analyticsHelper.logAdLoaded(logAdLoaded);

//                        analyticsHelper.logAdLoaded(s,"Native",loadTime,true);
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
                        analyticsHelper.logAdLoadFailure(logAdLoadFailure);

                    }

                    @Override
                    public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                        analyticsHelper.logAdClick(logAdClick);
                    }


                },3,3000);
        runProgress(() -> {
            dismiss();
            onComplete.run();
        });
    }

    public static void preLoad(Activity activity) {
//        NativeAdManager_preloadLiveData.INSTANCE.preloadAd(activity,adUnitIdsPree , new AdLoad_NativeCallback() {
//            @Override
//            public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
//
//            }
//
//            @Override
//            public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression) {
//
//
//            }
//
//            @Override
//            public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull NativeAd nativeAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
//
//
//            }
//
//            @Override
//            public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
//
//
//            }
//
//            @Override
//            public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
//
//
//            }
//
//            @Override
//            public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
//
//            }
//
//
//
//
//
//
//        },10,2000);
    }

    public void runProgress(Runnable onComplete) {
        ProgressBar progressBar = findViewById(R.id.loading_progress);
        Handler handler = new Handler(Looper.getMainLooper());

        new Thread(() -> {
            int progress = 0;
            while (progress <= 100) {
                int finalProgress = progress;
                handler.post(() -> progressBar.setProgress(finalProgress));

                try {
                    Thread.sleep(40);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                progress += 2;
            }
//                if (!hasRun) {
//                    hasRun = true;
//                    onComplete.run();
//                }

        }).start();
    }
}
