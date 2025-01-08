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
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.slideshow.maker.ads.AdMobManage;
import com.slideshow.maker.ads.AdsAppListener;
import com.slideshow.maker.remotev2.Config_ad;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.NetworkUtils;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.gson.Gson;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.LayoutBannerNativeAdsLightBinding;

import java.util.Objects;

public class NativeSmallViewLight extends RelativeLayout {

    private Context context;
    private boolean isLoadAds;
    public boolean isAdLoaded = false;
    public boolean isAdLoadedFailed = false;
    public boolean isAdShowed = false;

    private LayoutBannerNativeAdsLightBinding binding;
    public boolean isLoadBeforeAds;

    public String keyAds;
    private Config_ad config_ad;

    public int defaultLayoutId;
    public int metaLayoutId;

    public NativeSmallViewLight(Context context, int defaultLayoutId, int metaLayoutId) {
        super(context);
        this.defaultLayoutId = defaultLayoutId;
        this.metaLayoutId = metaLayoutId;
        initView(context, null);
    }

    public NativeSmallViewLight(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView(context, attrs);
    }

    public NativeSmallViewLight(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context, attrs);
    }

    private void initView(final Context context, AttributeSet attrs) {
        binding = LayoutBannerNativeAdsLightBinding.inflate(LayoutInflater.from(context), this, true);
        TypedArray a = context.getTheme().obtainStyledAttributes(attrs, R.styleable.BannerNativeSmallView, 0, 0);

        try {
            isLoadBeforeAds = a.getBoolean(R.styleable.BannerNativeSmallView_load_before_ads, true);
            keyAds = a.getString(R.styleable.BannerNativeSmallView_bnv_key_ads);
        } finally {
            a.recycle();
        }
        this.context = context;
    }

    public void setConfig_ad(Config_ad config_ad) {
        this.config_ad = config_ad;
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isLoadBeforeAds) loadAds();
    }

    public void loadAds() {
        if (!NetworkUtils.INSTANCE.isNetworkAvailable(context) || isLoadAds) {
            if (!NetworkUtils.INSTANCE.isNetworkAvailable(context)) {
                setVisibility(View.GONE);
            }
            System.out.println("NativeSmallViewLight_Key:" + "Loading....");
            return;
        }
        if (isAdLoaded && !isAdShowed) {
            if (adListener != null) adListener.onLoaded(true);
            return;
        }
        String keyNative = AdMobManage.getInstance().getKeyNative();
        if (EmptyUtils.isNotEmpty(keyAds)) {
            keyNative = keyAds;
            System.out.println("NativeSmallViewLight_Key:" + keyNative);
        }
        if (EmptyUtils.isEmpty(keyNative)) {
            if (adListener != null) adListener.onLoaded(false);
            return;
        }
//        binding.mainAds.removeAllViews();
//        binding.itemLoading.mainAds.setVisibility(View.VISIBLE);
        isLoadAds = true;
        isAdLoaded = false;
        isAdLoadedFailed = false;
        isAdShowed = false;
        AdLoader adLoader = new AdLoader.Builder(context, keyAds).forNativeAd(nativeAd -> {
            nativeAd.setOnPaidEventListener(value->{
                Log.d("NativeSmallViewLight", value.getCurrencyCode());


            });
            NativeAdView adView;
            if (nativeAd.getResponseInfo() != null && nativeAd.getResponseInfo().getMediationAdapterClassName() != null && nativeAd.getResponseInfo().getMediationAdapterClassName().contains("facebook")) {
                adView = (NativeAdView) LayoutInflater.from(context).inflate(config_ad.getLayoutTemplate(), null);
            } else {
                adView = (NativeAdView) LayoutInflater.from(context).inflate(config_ad.getLayoutTemplate(), null);
            }

            binding.mainAds.addView(adView);
            adView = (NativeAdView) LayoutInflater.from(context).inflate(config_ad.getLayoutTemplate(), null);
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
            adView.findViewById(R.id.ad_unit_content).setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            pushAdsToViewCustom(nativeAd, adView);

            binding.mainAds.removeAllViews();
            binding.mainAds.addView(adView);
            binding.mainAds.setVisibility(VISIBLE);
            setVisibility(VISIBLE);
        }).withAdListener(new AdListener() {

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                isLoadAds = false;
                isAdLoaded = false;
                isAdLoadedFailed = true;
                isAdShowed = false;
                Log.d("Native", loadAdError.getMessage());
                if (adListener != null) adListener.onLoaded(false);
                setVisibility(GONE);
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
                isLoadAds = false;
                isAdLoaded = true;
                isAdLoadedFailed = false;
                if (adListener != null) adListener.onLoaded(true);
                binding.itemLoading.mainAds.setVisibility(View.GONE);
                Log.d("Native", "Ad loaded");
            }

            @Override
            public void onAdClicked() {
                super.onAdClicked();
                if (adListener != null) adListener.onClick();
                loadAds();
            }

            @Override
            public void onAdImpression() {
                super.onAdImpression();
                isAdShowed = true;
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
        adView.setStoreView(adView.findViewById(R.id.ad_advertiser));
        adView.setMediaView(adView.findViewById(R.id.mediaView));
        System.out.println("XXXXXX" + new Gson().toJson(nativeAd.getResponseInfo()));
        // The headline is guaranteed to be in every UnifiedNativeAd.
        try {
            TextView headerLine = ((TextView) adView.getHeadlineView());
            System.out.println("XXXXXX" + nativeAd.getHeadline());
            if (headerLine != null) {
                headerLine.setText(nativeAd.getHeadline());
            }
        } catch (Exception e) {
            Log.d("SaiNative",e.getMessage());
            e.printStackTrace();
        }

        // These assets aren't guaranteed to be in every UnifiedNativeAd, so it's important to
        // check before trying to display them.
        try {
            View view = adView.getBodyView();
            if (view == null) return;
            if (nativeAd.getBody() == null) {
                view.setVisibility(View.INVISIBLE);
            } else {
                view.setVisibility(View.VISIBLE);
                ((TextView) adView.getBodyView()).setText(nativeAd.getBody());
            }
        } catch (Exception e) {
            Log.d("SaiNative",e.getMessage());

            e.printStackTrace();
        }

        try {
            if (adView.getCallToActionView() != null) {
                if (nativeAd.getCallToAction() == null) {
                    adView.getCallToActionView().setVisibility(View.INVISIBLE);
                } else {
                    adView.getCallToActionView().setVisibility(View.VISIBLE);
                    ((TextView) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
                }
            }
        } catch (Exception e) {
            Log.d("SaiNative",e.getMessage());

            e.printStackTrace();
        }

        try {
            if (adView.getIconView() != null) {
                if (nativeAd.getIcon() == null) {
                    adView.getIconView().setVisibility(View.GONE);
                } else {
                    ((ImageView) adView.getIconView()).setImageDrawable(nativeAd.getIcon().getDrawable());
                    adView.getIconView().setVisibility(View.VISIBLE);
                }
            }
        } catch (Exception e) {
            Log.d("SaiNative",e.getMessage());

            e.printStackTrace();
        }

        try {
            if (adView.getPriceView() != null) {
                if (nativeAd.getPrice() == null) {
                    adView.getPriceView().setVisibility(View.INVISIBLE);
                } else {
                    adView.getPriceView().setVisibility(View.VISIBLE);
                    ((TextView) adView.getPriceView()).setText(nativeAd.getPrice());
                }
            }
        } catch (Exception e) {
            Log.d("SaiNative",e.getMessage());

            e.printStackTrace();
        }

        try {
            if (adView.getStoreView() != null) {
                if (nativeAd.getStore() == null) {
                    adView.getStoreView().setVisibility(View.INVISIBLE);
                } else {
                    adView.getStoreView().setVisibility(View.VISIBLE);
                    System.out.println("XXXXXX" + nativeAd.getStore());
                    ((TextView) adView.getStoreView()).setText(nativeAd.getStore());
                }
            }
        } catch (Exception e) {
            Log.d("SaiNative",e.getMessage());

            e.printStackTrace();
        }

        try {
            if (adView.getStarRatingView() != null) {
                if (nativeAd.getStarRating() == null) {
                    adView.getStarRatingView().setVisibility(View.INVISIBLE);
                } else {
                    ((RatingBar) adView.getStarRatingView()).setRating(nativeAd.getStarRating().floatValue());
                    adView.getStarRatingView().setVisibility(View.VISIBLE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            if (adView.getAdvertiserView() != null) {
                if (nativeAd.getAdvertiser() == null) {
                    adView.getAdvertiserView().setVisibility(View.GONE);
                } else {
                    System.out.println("XXXXXX" + nativeAd.getAdvertiser());
                    ((TextView) adView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
                    adView.getAdvertiserView().setVisibility(View.VISIBLE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            if (adView.getStoreView() != null) {

                if (nativeAd.getStore() == null) {
                    adView.getStoreView().setVisibility(View.GONE);
                } else {
                    System.out.println("XXXXXX" + nativeAd.getAdvertiser());
                    ((TextView) adView.getStoreView()).setText(nativeAd.getStore());
                    adView.getStoreView().setVisibility(View.VISIBLE);
                }
            }
        } catch (Exception e) {
            Log.d("SaiNative",e.getMessage());

            e.printStackTrace();
        }

        try {
            View view = adView.getMediaView();
            if (view == null) return;
            if (nativeAd.getMediaContent() == null) {
                view.setVisibility(View.INVISIBLE);
            } else {
                view.setVisibility(View.VISIBLE);
            }
        } catch (Exception e) {
            Log.d("SaiNative",e.getMessage());

            e.printStackTrace();
        }

        // This method tells the Google Mobile Ads SDK that you have finished populating your
        // native ad view with this native ad. The SDK will populate the adView's MediaView
        // with the media content from this native ad.
        adView.setNativeAd(nativeAd);

    }

    private AdsAppListener adListener;

    public void setAdListener(AdsAppListener adListener) {
        this.adListener = adListener;
    }
}