package com.slideshow.maker.ads.natip;

import android.content.Context;
import android.content.res.TypedArray;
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
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.NetworkUtils;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.LayoutNativeVideoCreationViewBinding;

public class NativeVideoCreationView extends FrameLayout {
    private Context context;

    private String keyAds;

    public void setKeyAds(String keyAds) {
        this.keyAds = keyAds;
    }

    private LayoutNativeVideoCreationViewBinding binding;
    private boolean isAdLoading = false;
    public boolean isAdLoaded = false;
    public boolean isAdLoadedFailed = false;
    public boolean isAdShowed = false;

    private boolean config = true;

    public void setConfig(boolean config) {
        this.config = config;
    }

    private AdsAppListener adListener;

    public void setAdListener(AdsAppListener adListener) {
        this.adListener = adListener;
    }

    public NativeVideoCreationView(@NonNull Context context) {
        super(context);
        initView(context, null);
    }

    public NativeVideoCreationView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context, attrs);
    }

    public NativeVideoCreationView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context, attrs);
    }

    public NativeVideoCreationView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context, attrs);
    }

    private void initView(final Context context, AttributeSet attrs) {
        TypedArray a = context.getTheme().obtainStyledAttributes(attrs, R.styleable.NativeHomeView, 0, 0);

        try {
            keyAds = a.getString(R.styleable.NativeVideoCreationView_native_video_creation_view_key);
        } finally {
            a.recycle();
        }
        binding = LayoutNativeVideoCreationViewBinding.inflate(LayoutInflater.from(context), this, true);

        this.context = context;
    }

    public void loadAd() {
        if (!config) {
            isAdLoading = false;
            isAdShowed = false;
            isAdLoaded = false;
            isAdLoadedFailed = false;
            setVisibility(GONE);
            if (adListener != null) adListener.onLoaded(false);
            return;
        }
        if (isAdLoading) return;
        if (isAdLoaded && !isAdShowed) return;
        if (!NetworkUtils.INSTANCE.isNetworkAvailable(context)) {
            setVisibility(View.GONE);
            if (adListener != null) adListener.onLoaded(false);
            return;
        }

        if (EmptyUtils.isEmpty(keyAds)) {
            setVisibility(View.GONE);
            if (adListener != null) adListener.onLoaded(false);
            return;
        }

        isAdLoading = true;
        isAdShowed = false;
        isAdLoaded = false;
        isAdLoadedFailed = false;
        setVisibility(View.VISIBLE);
        binding.loadingAds.setVisibility(View.VISIBLE);
        binding.mainAds.setVisibility(View.VISIBLE);
        binding.nativeVideoCreation.nativeAdView.setVisibility(View.INVISIBLE);

        AdLoader adLoader = new AdLoader.Builder(context, keyAds).forNativeAd(nativeAd -> {
            binding.loadingAds.setVisibility(View.GONE);
            binding.nativeVideoCreation.nativeAdView.setVisibility(View.VISIBLE);
            pushAdsToViewCustom(nativeAd, binding.nativeVideoCreation.nativeAdView);
            nativeAd.setOnPaidEventListener(LogFirebase::logFromAdmob);
        }).withAdListener(new AdListener() {

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                Log.d("VideoCreation", "onAdFailedToLoad: " + loadAdError.getMessage());
                isAdLoading = false;
                isAdShowed = false;
                isAdLoaded = false;
                isAdLoadedFailed = true;
                setVisibility(GONE);
                if (adListener != null) adListener.onLoaded(false);
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
                isAdLoading = false;
                isAdLoaded = true;
                isAdLoadedFailed = false;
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
        adView.setMediaView(adView.findViewById(R.id.mediaView));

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
            View view = adView.getMediaView();
            if (view != null) {
                if (nativeAd.getMediaContent() == null) {
                    view.setVisibility(View.INVISIBLE);
                } else {
                    view.setVisibility(View.VISIBLE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        adView.setNativeAd(nativeAd);
    }
}
