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
import com.slideshow.video.PhotoMovieFactory;
import com.triple.photo.video.maker.R;
import com.slideshow.maker.adaper.TransferAdapter;
import com.slideshow.maker.model.VideoMaker_TransferItem;

public class TransferFragment extends Fragment {
    TransferAdapter prewedding_adapter;
    TransferFragmentListener prewedding_mListener;
    RecyclerView prewedding_recyclerTransfer;
    private final Set<String> viewedAdPositions = new HashSet<>();
    AnalyticsHelper analyticsHelper;
    private long  adRequestTime = 0;

    public interface TransferFragmentListener {
        void onTransfer(VideoMaker_TransferItem transferItem);
    }

    public void setTransferFragmentListener(TransferFragmentListener transferFragmentListener) {
        this.prewedding_mListener = transferFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_movie_transfer, viewGroup, false);
        this.prewedding_recyclerTransfer = (RecyclerView) inflate.findViewById(R.id.recyclerTransfer);
        analyticsHelper=AnalyticsHelper.getInstance(getActivity());

        prewedding_setRecyclerTransfer();
        return inflate;
    }

    private void prewedding_setRecyclerTransfer() {
        
        this.prewedding_recyclerTransfer.setHasFixedSize(true);
        this.prewedding_recyclerTransfer.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.HORIZONTAL, false));
        ArrayList prewedding_arrayList = new ArrayList();
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_random_transfer_new, getString(R.string.str_random), PhotoMovieFactory.PhotoMovieType.RANDOM));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_gradient_transfer_new, getString(R.string.str_gradient), PhotoMovieFactory.PhotoMovieType.GRADIENT));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_window_transfer_new, getString(R.string.str_window), PhotoMovieFactory.PhotoMovieType.WINDOW));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_tranlastion_transfer_new, getString(R.string.str_tranlation), PhotoMovieFactory.PhotoMovieType.SCALE_TRANS));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_leftright_transfer_new, getString(R.string.str_leftright), PhotoMovieFactory.PhotoMovieType.HORIZONTAL_TRANS));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_up_down_transfer_new, getString(R.string.str_updown), PhotoMovieFactory.PhotoMovieType.VERTICAL_TRANS));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_thaw_transfer_new, getString(R.string.str_thaw), PhotoMovieFactory.PhotoMovieType.THAW));
        prewedding_arrayList.add(new VideoMaker_TransferItem(R.drawable.vb_scale_transfer_new, getString(R.string.str_scale), PhotoMovieFactory.PhotoMovieType.SCALE));
        TransferAdapter transferAdapter = new TransferAdapter(prewedding_arrayList, getActivity(), transferItem -> {
            if (shouldShowAd(transferItem.getName())) {
                showInterstitialAd(transferItem.getName(),() -> apply(transferItem));
            } else {
                apply(transferItem);
            }
        });
        this.prewedding_adapter = transferAdapter;
        this.prewedding_recyclerTransfer.setAdapter(transferAdapter);
    }
    private boolean shouldShowAd(String transferName) {
        return transferName == getContext().getString(R.string.str_window) || transferName == getContext().getString(R.string.str_leftright) ||
                transferName == getContext().getString(R.string.str_updown)  || transferName == getContext().getString(R.string.str_scale) ;
    }

    private void showInterstitialAd(String name,Runnable onAdDismissed) {
        if (viewedAdPositions.contains(name)) {
            onAdDismissed.run();
            return;
        }
        ArrayList<String> adIds = new ArrayList<>();
        adIds.add(getString(R.string.AM_transition_selected_inter));
        adRequestTime = SystemClock.elapsedRealtime();
//        analyticsHelper.logAdRequested(getContext().getString(R.string.AM_transition_selected_inter), "inter");
        //interads5
        InterAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                getActivity(), getString(R.string.AM_transition_selected_inter), new AdShow_InterstitialCallback() {
                    @Override
                    public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                        analyticsHelper.logAdClick(logAdClick);
                    }

                    @Override
                    public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
                        analyticsHelper.logAdClosed(logAdClosed);
                        viewedAdPositions.add(name);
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
                },false
        );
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
////                analyticsHelper.logAdLoaded(s,"Inter",loadTime,true);
//
//            }
//
//            @Override
//            public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
//                analyticsHelper.logAdLoadFailure(logAdLoadFailure);
//                onAdDismissed.run();
//            }
//
//
//
//
//        }).showPreloadedAd(getActivity(), new AdShow_InterstitialCallback() {
//            @Override
//            public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
//                analyticsHelper.logAdImpression(logAdImpression);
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
//                viewedAdPositions.add(name);
//                onAdDismissed.run();
//            }
//
//            @Override
//            public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
//                analyticsHelper.logAdClick(logAdClick);
//            }
//
//            @Override
//            public void onAdShowed(@NonNull String s) {
//
//            }
//
//    },true);
    }

    private void apply(VideoMaker_TransferItem transferItem) {
        if (this.prewedding_mListener != null) {
            this.prewedding_mListener.onTransfer(transferItem);
        } else {
            Toast.makeText(getActivity(), getString(R.string.try_again), Toast.LENGTH_SHORT).show();
        }
    }
}
