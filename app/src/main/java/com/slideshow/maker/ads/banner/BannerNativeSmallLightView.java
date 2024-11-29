package com.slideshow.maker.ads.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;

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
import com.triple.photo.video.maker.databinding.LayoutBannerNativeAdsSmallLightBinding;

import java.util.Objects;

public class BannerNativeSmallLightView extends FrameLayout {

    private Context context;
    private boolean isLoadAds;
    private boolean isHasLoadAds = true;
    private boolean isShowIconAds = true;
    public String keyAds;

    private LayoutBannerNativeAdsSmallLightBinding binding;

    public BannerNativeSmallLightView(Context context) {
        super(context);
        initView(context, null);
    }

    public BannerNativeSmallLightView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView(context, attrs);
    }

    public BannerNativeSmallLightView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context, attrs);
    }

    public void setHasLoadAds(boolean hasLoadAds) {
        isHasLoadAds = hasLoadAds;
        loadAds();
    }

    private void initView(final Context context, AttributeSet attrs) {
        TypedArray a = context.getTheme().obtainStyledAttributes(attrs, R.styleable.BannerNativeSmallViewLight, 0, 0);

        try {
            isHasLoadAds = a.getBoolean(R.styleable.BannerNativeSmallViewLight_banner_light_has_ads, true);
            isShowIconAds = a.getBoolean(R.styleable.BannerNativeSmallViewLight_banner_light_is_show_icon, true);
            keyAds = a.getString(R.styleable.BannerNativeSmallViewLight_banner_light_key);
        } finally {
            a.recycle();
        }

        binding = LayoutBannerNativeAdsSmallLightBinding.inflate(LayoutInflater.from(context), this, true);
        this.context = context;
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        loadAds();
    }

    public void loadAds() {
        if (!NetworkUtils.INSTANCE.isNetworkAvailable(context) || isLoadAds || !isHasLoadAds) {
            System.out.println("KEY_NATIVE" + 1);
            if (!NetworkUtils.INSTANCE.isNetworkAvailable(context)) {
                setVisibility(View.GONE);
            }
            return;
        }
        isLoadAds = true;
//        binding.mainAds.removeAllViews();
//        binding.itemLoading.loadingAds.setVisibility(View.VISIBLE);
        setVisibility(View.VISIBLE);
        String keyNative = AdMobManage.getInstance().getKeyNative();
        if (EmptyUtils.isNotEmpty(keyAds)) {
            keyNative = keyAds;
        }
        System.out.println("KEY_NATIVE" + keyNative);
        if (EmptyUtils.isEmpty(keyNative)) {
            if (adListener != null) adListener.onLoaded(false);
            return;
        }

        AdLoader adLoader = new AdLoader.Builder(context, keyNative).forNativeAd(nativeAd -> {
            NativeAdView adView = (NativeAdView) LayoutInflater.from(context).inflate(R.layout.layout_native_preview_small_light, null);
            binding.mainAds.removeAllViews();
            binding.mainAds.addView(adView);
            setVisibility(VISIBLE);
            pushAdsToViewCustom(nativeAd, adView);
            nativeAd.setOnPaidEventListener(LogFirebase::logFromAdmob);
        }).withAdListener(new AdListener() {

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                isLoadAds = false;
                setVisibility(GONE);
                if (adListener != null) adListener.onLoaded(false);
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
                isLoadAds = false;
                if (adListener != null) adListener.onLoaded(true);
                binding.itemLoading.loadingAds.setVisibility(GONE);
            }

            @Override
            public void onAdClicked() {
                super.onAdClicked();
                loadAds();
                if (adListener != null) adListener.onClick();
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

        // The headline is guaranteed to be in every UnifiedNativeAd.
        try {
            TextView headerLine = ((TextView) adView.getHeadlineView());
            System.out.println("XXXXXX" + nativeAd.getHeadline());
            if (headerLine != null) {
                headerLine.setText(nativeAd.getHeadline());
            }
            if (!isShowIconAds) {
                assert (headerLine) != null;
                headerLine.setGravity(Gravity.CENTER);
            }
        } catch (Exception e) {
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
                if (!isShowIconAds) {
                    assert ((TextView) adView.getBodyView()) != null;
                    ((TextView) adView.getBodyView()).setGravity(Gravity.CENTER);
                }
            }
        } catch (Exception e) {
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
                    adView.getAdvertiserView().setVisibility(View.GONE);
                }
                if (!isShowIconAds) {
                    assert ((TextView) adView.getAdvertiserView()) != null;
                    ((TextView) adView.getAdvertiserView()).setGravity(Gravity.CENTER);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // This method tells the Google Mobile Ads SDK that you have finished populating your
        // native ad view with this native ad. The SDK will populate the adView's MediaView
        // with the media content from this native ad.
        adView.setNativeAd(nativeAd);

        if (!isShowIconAds) {
            Objects.requireNonNull(adView.getIconView()).setVisibility(View.GONE);
        }
    }

    private AdsAppListener adListener;

    public void setAdListener(AdsAppListener adListener) {
        this.adListener = adListener;
    }
}
