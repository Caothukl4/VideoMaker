package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import com.slideshow.maker.adaper.FilterAdapter;
import com.slideshow.maker.adaper.FrameAdapter;
import com.slideshow.maker.analyze.AnalyticsHelper;
import com.slideshow.maker.model.FilterItem;
import com.slideshow.maker.model.FilterType;
import com.slideshow.maker.model.FrameItem;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class FrameFragment extends Fragment {
    FrameAdapter prewedding_adapter;
    FrameFragmentListener prewedding_mframeFragmentListener;
    RecyclerView prewedding_recyclerFrame;

    TextView btn1, btn2, btn3, btn4, btn5, btn6;

    // Các bộ dữ liệu cho mỗi nút
    private ArrayList<FrameItem> dataSet1;
    private ArrayList<FrameItem> dataSet2;
    private ArrayList<FrameItem> dataSet3;
    private ArrayList<FrameItem> dataSet4;
    private ArrayList<FrameItem> dataSet5;
    private ArrayList<FrameItem> dataSet6;
    private final Set<Integer> viewedAdPositions = new HashSet<>();
    AnalyticsHelper analyticsHelper;
    private long  adRequestTime = 0;
    public interface FrameFragmentListener {
        void onFrame(FrameItem frameItem, int position);
    }

    public void setFrameFragmentListener(FrameFragmentListener frameFragmentListener) {
        this.prewedding_mframeFragmentListener = frameFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_frame, viewGroup, false);

        // Ánh xạ RecyclerView
        this.prewedding_recyclerFrame = inflate.findViewById(R.id.frameRecyclerView);
        prewedding_setRecyclerFrame(dataSet1); // Hiển thị bộ dữ liệu mặc định (dataSet1)
        analyticsHelper=AnalyticsHelper.getInstance(getActivity());
        // Ánh xạ các button
        btn1 = inflate.findViewById(R.id.btn1);
        btn2 = inflate.findViewById(R.id.btn2);
        btn3 = inflate.findViewById(R.id.btn3);
        btn4 = inflate.findViewById(R.id.btn4);
        btn5 = inflate.findViewById(R.id.btn5);
        btn6 = inflate.findViewById(R.id.btn6);

        // Thiết lập sự kiện OnClickListener cho mỗi button
        btn1.setOnClickListener(v -> handleButtonClick(1));
        btn2.setOnClickListener(v -> handleButtonClick(2));
        btn3.setOnClickListener(v -> handleButtonClick(3));
        btn4.setOnClickListener(v -> handleButtonClick(4));
        btn5.setOnClickListener(v -> handleButtonClick(5));
        btn6.setOnClickListener(v -> handleButtonClick(6));

        // Khởi tạo các bộ dữ liệu cho mỗi nút
        initializeDataSets();
        handleButtonClick(1);
        return inflate;
    }

        private void prewedding_setRecyclerFrame(ArrayList<FrameItem> data) {
            this.prewedding_recyclerFrame.setHasFixedSize(true);
            this.prewedding_recyclerFrame.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.HORIZONTAL, false));

            FrameAdapter frameAdapter = new FrameAdapter(data, getActivity(), new FrameAdapter.FrameAdapterListener() {
                public void onFrameSelected(FrameItem frameItem, int position) {
                    if (shouldShowAd(position)) {
                        showInterstitialAd(position,() -> apply(frameItem, position));
                    } else {
                        apply(frameItem,position);
                    }
                }
            });
            this.prewedding_adapter = frameAdapter;
            this.prewedding_recyclerFrame.setAdapter(frameAdapter);
        }

    private void handleButtonClick(int buttonIndex) {
        // Đặt lại màu sắc mặc định cho tất cả các nút
        resetButtonColors();

        switch (buttonIndex) {
            case 1:
                btn1.setBackgroundResource(R.drawable.bg_font_item_selected);
                prewedding_setRecyclerFrame(dataSet1);
                break;
            case 2:
                btn2.setBackgroundResource(R.drawable.bg_font_item_selected);
                prewedding_setRecyclerFrame(dataSet2);
                break;
            case 3:
                btn3.setBackgroundResource(R.drawable.bg_font_item_selected);
                prewedding_setRecyclerFrame(dataSet3);
                break;
            case 4:
                btn4.setBackgroundResource(R.drawable.bg_font_item_selected);
                prewedding_setRecyclerFrame(dataSet4);
                break;
            case 5:
                btn5.setBackgroundResource(R.drawable.bg_font_item_selected);
                prewedding_setRecyclerFrame(dataSet5);
                break;
            case 6:
                btn6.setBackgroundResource(R.drawable.bg_font_item_selected);
                prewedding_setRecyclerFrame(dataSet6);
                break;
        }


    }

    private void resetButtonColors() {
        int defaultColor = getResources().getColor(R.color.bg_color_app);
        btn1.setBackgroundColor(defaultColor);
        btn2.setBackgroundColor(defaultColor);
        btn3.setBackgroundColor(defaultColor);
        btn4.setBackgroundColor(defaultColor);
        btn5.setBackgroundColor(defaultColor);
        btn6.setBackgroundColor(defaultColor);
    }

    private void initializeDataSets() {
        // Khởi tạo các bộ dữ liệu cho mỗi nút
        dataSet1 = new ArrayList<>();
        dataSet1.add(new FrameItem(R.drawable.ic_clear_24));
        dataSet1.add(new FrameItem(R.drawable.frdaily1));
        dataSet1.add(new FrameItem(R.drawable.frdaily2));
        dataSet1.add(new FrameItem(R.drawable.frdaily3));
        dataSet1.add(new FrameItem(R.drawable.frdaily4));
        dataSet1.add(new FrameItem(R.drawable.frdaily5));
        dataSet1.add(new FrameItem(R.drawable.frdaily6));
        dataSet1.add(new FrameItem(R.drawable.frdaily7));
        dataSet1.add(new FrameItem(R.drawable.frdaily8));
        dataSet1.add(new FrameItem(R.drawable.frdaily9));
        dataSet1.add(new FrameItem(R.drawable.frdaily10));
        dataSet1.add(new FrameItem(R.drawable.frdaily11));
        dataSet1.add(new FrameItem(R.drawable.frdaily12));
        dataSet1.add(new FrameItem(R.drawable.frdaily13));
        dataSet1.add(new FrameItem(R.drawable.frdaily14));
        dataSet1.add(new FrameItem(R.drawable.frdaily15));
        dataSet1.add(new FrameItem(R.drawable.frdaily16));
        dataSet1.add(new FrameItem(R.drawable.frdaily17));
        dataSet1.add(new FrameItem(R.drawable.frdaily18));
        dataSet1.add(new FrameItem(R.drawable.frdaily19));
        dataSet1.add(new FrameItem(R.drawable.frdaily20));
        dataSet1.add(new FrameItem(R.drawable.frdaily21));
        dataSet1.add(new FrameItem(R.drawable.frdaily22));
        dataSet1.add(new FrameItem(R.drawable.frdaily23));
        dataSet1.add(new FrameItem(R.drawable.frdaily25));
        dataSet1.add(new FrameItem(R.drawable.frdaily26));
        dataSet1.add(new FrameItem(R.drawable.frdaily27));
        dataSet1.add(new FrameItem(R.drawable.frdaily28));
        dataSet1.add(new FrameItem(R.drawable.frdaily29));
        dataSet1.add(new FrameItem(R.drawable.frdaily30));
        dataSet1.add(new FrameItem(R.drawable.frdaily31));
        dataSet1.add(new FrameItem(R.drawable.frdaily32));
        dataSet1.add(new FrameItem(R.drawable.frdaily33));
        dataSet1.add(new FrameItem(R.drawable.frdaily34));
        dataSet1.add(new FrameItem(R.drawable.frdaily35));
        dataSet1.add(new FrameItem(R.drawable.frdaily36));
        dataSet1.add(new FrameItem(R.drawable.frdaily37));
        dataSet1.add(new FrameItem(R.drawable.frdaily38));



        dataSet2 = new ArrayList<>();
        dataSet2.add(new FrameItem(R.drawable.ic_clear_24));
        dataSet2.add(new FrameItem(R.drawable.frbirthday1));
        dataSet2.add(new FrameItem(R.drawable.frbirthday2));
        dataSet2.add(new FrameItem(R.drawable.frbirthday3));
        dataSet2.add(new FrameItem(R.drawable.frbirthday4));
        dataSet2.add(new FrameItem(R.drawable.frbirthday5));
        dataSet2.add(new FrameItem(R.drawable.frbirthday6));
        dataSet2.add(new FrameItem(R.drawable.frbirthday7));
        dataSet2.add(new FrameItem(R.drawable.frbirthday8));
        dataSet2.add(new FrameItem(R.drawable.frbirthday9));
        dataSet2.add(new FrameItem(R.drawable.frbirthday10));
        dataSet2.add(new FrameItem(R.drawable.frbirthday11));
        dataSet2.add(new FrameItem(R.drawable.frbirthday12));
        dataSet2.add(new FrameItem(R.drawable.frbirthday13));
        dataSet2.add(new FrameItem(R.drawable.frbirthday14));
        dataSet2.add(new FrameItem(R.drawable.frbirthday15));
        dataSet2.add(new FrameItem(R.drawable.frbirthday16));
        dataSet2.add(new FrameItem(R.drawable.frbirthday17));
        dataSet2.add(new FrameItem(R.drawable.frbirthday18));
        dataSet2.add(new FrameItem(R.drawable.frbirthday19));
        dataSet2.add(new FrameItem(R.drawable.frbirthday20));
        dataSet2.add(new FrameItem(R.drawable.frbirthday21));
        dataSet2.add(new FrameItem(R.drawable.frbirthday22));
        dataSet2.add(new FrameItem(R.drawable.frbirthday23));
        dataSet2.add(new FrameItem(R.drawable.frbirthday24));
        dataSet2.add(new FrameItem(R.drawable.frbirthday25));
        dataSet2.add(new FrameItem(R.drawable.frbirthday26));
        dataSet2.add(new FrameItem(R.drawable.frbirthday27));
        dataSet2.add(new FrameItem(R.drawable.frbirthday28));
        dataSet2.add(new FrameItem(R.drawable.frbirthday29));
        dataSet2.add(new FrameItem(R.drawable.frbirthday30));
        dataSet2.add(new FrameItem(R.drawable.frbirthday31));
        dataSet2.add(new FrameItem(R.drawable.frbirthday32));
        dataSet2.add(new FrameItem(R.drawable.frbirthday33));
        dataSet2.add(new FrameItem(R.drawable.frbirthday34));
        dataSet2.add(new FrameItem(R.drawable.frbirthday35));
        dataSet2.add(new FrameItem(R.drawable.frbirthday36));
        dataSet2.add(new FrameItem(R.drawable.frbirthday37));
        dataSet2.add(new FrameItem(R.drawable.frbirthday38));
        dataSet2.add(new FrameItem(R.drawable.frbirthday39));
        dataSet2.add(new FrameItem(R.drawable.frbirthday40));
        dataSet2.add(new FrameItem(R.drawable.frbirthday41));
        dataSet2.add(new FrameItem(R.drawable.frbirthday42));
        dataSet2.add(new FrameItem(R.drawable.frbirthday43));
        dataSet2.add(new FrameItem(R.drawable.frbirthday44));
        dataSet2.add(new FrameItem(R.drawable.frbirthday45));
        dataSet2.add(new FrameItem(R.drawable.frbirthday46));
        dataSet2.add(new FrameItem(R.drawable.frbirthday47));
        dataSet2.add(new FrameItem(R.drawable.frbirthday48));
        dataSet2.add(new FrameItem(R.drawable.frbirthday49));
        dataSet2.add(new FrameItem(R.drawable.frbirthday50));
        dataSet2.add(new FrameItem(R.drawable.frbirthday52));
        dataSet2.add(new FrameItem(R.drawable.frbirthday53));
        dataSet2.add(new FrameItem(R.drawable.frbirthday54));
        dataSet2.add(new FrameItem(R.drawable.frbirthday55));
        dataSet2.add(new FrameItem(R.drawable.frbirthday56));
        dataSet2.add(new FrameItem(R.drawable.frbirthday57));
        dataSet2.add(new FrameItem(R.drawable.frbirthday58));
        dataSet2.add(new FrameItem(R.drawable.frbirthday59));
        dataSet2.add(new FrameItem(R.drawable.frbirthday60));



        dataSet3 = new ArrayList<>();
        dataSet3.add(new FrameItem(R.drawable.ic_clear_24));
        dataSet3.add(new FrameItem(R.drawable.frlove1));
        dataSet3.add(new FrameItem(R.drawable.frlove2));
        dataSet3.add(new FrameItem(R.drawable.frlove3));
        dataSet3.add(new FrameItem(R.drawable.frlove4));
        dataSet3.add(new FrameItem(R.drawable.frlove5));
        dataSet3.add(new FrameItem(R.drawable.frlove6));
        dataSet3.add(new FrameItem(R.drawable.frlove7));
        dataSet3.add(new FrameItem(R.drawable.frlove8));
        dataSet3.add(new FrameItem(R.drawable.frlove9));
        dataSet3.add(new FrameItem(R.drawable.frlove10));
        dataSet3.add(new FrameItem(R.drawable.frlove11));
        dataSet3.add(new FrameItem(R.drawable.frlove12));
        dataSet3.add(new FrameItem(R.drawable.frlove13));
        dataSet3.add(new FrameItem(R.drawable.frlove14));
        dataSet3.add(new FrameItem(R.drawable.frlove15));
        dataSet3.add(new FrameItem(R.drawable.frlove16));
        dataSet3.add(new FrameItem(R.drawable.frlove17));
        dataSet3.add(new FrameItem(R.drawable.frlove18));
        dataSet3.add(new FrameItem(R.drawable.frlove19));
        dataSet3.add(new FrameItem(R.drawable.frlove20));
        dataSet3.add(new FrameItem(R.drawable.frlove21));
        dataSet3.add(new FrameItem(R.drawable.frlove22));
        dataSet3.add(new FrameItem(R.drawable.frlove23));
        dataSet3.add(new FrameItem(R.drawable.frlove24));
        dataSet3.add(new FrameItem(R.drawable.frlove25));
        dataSet3.add(new FrameItem(R.drawable.frlove26));
        dataSet3.add(new FrameItem(R.drawable.frlove27));
        dataSet3.add(new FrameItem(R.drawable.frlove28));
        dataSet3.add(new FrameItem(R.drawable.frlove29));
        dataSet3.add(new FrameItem(R.drawable.frlove30));
        dataSet3.add(new FrameItem(R.drawable.frlove31));
        dataSet3.add(new FrameItem(R.drawable.frlove32));
        dataSet3.add(new FrameItem(R.drawable.frlove33));
        dataSet3.add(new FrameItem(R.drawable.frlove35));
        dataSet3.add(new FrameItem(R.drawable.frlove36));
        dataSet3.add(new FrameItem(R.drawable.frlove37));
        dataSet3.add(new FrameItem(R.drawable.frlove38));
        dataSet3.add(new FrameItem(R.drawable.frlove39));
        dataSet3.add(new FrameItem(R.drawable.frlove40));


        dataSet4 = new ArrayList<>();
        dataSet4.add(new FrameItem(R.drawable.ic_clear_24));
        dataSet4.add(new FrameItem(R.drawable.frhallo1));
        dataSet4.add(new FrameItem(R.drawable.frhallo2));
        dataSet4.add(new FrameItem(R.drawable.frhallo3));
        dataSet4.add(new FrameItem(R.drawable.frhallo4));
        dataSet4.add(new FrameItem(R.drawable.frhallo5));
        dataSet4.add(new FrameItem(R.drawable.frhallo6));
        dataSet4.add(new FrameItem(R.drawable.frhallo7));
        dataSet4.add(new FrameItem(R.drawable.frhallo8));
        dataSet4.add(new FrameItem(R.drawable.frhallo9));
        dataSet4.add(new FrameItem(R.drawable.frhallo10));
        dataSet4.add(new FrameItem(R.drawable.frhallo11));
        dataSet4.add(new FrameItem(R.drawable.frhallo12));
        dataSet4.add(new FrameItem(R.drawable.frhallo13));
        dataSet4.add(new FrameItem(R.drawable.frhallo14));
        dataSet4.add(new FrameItem(R.drawable.frhallo15));
        dataSet4.add(new FrameItem(R.drawable.frhallo16));
        dataSet4.add(new FrameItem(R.drawable.frhallo17));
        dataSet4.add(new FrameItem(R.drawable.frhallo18));
        dataSet4.add(new FrameItem(R.drawable.frhallo19));
        dataSet4.add(new FrameItem(R.drawable.frhallo20));
        dataSet4.add(new FrameItem(R.drawable.frhallo21));
        dataSet4.add(new FrameItem(R.drawable.frhallo22));
        dataSet4.add(new FrameItem(R.drawable.frhallo23));
        dataSet4.add(new FrameItem(R.drawable.frhallo24));
        dataSet4.add(new FrameItem(R.drawable.frhallo25));
        dataSet4.add(new FrameItem(R.drawable.frhallo26));
        dataSet4.add(new FrameItem(R.drawable.frhallo27));
        dataSet4.add(new FrameItem(R.drawable.frhallo28));
        dataSet4.add(new FrameItem(R.drawable.frhallo29));
        dataSet4.add(new FrameItem(R.drawable.frhallo30));
        dataSet4.add(new FrameItem(R.drawable.frhallo31));
        dataSet4.add(new FrameItem(R.drawable.frhallo32));
        dataSet4.add(new FrameItem(R.drawable.frhallo33));
        dataSet4.add(new FrameItem(R.drawable.frhallo35));
        dataSet4.add(new FrameItem(R.drawable.frhallo36));
        dataSet4.add(new FrameItem(R.drawable.frhallo37));
        dataSet4.add(new FrameItem(R.drawable.frhallo38));
        dataSet4.add(new FrameItem(R.drawable.frhallo39));
        dataSet4.add(new FrameItem(R.drawable.frhallo40));
        dataSet4.add(new FrameItem(R.drawable.frhallo41));


        dataSet5 = new ArrayList<>();
        dataSet5.add(new FrameItem(R.drawable.ic_clear_24));
        dataSet5.add(new FrameItem(R.drawable.frchrist1));
        dataSet5.add(new FrameItem(R.drawable.frchrist2));
        dataSet5.add(new FrameItem(R.drawable.frchrist3));
        dataSet5.add(new FrameItem(R.drawable.frchrist4));
        dataSet5.add(new FrameItem(R.drawable.frchrist5));
        dataSet5.add(new FrameItem(R.drawable.frchrist6));
        dataSet5.add(new FrameItem(R.drawable.frchrist7));
        dataSet5.add(new FrameItem(R.drawable.frchrist8));
        dataSet5.add(new FrameItem(R.drawable.frchrist9));
        dataSet5.add(new FrameItem(R.drawable.frchrist10));
        dataSet5.add(new FrameItem(R.drawable.frchrist11));
        dataSet5.add(new FrameItem(R.drawable.frchrist12));
        dataSet5.add(new FrameItem(R.drawable.frchrist13));
        dataSet5.add(new FrameItem(R.drawable.frchrist14));
        dataSet5.add(new FrameItem(R.drawable.frchrist15));
        dataSet5.add(new FrameItem(R.drawable.frchrist16));
        dataSet5.add(new FrameItem(R.drawable.frchrist18));
        dataSet5.add(new FrameItem(R.drawable.frchrist19));
        dataSet5.add(new FrameItem(R.drawable.frchrist20));
        dataSet5.add(new FrameItem(R.drawable.frchrist21));
        dataSet5.add(new FrameItem(R.drawable.frchrist22));
        dataSet5.add(new FrameItem(R.drawable.frchrist23));
        dataSet5.add(new FrameItem(R.drawable.frchrist24));
        dataSet5.add(new FrameItem(R.drawable.frchrist25));
        dataSet5.add(new FrameItem(R.drawable.frchrist26));
        dataSet5.add(new FrameItem(R.drawable.frchrist27));
        dataSet5.add(new FrameItem(R.drawable.frchrist28));
        dataSet5.add(new FrameItem(R.drawable.frchrist29));
        dataSet5.add(new FrameItem(R.drawable.frchrist30));
        dataSet5.add(new FrameItem(R.drawable.frchrist31));
        dataSet5.add(new FrameItem(R.drawable.frchrist32));
        dataSet5.add(new FrameItem(R.drawable.frchrist33));
        dataSet5.add(new FrameItem(R.drawable.frchrist34));
        dataSet5.add(new FrameItem(R.drawable.frchrist35));
        dataSet5.add(new FrameItem(R.drawable.frchrist36));
        dataSet5.add(new FrameItem(R.drawable.frchrist37));
        dataSet5.add(new FrameItem(R.drawable.frchrist38));
        dataSet5.add(new FrameItem(R.drawable.frchrist39));
        dataSet5.add(new FrameItem(R.drawable.frchrist40));
        dataSet5.add(new FrameItem(R.drawable.frchrist41));
        dataSet5.add(new FrameItem(R.drawable.frchrist42));
        dataSet5.add(new FrameItem(R.drawable.frchrist43));
        dataSet5.add(new FrameItem(R.drawable.frchrist44));


        dataSet6 = new ArrayList<>();
        dataSet6.add(new FrameItem(R.drawable.ic_clear_24));
        dataSet6.add(new FrameItem(R.drawable.frnewy1));
        dataSet6.add(new FrameItem(R.drawable.frnewy2));
        dataSet6.add(new FrameItem(R.drawable.frnewy3));
        dataSet6.add(new FrameItem(R.drawable.frnewy4));
        dataSet6.add(new FrameItem(R.drawable.frnewy5));
        dataSet6.add(new FrameItem(R.drawable.frnewy6));
        dataSet6.add(new FrameItem(R.drawable.frnewy7));
        dataSet6.add(new FrameItem(R.drawable.frnewy8));
        dataSet6.add(new FrameItem(R.drawable.frnewy9));
        dataSet6.add(new FrameItem(R.drawable.frnewy10));
        dataSet6.add(new FrameItem(R.drawable.frnewy11));
        dataSet6.add(new FrameItem(R.drawable.frnewy12));
        dataSet6.add(new FrameItem(R.drawable.frnewy13));
        dataSet6.add(new FrameItem(R.drawable.frnewy14));
        dataSet6.add(new FrameItem(R.drawable.frnewy15));
        dataSet6.add(new FrameItem(R.drawable.frnewy16));
        dataSet6.add(new FrameItem(R.drawable.frnewy17));
        dataSet6.add(new FrameItem(R.drawable.frnewy18));
        dataSet6.add(new FrameItem(R.drawable.frnewy19));
        dataSet6.add(new FrameItem(R.drawable.frnewy20));


    }
    private boolean shouldShowAd(int position) {
        return position == 3 || position == 6 || position == 8 || position == 10 || position >= 12;
    }

    private void showInterstitialAd(int position,Runnable onAdDismissed) {
        if (viewedAdPositions.contains(position)) {
            onAdDismissed.run();
            return;
        }
        ArrayList<String> adIds = new ArrayList<>();
        adIds.add(getString(R.string.AM_frame_selected_inter));
        adRequestTime = SystemClock.elapsedRealtime();
//        analyticsHelper.logAdRequested(getContext().getString(R.string.AM_frame_selected_inter), "inter");
        //interads4
        InterAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                getActivity(), getString(R.string.AM_frame_selected_inter), new AdShow_InterstitialCallback() {
                    @Override
                    public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {
                        analyticsHelper.logAdClick(logAdClick);
                    }

                    @Override
                    public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {
                        analyticsHelper.logAdClosed(logAdClosed);
                        viewedAdPositions.add(position);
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
                },true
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
//
////                analyticsHelper.logAdLoaded(s,"Inter",loadTime,true);
//                analyticsHelper.logAdLoaded(logAdLoaded);
//            }
//
//            @Override
//            public void onAdFailedToLoad(@NonNull String s, @NonNull LoadAdError loadAdError, @NonNull AdData.LogAdLoadFailure logAdLoadFailure) {
//                analyticsHelper.logAdLoadFailure(logAdLoadFailure);
//                onAdDismissed.run();
//
//            }
//
//
//
//
//        }).showPreloadedAd(getActivity(), new AdShow_InterstitialCallback() {
//            @Override
//            public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
//            analyticsHelper.logAdImpression(logAdImpression);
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
//                viewedAdPositions.add(position);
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
//
//
//
//        },true);
    }

    private void apply(FrameItem frameItem, int position) {
        if (this.prewedding_mframeFragmentListener != null) {
            this.prewedding_mframeFragmentListener.onFrame(frameItem,position);
        } else {
            Toast.makeText(getActivity(), getString(R.string.try_again), Toast.LENGTH_SHORT).show();
        }
    }
}

