package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_InterstitialCallback;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.InterAdManager;
import com.library.ads.code.admanager_livedata_reloadImprove.InterAdManager_preloadLiveData;
import com.slideshow.maker.analyze.AnalyticsHelper;
import com.triple.photo.video.maker.R;
import com.slideshow.maker.adaper.FilterAdapter;
import com.slideshow.maker.model.FilterItem;
import com.slideshow.maker.model.FilterType;

public class FilterFragment extends Fragment {
    FilterAdapter prewedding_adapter;
    FilterFragmentListener prewedding_mfilterFragmentListener;
    RecyclerView prewedding_recyclerFilter;
    private final Set<FilterType> viewedAdPositions = new HashSet<>();
    AnalyticsHelper analyticsHelper;
    private long  adRequestTime = 0;
    public interface FilterFragmentListener {
        void onFilter(FilterItem filterItem);
    }

    public void setFilterFragmentListener(FilterFragmentListener filterFragmentListener) {
        this.prewedding_mfilterFragmentListener = filterFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_movie_filter, viewGroup, false);
        this.prewedding_recyclerFilter = (RecyclerView) inflate.findViewById(R.id.recyclerFilter);
        analyticsHelper=AnalyticsHelper.getInstance(getActivity());
        prewedding_setRecyclerFilter();
        return inflate;
    }

    private void prewedding_setRecyclerFilter() {
        this.prewedding_recyclerFilter.setHasFixedSize(true);
        this.prewedding_recyclerFilter.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.HORIZONTAL, false));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FilterItem(R.drawable.vb_filter_new,getString(R.string.text_filter_1), FilterType.NONE));
        arrayList.add(new FilterItem(R.drawable.vb_filter_black_white,getString(R.string.text_filter_2), FilterType.GRAY));
        arrayList.add(new FilterItem(R.drawable.vb_filter_snow_new,getString(R.string.text_filter_3), FilterType.SNOW));
        arrayList.add(new FilterItem(R.drawable.vb_filter_l1_new, getString(R.string.text_filter_4), FilterType.LUT1));
        arrayList.add(new FilterItem(R.drawable.vb_filter_l2_new, getString(R.string.text_filter_5), FilterType.LUT2));
        arrayList.add(new FilterItem(R.drawable.vb_filter_l3_new, getString(R.string.text_filter_6), FilterType.LUT3));
        arrayList.add(new FilterItem(R.drawable.vb_filter_l4_new, getString(R.string.text_filter_7), FilterType.LUT4));
        arrayList.add(new FilterItem(R.drawable.vb_filter_l5_new, getString(R.string.text_filter_8), FilterType.LUT5));
        arrayList.add(new FilterItem(R.drawable.vb_filter_cameo_new,getString(R.string.text_filter_9), FilterType.CAMEO));
        FilterAdapter filterAdapter = new FilterAdapter(arrayList, getActivity(), filterItem -> {
            if (shouldShowAd(filterItem.getType())) {
                showInterstitialAd(filterItem.getType(),() -> apply(filterItem));
            } else {
                apply(filterItem);
            }
        });
        this.prewedding_adapter = filterAdapter;
        this.prewedding_recyclerFilter.setAdapter(filterAdapter);
    }
    private boolean shouldShowAd(FilterType filterType) {
        return filterType == FilterType.GRAY || filterType == FilterType.SNOW ||
                filterType == FilterType.LUT2 || filterType == FilterType.LUT5;
    }

    private void showInterstitialAd(FilterType type,Runnable onAdDismissed) {
        if (viewedAdPositions.contains(type)) {
            onAdDismissed.run();
            return;
        }
        ArrayList<String> adIds = new ArrayList<>();
        adIds.add(getString(R.string.AM_frame_selected_inter));
        adRequestTime = SystemClock.elapsedRealtime();
//        analyticsHelper.logAdRequested(getContext().getString(R.string.AM_frame_selected_inter), "inter");
        //interads3
        InterAdManager_preloadLiveData.INSTANCE.showPreloadedAd(getActivity(), getString(R.string.AM_frame_selected_inter), new AdShow_InterstitialCallback() {
            @Override
            public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                analyticsHelper.logAdClick(logAdClick);

            }
            @Override
            public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
                analyticsHelper.logAdClosed(logAdClosed);
                viewedAdPositions.add(type);
                onAdDismissed.run();
            }

            @Override
            public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                analyticsHelper.logAdShowFailure(logAdShowFailure);
                onAdDismissed.run();
            }

            @Override
            public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
                analyticsHelper.logAdImpression(logAdImpression);
            }

            @Override
            public void onAdShowed(@NonNull String s) {

            }
        },true);
//        new InterAdManager(getActivity(), adIds, new AdLoad_InterstitialCallback() {
//            @Override
//            public void onRequest(@NonNull String s, @NonNull AdData.LogAdRequested logAdRequested) {
//                analyticsHelper.logAdRequested(logAdRequested);
//            }
//
//            @Override
//            public void onPaidEvent(@NonNull AdValue adValue, @NonNull String s, @NonNull InterstitialAd interstitialAd, @NonNull AdData.LogAdRevenue logAdRevenue, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
//                analyticsHelper.logAdRevenue(logAdRevenue);
//            }
//
//            @Override
//            public void onAdLoaded(@NonNull String s, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logAdLoaded) {
//                long loadTime = SystemClock.elapsedRealtime() - adRequestTime;
//                analyticsHelper.logAdLoaded(logAdLoaded);
//
////                analyticsHelper.logAdLoaded(s,"Inter",loadTime,true);
//
//            }
//
//            @Override
//            public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
//                analyticsHelper.logAdLoadFailure(logAdLoadFailure);
//
//                onAdDismissed.run();
//            }
//
//
//
//                 }).showPreloadedAd(getActivity(), new AdShow_InterstitialCallback() {
//
//            @Override
//            public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
//                analyticsHelper.logAdImpression(logAdImpression);
//
//            }
//
//            @Override
//            public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
//                analyticsHelper.logAdShowFailure(logAdShowFailure);
//                onAdDismissed.run();
//            }
//
//            @Override
//            public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
//                analyticsHelper.logAdClosed(logAdClosed);
//                viewedAdPositions.add(type);
//                onAdDismissed.run();
//            }
//
//            @Override
//            public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
//            analyticsHelper.logAdClick(logAdClick);
//            }
//
//            @Override
//            public void onAdShowed(@NonNull String s) {
//
//            }
//
//        },true);
    }

    private void apply(FilterItem filterItem) {
        if (this.prewedding_mfilterFragmentListener != null) {
            this.prewedding_mfilterFragmentListener.onFilter(filterItem);
        } else {
            Toast.makeText(getActivity(), getString(R.string.try_again), Toast.LENGTH_SHORT).show();
        }
    }
}
