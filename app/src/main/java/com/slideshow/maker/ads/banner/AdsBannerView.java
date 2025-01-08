package com.slideshow.maker.ads.banner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.slideshow.maker.ads.AdMobManage;
import com.slideshow.maker.ads.log.LogFirebase;
import com.slideshow.maker.utils.EmptyUtils;
import com.slideshow.maker.utils.NetworkUtils;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.triple.photo.video.maker.R;

public class AdsBannerView extends LinearLayout {

    private View root;
    private RelativeLayout containerAds;
    private LinearLayout loadingAds;
    private boolean initialLayoutComplete;
    private String type;
    private boolean loadAds;
    private boolean isAdShowed = false;
    private boolean isAdLoaded = false;

    private boolean isLoadedAds;
    private boolean isLoadBeforeAds;
    private String keyAds;

    public void setLoadBeforeAds(boolean loadBeforeAds) {
        isLoadBeforeAds = loadBeforeAds;
    }

    public AdsBannerView(@NonNull Context context) {
        super(context);
        initView(context, null);
    }

    public AdsBannerView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context, attrs);
    }

    public AdsBannerView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context, attrs);
    }

    private void initView(final Context context, AttributeSet attrs) {
        TypedArray a = context.getTheme().obtainStyledAttributes(attrs, R.styleable.AdsBannerView, 0, 0);

        try {
            type = a.getString(R.styleable.AdsBannerView_abv_type);
            isLoadBeforeAds = a.getBoolean(R.styleable.AdsBannerView_banner_load_before_ads, true);
            keyAds = a.getString(R.styleable.AdsBannerView_abv_key);
        } finally {
            a.recycle();
        }

        if (root != null) {
            ViewGroup parent = (ViewGroup) root.getParent();
            if (parent != null) {
                parent.removeView(root);
            }
        }
        root = LayoutInflater.from(context).inflate(R.layout.layout_item_ads_banner, this, true);
        RelativeLayout mainBannerAds = root.findViewById(R.id.mainBannerAds);
        containerAds = root.findViewById(R.id.templateViewAds);
        containerAds.setVisibility(View.VISIBLE);
        loadingAds = root.findViewById(R.id.loading);
        ViewGroup.LayoutParams layoutParams = mainBannerAds.getLayoutParams();
//        layoutParams.height = dpToPixel(40);
        mainBannerAds.requestLayout();
    }

    public static int dpToPixel(float dp) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, Resources.getSystem().getDisplayMetrics());
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isLoadBeforeAds) {
            Log.d("AdsBannerView", "onAttachedToWindow");
            loadAds();
        }
    }

    private void loadAds() {
        containerAds.getViewTreeObserver().addOnGlobalLayoutListener(this::loadBannerAds);
    }

    private void loadBannerAds() {
        if (!initialLayoutComplete) {
            initialLayoutComplete = true;
            loadAd();
        }
    }

    private AdView adView;
    // Phương thức tải quảng cáo banner
    private Handler reloadHandler;
    private Runnable reloadRunnable;

    // Lên lịch tự động reload quảng cáo banner
    private void scheduleBannerReload() {
        reloadRunnable = new Runnable() {
            @Override
            public void run() {
                loadAds();
                reloadHandler.postDelayed(this, 30000); // Làm mới sau 60 giây
            }
        };
        reloadHandler.postDelayed(reloadRunnable, 30000); // Lần đầu chạy sau 60 giây
    }


    public void loadAd(boolean isRemoteConfigLoadAds) {
        System.out.println("ADS_BANNER" + loadAds);
        if (!isRemoteConfigLoadAds) {
            if (loadAdsBannerLoadedListener != null)
                loadAdsBannerLoadedListener.onLoaded(false);
            loadAds = false;
            isAdShowed = false;
            isAdLoaded = false;
            setVisibility(GONE);
        }
        if (loadAds) return;
        if (isAdLoaded && !isAdShowed) return;
        if (!NetworkUtils.INSTANCE.isNetworkAvailable(getContext())) {
            setVisibility(View.GONE);
            return;
        }
//        loadingAds.setVisibility(View.VISIBLE);
//        if (containerAds != null) {
//            containerAds.removeAllViews();
//        }
//        if (adView != null) {
//            adView.setVisibility(GONE);
//            adView = null;
//        }
        String key = EmptyUtils.isNotEmpty(type) ? AdMobManage.getInstance().getKeyBannerCollapsible() : AdMobManage.getInstance().getKeyBanner();
        if (EmptyUtils.isNotEmpty(keyAds)) {
            key = keyAds;
            System.out.println("AdsBannerView_Key:" + key);
        }
        if (EmptyUtils.isNotEmpty(key)) {
            setVisibility(View.VISIBLE);
            loadingAds.setVisibility(View.VISIBLE);
            if (containerAds != null) containerAds.setVisibility(View.GONE);

            isLoadedAds = false;
            loadAds = true;
            isAdShowed = false;
            isAdLoaded = false;
            adView = new AdView(getContext());
            adView.setVisibility(VISIBLE);
            AdSize adSize = getAdSize();
            adView.setAdSize(adSize);
            adView.setAdUnitId(key);
            containerAds.setClickable(false);
            adView.setAdListener(new com.google.android.gms.ads.AdListener() {


                @Override
                public void onAdClicked() {
                    super.onAdClicked();
                    loadAds();

                }

                @Override
                public void onAdClosed() {

                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    super.onAdFailedToLoad(loadAdError);
                    Log.d("ads1",loadAdError.getMessage());
                    if (loadAdsBannerLoadedListener != null)
                        loadAdsBannerLoadedListener.onLoaded(false);
                    loadAds = false;
                    isAdShowed = false;
                    isAdLoaded = false;
                    setVisibility(GONE);
                }

                @Override
                public void onAdOpened() {
                }

                @Override
                public void onAdImpression() {
                    super.onAdImpression();
                    isAdShowed = true;
                }

                @Override
                public void onAdLoaded() {
                    isLoadedAds = true;
                    loadAds = false;
                    if (loadAdsBannerLoadedListener != null)
                        loadAdsBannerLoadedListener.onLoaded(true);
                    //System.out.println("Banner_init_admob" + true);
                    if (containerAds != null) {
                        containerAds.setVisibility(View.VISIBLE);
                        adView.setVisibility(View.VISIBLE);
                        if (containerAds != null) {
                            containerAds.removeAllViews();
                        }
                        assert containerAds != null;
                        containerAds.addView(adView);
                    }
                    loadingAds.setVisibility(View.GONE);
                    scheduleBannerReload();
                }
            });
            if (EmptyUtils.isNotEmpty(type)) {
                Bundle extras = new Bundle();
                extras.putString("collapsible", "bottom");
                AdRequest adRequest = new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, extras).build();
                adView.loadAd(adRequest);
            } else {
                adView.loadAd(AdMobManage.getInstance().getAdsRequest());
            }
        }
    }
    public void loadAdSplash(Context ctx,boolean isRemoteConfigLoadAds) {
        System.out.println("ADS_BANNER" + loadAds);
        if (!isRemoteConfigLoadAds) {
            if (loadAdsBannerLoadedListener != null)
                loadAdsBannerLoadedListener.onLoaded(false);
            loadAds = false;
            isAdShowed = false;
            isAdLoaded = false;
            setVisibility(GONE);
        }
        if (loadAds) return;
        if (isAdLoaded && !isAdShowed) return;
        if (!NetworkUtils.INSTANCE.isNetworkAvailable(getContext())) {
            setVisibility(View.GONE);
            return;
        }
//        loadingAds.setVisibility(View.VISIBLE);
//        if (containerAds != null) {
//            containerAds.removeAllViews();
//        }
//        if (adView != null) {
//            adView.setVisibility(GONE);
//            adView = null;
//        }
        String key = EmptyUtils.isNotEmpty(type) ? AdMobManage.getInstance().getKeyBannerCollapsible() : AdMobManage.getInstance().getKeyBanner();
        if (EmptyUtils.isNotEmpty(keyAds)) {
            key = keyAds;
            System.out.println("AdsBannerView_Key:" + key);
        }
        if(!FbRemoteConfig_v2.INSTANCE.findKeyConfig(key)){
            loadAd2(ctx);
return;
        }

            if (EmptyUtils.isNotEmpty(key)) {
            setVisibility(View.VISIBLE);
            loadingAds.setVisibility(View.VISIBLE);
            if (containerAds != null) containerAds.setVisibility(View.GONE);

            isLoadedAds = false;
            loadAds = true;
            isAdShowed = false;
            isAdLoaded = false;
            adView = new AdView(getContext());
            adView.setVisibility(VISIBLE);
            AdSize adSize = getAdSize();
            adView.setAdSize(adSize);
            adView.setAdUnitId(key);
            containerAds.setClickable(false);
            adView.setAdListener(new com.google.android.gms.ads.AdListener() {


                @Override
                public void onAdClicked() {
                    super.onAdClicked();
                    loadAds();

                }

                @Override
                public void onAdClosed() {

                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    super.onAdFailedToLoad(loadAdError);
        loadAd2(ctx);
                }

                @Override
                public void onAdOpened() {
                }

                @Override
                public void onAdImpression() {
                    super.onAdImpression();
                    isAdShowed = true;
                }

                @Override
                public void onAdLoaded() {
                    isLoadedAds = true;
                    loadAds = false;
                    if (loadAdsBannerLoadedListener != null)
                        loadAdsBannerLoadedListener.onLoaded(true);
                    //System.out.println("Banner_init_admob" + true);
                    if (containerAds != null) {
                        containerAds.setVisibility(View.VISIBLE);
                        adView.setVisibility(View.VISIBLE);
                        if (containerAds != null) {
                            containerAds.removeAllViews();
                        }
                        assert containerAds != null;
                        containerAds.addView(adView);
                    }
                    loadingAds.setVisibility(View.GONE);
                }
            });
            if (EmptyUtils.isNotEmpty(type)) {
                Bundle extras = new Bundle();
                extras.putString("collapsible", "bottom");
                AdRequest adRequest = new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, extras).build();
                adView.loadAd(adRequest);
            } else {
                adView.loadAd(AdMobManage.getInstance().getAdsRequest());
            }
        }
    }
    public void loadAd2(Context ctx) {

        if (!NetworkUtils.INSTANCE.isNetworkAvailable(getContext())) {
            setVisibility(View.GONE);
            return;
        }
//        loadingAds.setVisibility(View.VISIBLE);
//        if (containerAds != null) {
//            containerAds.removeAllViews();
//        }
//        if (adView != null) {
//            adView.setVisibility(GONE);
//            adView = null;
//        }
        if(!FbRemoteConfig_v2.INSTANCE.findKeyConfig(ctx.getString(R.string.key_ads_banner_splash_2))){
            loadAd3(ctx);
            return;
        }
            setVisibility(View.VISIBLE);
            loadingAds.setVisibility(View.VISIBLE);
            if (containerAds != null) containerAds.setVisibility(View.GONE);

            isLoadedAds = false;
            loadAds = true;
            isAdShowed = false;
            isAdLoaded = false;
            adView = new AdView(getContext());
            adView.setVisibility(VISIBLE);
            AdSize adSize = getAdSize();
            adView.setAdSize(adSize);
            adView.setAdUnitId(ctx.getString(R.string.key_ads_banner_splash_2));

            containerAds.setClickable(false);

            adView.setAdListener(new com.google.android.gms.ads.AdListener() {


                @Override
                public void onAdClicked() {
                    super.onAdClicked();
                    loadAds();

                }

                @Override
                public void onAdClosed() {

                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    super.onAdFailedToLoad(loadAdError);
     loadAd3(ctx);
                }

                @Override
                public void onAdOpened() {
                }

                @Override
                public void onAdImpression() {
                    super.onAdImpression();
                    isAdShowed = true;
                }

                @Override
                public void onAdLoaded() {
                    isLoadedAds = true;
                    loadAds = false;
                    if (loadAdsBannerLoadedListener != null)
                        loadAdsBannerLoadedListener.onLoaded(true);
                    //System.out.println("Banner_init_admob" + true);
                    if (containerAds != null) {
                        containerAds.setVisibility(View.VISIBLE);
                        adView.setVisibility(View.VISIBLE);
                        if (containerAds != null) {
                            containerAds.removeAllViews();
                        }
                        assert containerAds != null;
                        containerAds.addView(adView);
                    }
                    loadingAds.setVisibility(View.GONE);
                }
            });
            if (EmptyUtils.isNotEmpty(type)) {
                Bundle extras = new Bundle();
                extras.putString("collapsible", "bottom");
                AdRequest adRequest = new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, extras).build();
                adView.loadAd(adRequest);
            } else {
                adView.loadAd(AdMobManage.getInstance().getAdsRequest());
            }

    }
    public void loadAd3(Context ctx) {

//        loadingAds.setVisibility(View.VISIBLE);
//        if (containerAds != null) {
//            containerAds.removeAllViews();
//        }
//        if (adView != null) {
//            adView.setVisibility(GONE);
//            adView = null;
//        }
        if(!FbRemoteConfig_v2.INSTANCE.findKeyConfig(ctx.getString(R.string.key_ads_banner_splash_3))){
            loadAd3(ctx);
            return;
        }
            setVisibility(View.VISIBLE);
            loadingAds.setVisibility(View.VISIBLE);
            if (containerAds != null) containerAds.setVisibility(View.GONE);

            isLoadedAds = false;
            loadAds = true;
            isAdShowed = false;
            isAdLoaded = false;
            adView = new AdView(getContext());
            adView.setVisibility(VISIBLE);
            AdSize adSize = getAdSize();
            adView.setAdSize(adSize);
        adView.setAdUnitId(ctx.getString(R.string.key_ads_banner_splash_3));
            containerAds.setClickable(false);
            adView.setAdListener(new com.google.android.gms.ads.AdListener() {


                @Override
                public void onAdClicked() {
                    super.onAdClicked();
                    loadAds();

                }

                @Override
                public void onAdClosed() {

                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    super.onAdFailedToLoad(loadAdError);
                    Log.d("ads1",loadAdError.getMessage());
                    if (loadAdsBannerLoadedListener != null)
                        loadAdsBannerLoadedListener.onLoaded(false);
                    loadAds = false;
                    isAdShowed = false;
                    isAdLoaded = false;
                    setVisibility(GONE);
                }

                @Override
                public void onAdOpened() {
                }

                @Override
                public void onAdImpression() {
                    super.onAdImpression();
                    isAdShowed = true;
                }

                @Override
                public void onAdLoaded() {
                    isLoadedAds = true;
                    loadAds = false;
                    if (loadAdsBannerLoadedListener != null)
                        loadAdsBannerLoadedListener.onLoaded(true);
                    //System.out.println("Banner_init_admob" + true);
                    if (containerAds != null) {
                        containerAds.setVisibility(View.VISIBLE);
                        adView.setVisibility(View.VISIBLE);
                        if (containerAds != null) {
                            containerAds.removeAllViews();
                        }
                        assert containerAds != null;
                        containerAds.addView(adView);
                    }
                    loadingAds.setVisibility(View.GONE);
                }
            });
            if (EmptyUtils.isNotEmpty(type)) {
                Bundle extras = new Bundle();
                extras.putString("collapsible", "bottom");
                AdRequest adRequest = new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, extras).build();
                adView.loadAd(adRequest);
            } else {
                adView.loadAd(AdMobManage.getInstance().getAdsRequest());
            }

    }


    public void loadAd() {
        loadAd(true);
    }

    // Determine the screen width (less decorations) to use for the ad width.
    private AdSize getAdSize() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((AppCompatActivity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int width = displayMetrics.widthPixels;

        float adWidthPixels = containerAds.getWidth();

        // Nếu ad chưa được layout, dùng chiều rộng của toàn màn hình
        if (adWidthPixels == 0f) {
            adWidthPixels = width;
        }

        float density = getResources().getDisplayMetrics().density;
        int adWidth = (int) (adWidthPixels / density);

        // Sử dụng Adaptive banner nhưng giới hạn chiều cao ở 50dp
        return AdSize.getPortraitAnchoredAdaptiveBannerAdSize(getContext(), adWidth);
    }

    public interface LoadAdsBannerLoadedListener {
        void onLoaded(boolean isLoaded);
    }

    private LoadAdsBannerLoadedListener loadAdsBannerLoadedListener;

    public void setLoadAdsBannerLoadedListener(LoadAdsBannerLoadedListener listener) {
        this.loadAdsBannerLoadedListener = listener;
    }

    public boolean isLoadedAds() {
        return isLoadedAds;
    }
}
