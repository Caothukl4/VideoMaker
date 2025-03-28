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
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_InterstitialCallback;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.InterAdManager;
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData;
import com.slideshow.maker.VideoMakerApp;

import com.slideshow.video.PhotoMovieFactory;
import com.triple.photo.video.maker.R;
import com.slideshow.maker.adaper.TransferAdapter;
import com.slideshow.maker.model.VideoMaker_TransferItem;

public class TransferFragment extends Fragment {
    TransferAdapter prewedding_adapter;
    TransferFragmentListener prewedding_mListener;
    RecyclerView prewedding_recyclerTransfer;
    private final Set<String> viewedAdPositions = new HashSet<>();
    private String currentScreen="TransferScreen";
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
        VideoMakerApp.getAdEventTracker().logScreenView(currentScreen);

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
        if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.TRANSITION_SELECTED_INTER).isOn())
        {
        InterAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                getActivity(), getString(R.string.AM_transition_selected_inter), new AdShow_InterstitialCallback() {
                    @Override
                    public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                        VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                        VideoMakerApp.getAdEventTracker().logAdClick(logAdClick.getAdUnitId(),"interstitial",logAdClick.getAdType(),currentScreen);

                    }

                    @Override
                    public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {

                        viewedAdPositions.add(name);
                        onAdDismissed.run();
                    }

                    @Override
                    public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                        VideoMakerApp.getAdEventTracker().logAdShowFailure(logAdShowFailure.getAdUnitId(),"interstitial",logAdShowFailure.getAdType(),currentScreen, logAdShowFailure.getErrorCode(), logAdShowFailure.getErrorMessage());
                        onAdDismissed.run();

                    }

                    @Override
                    public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
                        VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                        VideoMakerApp.getAdEventTracker().logAdImpression(logAdImpression.getAdUnitId(),"interstitial", logAdImpression.getRevenue(), logAdImpression.getCurrency(),logAdImpression.getAdType(),currentScreen);
                        VideoMakerApp.getRoasManager().addAdImpression("interstitial");

                    }

                    @Override
                    public void onAdShowed(@NonNull String s) {

                    }
                },true);
        }else
        {
//            viewedAdPositions.add(name);
            onAdDismissed.run();
        }

    }

    @Override
    public void onPause() {
        super.onPause();
        VideoMakerApp.getRoasManager().sendSessionReport();
    }

    private void apply(VideoMaker_TransferItem transferItem) {
        if (this.prewedding_mListener != null) {
            this.prewedding_mListener.onTransfer(transferItem);
        } else {
            Toast.makeText(getActivity(), getString(R.string.try_again), Toast.LENGTH_SHORT).show();
        }
    }
}
