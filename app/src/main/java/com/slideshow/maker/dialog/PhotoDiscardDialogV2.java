package com.slideshow.maker.dialog;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.app.Activity;
import android.app.Dialog;
import android.os.SystemClock;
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
import com.slideshow.maker.analyze.AnalyticsHelper;
import com.slideshow.maker.analyze.FirebaseLogAnalyze;
import com.slideshow.maker.imagepickerlib.ui.imagepicker.ImagePickerActivity;
import com.slideshow.maker.remotev2.Config_ad;
import com.slideshow.maker.utils.Contants;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PhotoDiscardDialogV2 extends Dialog {
    Activity prewedding_context;
    TextView prewedding_tvDiscard;
    TextView prewedding_tvKeep;
    List<String> adUnitIdsPre = new ArrayList<>();
    AnalyticsHelper analyticsHelper;
    private long  adRequestTime = 0;
   public static List<String> adUnitIdsPree = Arrays.asList("ca-app-pub-9407055650066012/4768863528");
    private static final MutableLiveData<Boolean> events = new MutableLiveData<>();
    public static LiveData<Boolean> getEvent(){
        return events;
    }
    private int dpToPx(int dp) {
        return (int) (dp * getContext().getResources().getDisplayMetrics().density);
    }
    public PhotoDiscardDialogV2(Activity activity) {
        super(activity);
        this.prewedding_context = activity;
        setContentView(R.layout.dialog_discard2);
        adUnitIdsPre.add("ca-app-pub-9407055650066012/2616387640");
        getWindow().setLayout(dpToPx(350), ViewGroup.LayoutParams.WRAP_CONTENT);
        analyticsHelper=AnalyticsHelper.getInstance(activity);
        // Tìm ViewGroup để hiển thị quảng cáo
        ViewGroup adContainer = findViewById(R.id.bannerAdsExit);

        // Load quảng cáo
        Config_ad config_ad = FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.POP_UP_DISCARD);
        NativeAdManager.NativeAdProperties config = new NativeAdManager.NativeAdProperties(config_ad.getCtaColor(),
                config_ad.getBackGroundColor(), config_ad.getTextContentColor(), config_ad.getTextCTAColor());
        adRequestTime = SystemClock.elapsedRealtime();
//        analyticsHelper.logAdRequested(getContext().getString(R.string.AM_Popup_Saving_Process_native), "native");
        NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(getContext(), adContainer,
                NativeAdManager.NativeAdType.MEDIUM_CTA_RIGHT, config, getContext().getString(R.string.pop_up_discard), new AdLoad_NativeCallback() {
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

//                analyticsHelper.logAdLoaded(s,"Native",loadTime,true);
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
//        },3,2000);
    }


    private void prewedding_addEvents() {
        this.prewedding_tvDiscard.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if(PhotoDiscardDialogV2.this.prewedding_context instanceof ImagePickerActivity){
//                    FirebaseLogAnalyze.logEvent(getContext(), Contants.MEDIA,Contants.KEY_MEDIA_POP_UP_DISCARD);
                    analyticsHelper.logButtonClick("Button Discard",Contants.KEY_MEDIA_POP_UP_DISCARD,Contants.MEDIA);
                }
                PhotoDiscardDialogV2.this.dismiss();
//                PhotoDiscardDialogV2.this.prewedding_context.onBackPressed();
                PhotoDiscardDialogV2.this.prewedding_context.finish();
                events.setValue(true);
                if (PhotoDiscardDialogV2.this.prewedding_context instanceof MovieActivity) {
                    ((MovieActivity) PhotoDiscardDialogV2.this.prewedding_context).prewedding_destroyMovie();

                } if (PhotoDiscardDialogV2.this.prewedding_context instanceof ResultActivity) {
                    ((ResultActivity) PhotoDiscardDialogV2.this.prewedding_context).prewedding_destroyMovie();

                }
                if (PhotoDiscardDialogV2.this.prewedding_context instanceof ImagePickerActivity) {

                    ((ImagePickerActivity) PhotoDiscardDialogV2.this.prewedding_context).handleBackPress();
                }

            }
        });
        this.prewedding_tvKeep.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if(PhotoDiscardDialogV2.this.prewedding_context instanceof ImagePickerActivity){
                    analyticsHelper.logButtonClick("Button Discard",Contants.KEY_MEDIA_POP_UP_STAY,Contants.MEDIA);

//                    FirebaseLogAnalyze.logEvent(getContext(), Contants.MEDIA,Contants.KEY_MEDIA_POP_UP_STAY);
                }
                PhotoDiscardDialogV2.this.dismiss();
            }
        });
    }

    private void prewedding_addControls() {
        this.prewedding_tvDiscard = (TextView) findViewById(R.id.tvDiscard);
        this.prewedding_tvKeep = (TextView) findViewById(R.id.tvStayHere);
        setCanceledOnTouchOutside(true);
    }


}