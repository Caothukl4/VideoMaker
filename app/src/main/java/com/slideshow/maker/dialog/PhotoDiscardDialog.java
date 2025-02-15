package com.slideshow.maker.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdLoad_NativeCallback;
import com.library.ads.code.admanager.NativeAdManager;
import com.slideshow.maker.Activitie.MovieActivity;
import com.slideshow.maker.Activitie.ResultActivity;
import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.remotev2.Config_ad;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.List;

public class PhotoDiscardDialog extends Dialog {
    Activity prewedding_context;
    TextView prewedding_tvDiscard;
    TextView prewedding_tvKeep;
    List<String> adUnitIdsPre = new ArrayList<>();
    private static final MutableLiveData<Boolean> events = new MutableLiveData<>();
    public static LiveData<Boolean> getEvent(){
        return events;
    }

    public PhotoDiscardDialog(Activity activity) {
        super(activity);
        this.prewedding_context = activity;
        setContentView(R.layout.dialog_discard);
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

        List<String> adUnitIds = new ArrayList<>();
        if (config_ad.isOn()) {
            adUnitIds.add("ca-app-pub-9407055650066012/2616387640");
        }

        NativeAdManager.INSTANCE.showPreloadedAd(getContext(), adContainer, config_ad.getLayoutTemplate(), config, adUnitIds, new AdLoad_NativeCallback() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                Log.d("fdjnfd","jfnsj");
            }

            @Override
            public void onAdLoaded() {
                Log.d("fdjnfd","jfnsj");
            }

            @Override
            public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull NativeAd nativeAd) {
                Log.d("fdjnfd","jfnsj");
            }
        });



        prewedding_addControls();
        prewedding_addEvents();
    }

    private void prewedding_addEvents() {
        this.prewedding_tvDiscard.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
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
                PhotoDiscardDialog.this.dismiss();
            }
        });
    }

    private void prewedding_addControls() {
        this.prewedding_tvDiscard = (TextView) findViewById(R.id.tvDiscard);
        this.prewedding_tvKeep = (TextView) findViewById(R.id.tvStayHere);
        setCanceledOnTouchOutside(true);
        this.prewedding_tvKeep.setOnClickListener(v -> {
            discardDialog();
        });
    }

    private void discardDialog(){
        NativeAdManager.INSTANCE.preloadAd(VideoMakerApp.getInstance().getApplicationContext(), adUnitIdsPre, new AdLoad_NativeCallback() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {

            }

            @Override
            public void onAdLoaded() {

            }

            @Override
            public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull NativeAd nativeAd) {

            }
        });
    }

}
