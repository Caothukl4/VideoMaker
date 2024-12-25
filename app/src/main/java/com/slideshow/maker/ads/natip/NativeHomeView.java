package com.slideshow.maker.ads.natip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.slideshow.maker.ads.AdMobManage;
import com.slideshow.maker.ads.AdsAppListener;
import com.slideshow.maker.ads.log.LogFirebase;
import com.slideshow.maker.remotev2.Config_ad;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.NetworkUtils;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.LayoutNativeHomeViewBinding;

import java.util.Objects;

public class NativeHomeView extends FrameLayout {
    private Context context;
    private String keyAds;
    private LayoutNativeHomeViewBinding binding;
    private Config_ad config_ad;
    private boolean isAdLoading = false;
    private boolean isAdShowed = false;
    private boolean isAdLoaded = false;
    private AdsAppListener adListener;

    public void setAdListener(AdsAppListener adListener) {
        this.adListener = adListener;
    }
    public void setConfig(Config_ad config_ad) {
        this.config_ad = config_ad;
    }

    public NativeHomeView(@NonNull Context context) {
        super(context);
        initView(context, null);
    }

    public NativeHomeView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context, attrs);
    }

    public NativeHomeView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context, attrs);
    }

    public NativeHomeView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context, attrs);
    }

    private void initView(final Context context, AttributeSet attrs) {
        TypedArray a = context.getTheme().obtainStyledAttributes(attrs, R.styleable.NativeHomeView, 0, 0);

        try {
            keyAds = a.getString(R.styleable.NativeHomeView_native_home_view_key);
        } finally {
            a.recycle();
        }
        binding = LayoutNativeHomeViewBinding.inflate(LayoutInflater.from(context), this, true);

        this.context = context;
    }

    public void loadAd() {
        if (!config_ad.isOn()) {
            isAdLoading = false;
            isAdShowed = false;
            isAdLoaded = false;
            setVisibility(GONE);
            if (adListener != null) adListener.onLoaded(false);
            return;
        }
        if (isAdLoading) return;
        if (isAdLoaded && !isAdShowed) return;
        if (!NetworkUtils.INSTANCE.isNetworkAvailable(context)) {
            setVisibility(View.GONE);
            return;
        }

        if (EmptyUtils.isEmpty(keyAds)) {
            if (adListener != null) adListener.onLoaded(false);
            return;
        }

        // Show loading
        isAdLoading = true;
        isAdShowed = false;
        isAdLoaded = false;
        setVisibility(View.VISIBLE);
        binding.loadingAds.setVisibility(View.VISIBLE);
        binding.mainAds.setVisibility(View.VISIBLE);
        binding.nativeHome.nativeAdView.setVisibility(View.INVISIBLE);

        AdLoader adLoader = new AdLoader.Builder(context, keyAds).forNativeAd(nativeAd -> {
            binding.loadingAds.setVisibility(View.GONE);
            binding.nativeHome.nativeAdView.setVisibility(View.VISIBLE);


            NativeAdView adView = (NativeAdView) LayoutInflater.from(context).inflate(config_ad.getLayoutTemplate(), null);
            int contentColor, ctabackgroundColor, ctaTextColor, backgroundColor;
            try{
                contentColor = Color.parseColor(config_ad.getTextContentColor()); } catch (IllegalArgumentException e){
                Log.d("NativeSmallViewLight", Objects.requireNonNull(e.getMessage()));
                contentColor = Color.BLUE;
            }try{
                ctabackgroundColor = Color.parseColor(config_ad.getCtaColor());} catch (IllegalArgumentException e) {
                ctabackgroundColor = Color.BLUE;
                Log.d("NativeSmallViewLight", Objects.requireNonNull(e.getMessage()));
            }try{
                ctaTextColor = Color.parseColor (config_ad.getTextCTAColor());} catch (IllegalArgumentException e) {
                ctaTextColor = Color.BLUE; // Fallback to a default color
                Log.d("NativeSmallViewLight", Objects.requireNonNull(e.getMessage()));
            }try {
                backgroundColor = Color.parseColor(config_ad.getBackGroundColor());} catch (IllegalArgumentException e) {
                backgroundColor = Color.BLUE;
                Log.d("NativeSmallViewLight", Objects.requireNonNull(e.getMessage()));
            }
            TextView headLine = adView.findViewById(R.id.ad_headline);
            TextView bodyLine = adView.findViewById(R.id.ad_body);
            TextView ad_advertiser = adView.findViewById(R.id.ad_advertiser);
            headLine.setTextColor(contentColor);
            bodyLine.setTextColor (contentColor); ad_advertiser.setTextColor (contentColor);
            Button cta_btn = adView.findViewById(R.id.ad_call_to_action);
            cta_btn.setBackgroundTintList(ColorStateList.valueOf(ctabackgroundColor));
            cta_btn.setTextColor (ctaTextColor);
            setBackgroundTintList(ColorStateList.valueOf(backgroundColor));












            pushAdsToViewCustom(nativeAd, adView);
            nativeAd.setOnPaidEventListener(LogFirebase::logFromAdmob);
        }).withAdListener(new AdListener() {

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                isAdLoading = false;
                isAdShowed = false;
                isAdLoaded = false;
                Log.d("Native Ads", "Failed to loaded");
                setVisibility(GONE);
                if (adListener != null) adListener.onLoaded(false);
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
                isAdLoading = false;
                isAdLoaded = true;
                if (adListener != null) adListener.onLoaded(true);
            }

            @Override
            public void onAdImpression() {
                super.onAdImpression();
                isAdShowed = true;
            }
            @Override
            public void onAdClicked() {
                super.onAdClicked();
                if (adListener != null) adListener.onClick();
                loadAd();
            }
        }).build();
        adLoader.loadAd(AdMobManage.getInstance().getAdsRequest());
    }

    public void pushAdsToViewCustom(NativeAd nativeAd, NativeAdView adView) {
        // Set other ad assets.
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));
        adView.setMediaView(null);

        try {
            TextView headerLine = ((TextView) adView.getHeadlineView());
            if (headerLine != null) {
                if (nativeAd.getHeadline() != null) {
                    headerLine.setText(nativeAd.getHeadline());
                    headerLine.setVisibility(View.VISIBLE);
                } else {
                    headerLine.setVisibility(View.GONE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            TextView body = ((TextView) adView.getBodyView());
            if (body != null) {
                if (nativeAd.getBody() != null) {
                    body.setText(nativeAd.getBody());
                    body.setVisibility(View.VISIBLE);
                } else {
                    body.setVisibility(View.INVISIBLE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            Button callToAction = ((Button) adView.getCallToActionView());
            if (callToAction != null) {
                if (nativeAd.getCallToAction() == null) {
                    callToAction.setVisibility(View.INVISIBLE);
                } else {
                    callToAction.setVisibility(View.VISIBLE);
                    callToAction.setText(nativeAd.getCallToAction());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            ImageView icon = (ImageView) adView.getIconView();
            if (icon != null) {
                if (nativeAd.getIcon() == null) {
                    icon.setVisibility(View.INVISIBLE);
                } else {
                    icon.setImageDrawable(nativeAd.getIcon().getDrawable());
                    icon.setVisibility(View.VISIBLE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


        try {
            TextView advertiser = ((TextView) adView.getAdvertiserView());
            if (advertiser != null) {
                if (nativeAd.getAdvertiser() == null) {
                    advertiser.setVisibility(View.INVISIBLE);
                } else {
                    advertiser.setText(nativeAd.getAdvertiser());
                    advertiser.setVisibility(View.VISIBLE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        adView.setNativeAd(nativeAd);
    }

}
