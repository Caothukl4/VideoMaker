package com.slideshow.maker.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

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
import com.slideshow.maker.Activitie.MovieActivity;
import com.slideshow.maker.Activitie.ResultActivity;
import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.analyze.AnalyticsHelper;
import com.slideshow.maker.analyze.FirebaseLogAnalyze;
import com.slideshow.maker.remotev2.Config_ad;
import com.slideshow.maker.utils.Contants;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.List;

public class PhotoDiscardDialog extends Dialog {
    Activity prewedding_context;
    TextView prewedding_tvDiscard;
    TextView prewedding_tvKeep;
    List<String> adUnitIdsPre = new ArrayList<>();
    AnalyticsHelper analyticsHelper;
    private long  adRequestTime = 0;
    private static final MutableLiveData<Boolean> events = new MutableLiveData<>();
    public static LiveData<Boolean> getEvent(){
        return events;
    }
    private int dpToPx(int dp) {
        return (int) (dp * getContext().getResources().getDisplayMetrics().density);
    }
    public PhotoDiscardDialog(Activity activity) {
        super(activity);
        this.prewedding_context = activity;
        setContentView(R.layout.dialog_discard3);
        getWindow().setLayout(dpToPx(350), ViewGroup.LayoutParams.WRAP_CONTENT);
        analyticsHelper=AnalyticsHelper.getInstance(activity);
        adUnitIdsPre.add("ca-app-pub-9407055650066012/2616387640");
        // Tìm ViewGroup để hiển thị quảng cáo
        ViewGroup adContainer = findViewById(R.id.bannerAdsExit);

        // Load quảng cáo
        Config_ad config_ad = FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.SAVE_NATIVE);
        NativeAdManager.NativeAdProperties config = new NativeAdManager.NativeAdProperties(
                config_ad.getCtaColor(),
                config_ad.getBackGroundColor(),
                config_ad.getTextContentColor(),
                config_ad.getTextCTAColor()
        );

        adRequestTime = SystemClock.elapsedRealtime();
//        analyticsHelper.logAdRequested("ca-app-pub-9407055650066012/5272488493", "native");
            NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(getContext(), adContainer,
                    NativeAdManager.NativeAdType.MEDIUM_CTA_RIGHT, config, "ca-app-pub-9407055650066012/5272488493", new AdLoad_NativeCallback() {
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

//                    analyticsHelper.logAdLoaded(s,"Natives",loadTime,true);
                    analyticsHelper.logAdLoaded(logAdLoaded);
                }

                @Override
                public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
                    analyticsHelper.logAdLoadFailure(logAdLoadFailure);
                }

                @Override
                public void onAdClick(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                    analyticsHelper.logAdClick(logAdClick);
                }


            },3,2000);





        prewedding_addControls();
        prewedding_addEvents();
    }

    private void prewedding_addEvents() {
        this.prewedding_tvDiscard.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                //refix
//                FirebaseLogAnalyze.logEvent(getContext(), Contants.VIDEO_PREVIEW,Contants.KEY_VIDEO_PREVIEW_POP_UP_DISCARD);
                analyticsHelper.logButtonClick("Button Discard",Contants.KEY_VIDEO_PREVIEW_POP_UP_DISCARD, Contants.VIDEO_PREVIEW);
                PhotoDiscardDialog.this.dismiss();
                PhotoDiscardDialog.this.prewedding_context.finish();
                events.setValue(true);
                if (PhotoDiscardDialog.this.prewedding_context instanceof MovieActivity) {
                    ((MovieActivity) PhotoDiscardDialog.this.prewedding_context).prewedding_destroyMovie();

                } if (PhotoDiscardDialog.this.prewedding_context instanceof ResultActivity) {
                    ((ResultActivity) PhotoDiscardDialog.this.prewedding_context).prewedding_destroyMovie();

                }
            }
        });
        this.prewedding_tvKeep.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
//                FirebaseLogAnalyze.logEvent(getContext(), Contants.VIDEO_PREVIEW,Contants.KEY_VIDEO_PREVIEW_POP_UP_STAY);
                analyticsHelper.logButtonClick("Button Keep",Contants.KEY_VIDEO_PREVIEW_POP_UP_STAY, Contants.VIDEO_PREVIEW);

                PhotoDiscardDialog.this.dismiss();
            }
        });
    }

    private void prewedding_addControls() {
        this.prewedding_tvDiscard = (TextView) findViewById(R.id.tvDiscard);
        this.prewedding_tvKeep = (TextView) findViewById(R.id.tvStayHere);
        setCanceledOnTouchOutside(true);
    }


}
