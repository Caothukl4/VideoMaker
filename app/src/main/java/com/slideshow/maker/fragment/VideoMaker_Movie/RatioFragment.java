package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

//import com.ads.control.ads.InterAdCallback;
//import com.ads.control.ads.InterAdManager_preloadLiveData;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_RewardCallback;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.AdShow_RewardCallback;
import com.library.ads.code.admanager_v1_9.RewardNormalAdManager_preloadLiveData;
import com.slideshow.maker.VideoMakerApp;
//import com.slideshow.maker.model.AdData;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RatioFragment extends Fragment implements View.OnClickListener {
    private String currentScreen="Ratio Screen";
    private long  adRequestTime = 0;
    List<String> rewaAds = new ArrayList<>();

    private ImageView prewedding_border1;
    private ImageView prewedding_border2;
    private ImageView prewedding_border3;
    private ImageView prewedding_border4;
    private ImageView prewedding_border5;

    private RatioFragmentListener prewedding_listener;

    // Danh sách tỷ lệ cần hiển thị quảng cáo
    private final Set<Integer> ratioShowAd = new HashSet<>(Arrays.asList(169,916, 43));
    private final Set<Integer> viewedAdRatios = new HashSet<>();

    public interface RatioFragmentListener {
        void onRatio(int i);
    }

    public void RatioFragmentListener(RatioFragmentListener ratioFragmentListener) {
        this.prewedding_listener = ratioFragmentListener;
    }

    @Override
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_movie_ratio, viewGroup, false);

        inflate.findViewById(R.id.btn_square).setOnClickListener(this);
        inflate.findViewById(R.id.btn916).setOnClickListener(this);
        inflate.findViewById(R.id.btn169).setOnClickListener(this);
        inflate.findViewById(R.id.btn34).setOnClickListener(this);
        inflate.findViewById(R.id.btn43).setOnClickListener(this);

        prewedding_border1 = inflate.findViewById(R.id.border_1);
        prewedding_border2 = inflate.findViewById(R.id.border_2);
        prewedding_border3 = inflate.findViewById(R.id.border_3);
        prewedding_border4 = inflate.findViewById(R.id.border_4);
        prewedding_border5 = inflate.findViewById(R.id.border_5);

        // Lấy ratio từ arguments (nếu có)
        int initialRatio = 11; // Mặc định là square (11)
        int borderIndex = 0;   // Mặc định border là square

        if (getArguments() != null && getArguments().containsKey("SELECTED_RATIO")) {
            initialRatio = getArguments().getInt("SELECTED_RATIO", 11);

            // Xác định border index từ ratio
            switch (initialRatio) {
                case 11:
                    borderIndex = 0; // Square
                    break;
                case 916:
                    borderIndex = 1; // 9:16
                    break;
                case 169:
                    borderIndex = 2; // 16:9
                    break;
                case 34:
                    borderIndex = 3; // 3:4
                    break;
                case 43:
                    borderIndex = 4; // 4:3
                    break;
            }

            // Áp dụng ratio ngay từ đầu (không cần quảng cáo)
            prewedding_setBorder(borderIndex);

            // Thông báo cho listener về ratio đã chọn sẵn
            if (prewedding_listener != null) {
                prewedding_listener.onRatio(initialRatio);
            }
        } else {
            // Nếu không có ratio được truyền qua, sử dụng mặc định
            prewedding_setBorder(0); // Mặc định chọn square
        }

        // Hiển thị nhãn "AD" cho các tỷ lệ cần quảng cáo
        if (inflate.findViewById(R.id.ad_label_916) != null) {
            inflate.findViewById(R.id.ad_label_916).setVisibility(View.VISIBLE);
        }
        if (inflate.findViewById(R.id.ad_label_43) != null) {
            inflate.findViewById(R.id.ad_label_43).setVisibility(View.VISIBLE);
        }
        if (inflate.findViewById(R.id.ad_label_169) != null) {
            inflate.findViewById(R.id.ad_label_169).setVisibility(View.VISIBLE);
        }

        return inflate;
    }



    @Override
    public void onClick(View view) {
        int ratio = 0;
        int borderIndex;

        switch (view.getId()) {
            case R.id.btn_square:
                ratio = 11;
                borderIndex = 0;
                break;
            case R.id.btn916:
                ratio = 916;
                borderIndex = 1;
                break;
            case R.id.btn169:
                ratio = 169;
                borderIndex = 2;
                break;
            case R.id.btn34:
                ratio = 34;
                borderIndex = 3;
                break;
            case R.id.btn43:
                ratio = 43;
                borderIndex = 4;
                break;
            default:
                return;
        }

        if (shouldShowAd(ratio) && !viewedAdRatios.contains(ratio)) {
            view.setEnabled(false);
            int finalRatio = ratio;
            int finalBorderIndex = borderIndex;

            showRewaAds(ratio, () -> {
                view.setEnabled(true); // Bật lại click sau khi quảng cáo xong
                applyRatio(finalRatio, finalBorderIndex);
            });
        } else {
            applyRatio(ratio, borderIndex);
        }
    }

    private boolean shouldShowAd(int ratio) {
        boolean shouldShow = ratioShowAd.contains(ratio);
        Log.d("RatioFragment", "Ratio: " + ratio + ", Should show ad: " + shouldShow);
        return shouldShow;
    }

    private void applyRatio(int ratio, int borderIndex) {
        prewedding_setBorder(borderIndex);
        if (prewedding_listener != null) {
            prewedding_listener.onRatio(ratio);
        } else {
//            Toast.makeText(getActivity(), getString(R.string.try_again), Toast.LENGTH_SHORT).show();
            Log.e("RatioFragment", "prewedding_listener is null. Can't apply ratio.");
        }
    }

    private void showRewaAds(int type, Runnable onAdDismissed) {
        if (viewedAdRatios.contains(type)) {
            onAdDismissed.run();
            return;
        }

//        ArrayList<String> list = new ArrayList<>();
//        list.add(getString(R.string.save_video_reward)); // Sử dụng lại ID quảng cáo hoặc thay thế bằng ID reward riêng
        adRequestTime = SystemClock.elapsedRealtime();
        boolean isAdEnabled = FbRemoteConfig_v2.find_remoteConfig_ad(AdConfig.RATIO_SELECTED_REWARD).isOn();
        Log.d("RatioFragment", "Remote config ad enabled: " + isAdEnabled);
        rewaAds.add(getString(R.string.AM_ratio_reward));
        if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.RATIO_SELECTED_REWARD).isOn()) {
            RewardNormalAdManager_preloadLiveData.INSTANCE.preloadAd(
                    getContext(),
                    rewaAds,
                    new AdLoad_RewardCallback() {
                        @Override
                        public void onAdFailedToLoad(@NonNull String adId, @NonNull LoadAdError adError, @NonNull AdData.LogAdLoadFailure logAdClosed) {

                        }

                        @Override
                        public void onAdLoaded(@NonNull String adId, @NonNull ResponseInfo responseInfo, @NonNull AdData.LogAdLoaded logSuccess) {

                            Log.d("SplashActivity", "RewardId:" + adId);
                        }

                        @Override
                        public void onPaidEvent(@NonNull AdValue adValue, @NonNull String adUnitId, @NonNull RewardedAd ad, @NonNull AdData.LogAdRevenue logPaid, @NonNull AdData.LogBiddingAuction logBiddingAuction) {
                            VideoMakerApp.getRoasManager().addAdRevenue("reward",logPaid.getRevenue());

                        }

                        @Override
                        public void onRequest(@NonNull String adUnitId, @NonNull AdData.LogAdRequested logger) {

                        }
                    }
            );
            RewardNormalAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                    getActivity(),
                    getString(R.string.AM_ratio_reward), // Sử dụng ID reward thích hợp
                    new AdShow_RewardCallback() {
                        @Override
                        public void onAdClicked(@NonNull String adId, @NonNull AdData.LogAdClick logClick) {
                            VideoMakerApp.getRoasManager().addAdClick("reward");
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("click");
                        }

                        @Override
                        public void onAdDismissed(@NonNull String adId, @NonNull AdData.LogAdClosed logAdClosed) {
                            viewedAdRatios.add(type);
                            hideAdLabel(type);
                            onAdDismissed.run();
                        }

                        @Override
                        public void onAdFailedToShow(@NonNull String adId, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                            Log.d("RatioFragment","onAdFailedToShow");
                            viewedAdRatios.add(type);
                            hideAdLabel(type);
                            onAdDismissed.run();
                        }

                        @Override
                        public void onAdImpression(@NonNull String adId, @NonNull AdData.LogBidderPerformance logBiddingAuction, @NonNull AdData.LogAdImpression logAdImpression) {
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("impression");
                            VideoMakerApp.getRoasManager().addAdImpression("reward");
                        }

                        @Override
                        public void onAdShowed(@NonNull String adId) {
                            // Ad is now showing
                        }

                        @Override
                        public void onUserEarnedReward(@NonNull RewardItem rewardItem, @NonNull AdData.LogRewardEarned logUserEarned) {
                            VideoMakerApp.getUserSegmentationManager().trackAdInteraction("conversion");
                        }
                    },
                    true
            );
        } else {
            viewedAdRatios.add(type);
            hideAdLabel(type);
            onAdDismissed.run();
        }
    }

    // Thêm phương thức mới để ẩn nhãn AD tương ứng
    private void hideAdLabel(int ratioType) {
        View adLabel = null;

        switch (ratioType) {
            case 11:
                adLabel = getView().findViewById(R.id.ad_label_square);
                break;
            case 34:
                adLabel = getView().findViewById(R.id.ad_label_34);
                break;
            case 916:
                adLabel = getView().findViewById(R.id.ad_label_916);
                break;
            case 169:
                adLabel = getView().findViewById(R.id.ad_label_169);
                break;
            case 43:
                adLabel = getView().findViewById(R.id.ad_label_43);
                break;
        }

        if (adLabel != null) {
            adLabel.setVisibility(View.GONE);
        }
    }

    private void prewedding_setBorder(int selectedIndex) {
        ImageView[] borderViews = {
                prewedding_border1,
                prewedding_border2,
                prewedding_border3,
                prewedding_border4,
                prewedding_border5
        };
        for (int i = 0; i < borderViews.length; i++) {
            borderViews[i].setSelected(i == selectedIndex);
        }
    }


}
