package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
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
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.AdData;
import com.library.ads.code.admanager.AdLoad_InterstitialCallback;
import com.library.ads.code.admanager.AdShow_InterstitialCallback;
import com.library.ads.code.admanager.InterAdManager;
import com.library.ads.code.admanager_v1_9.InterAdManager_preloadLiveData;
import com.slideshow.maker.VideoMakerApp;
import com.slideshow.maker.adaper.FilterAdapter;
import com.slideshow.maker.adaper.FrameAdapter;

import com.slideshow.maker.model.FilterItem;
import com.slideshow.maker.model.FilterType;
import com.slideshow.maker.model.FrameItem;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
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

    private long  adRequestTime = 0;
    public interface FrameFragmentListener {
        void onFrame(FrameItem frameItem, int position);
    }
    private String currentScreen="FrameScreen";
    public void setFrameFragmentListener(FrameFragmentListener frameFragmentListener) {
        this.prewedding_mframeFragmentListener = frameFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_frame, viewGroup, false);

        // Ánh xạ RecyclerView
        this.prewedding_recyclerFrame = inflate.findViewById(R.id.frameRecyclerView);
        prewedding_setRecyclerFrame(dataSet1); // Hiển thị bộ dữ liệu mặc định (dataSet1)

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
                    Log.d("FrameFragment", "Không hiển thị quảng cáo");
                }
            }
        });
        this.prewedding_adapter = frameAdapter;
        this.prewedding_recyclerFrame.setAdapter(frameAdapter);
    }

    private void handleButtonClick(int buttonIndex) {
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
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily1.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily2.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily3.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily4.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily5.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily6.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily7.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily8.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily9.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily10.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily11.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily12.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily13.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily14.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily15.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily16.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily17.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily18.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily19.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily20.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily21.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily22.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily23.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily25.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily26.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily27.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily28.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily29.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily30.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily31.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily32.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily33.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily34.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily35.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily36.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily37.webp"));
        dataSet1.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frdaily38.webp"));

        if (dataSet1.size() > 1) {
            List<FrameItem> subList = dataSet1.subList(1, dataSet1.size());
            Collections.reverse(subList);
        }



        dataSet2 = new ArrayList<>();
        dataSet2.add(new FrameItem(R.drawable.ic_clear_24));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday1.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday2.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday3.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday4.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday5.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday6.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday7.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday8.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday9.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday10.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday11.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday12.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday13.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday14.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday15.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday16.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday17.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday18.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday19.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday20.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday21.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday22.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday23.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday24.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday25.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday26.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday27.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday28.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday29.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday30.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday31.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday32.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday33.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday34.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday35.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday36.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday37.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday38.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday39.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday40.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday41.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday42.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday43.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday44.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday45.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday46.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday47.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday48.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday49.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday50.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday52.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday53.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday54.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday55.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday56.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday57.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday58.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday59.webp"));
        dataSet2.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frbirthday60.webp"));

        if (dataSet2.size() > 1) {
            List<FrameItem> subList = dataSet2.subList(1, dataSet2.size());
            Collections.reverse(subList);
        }



        dataSet3 = new ArrayList<>();
        dataSet3.add(new FrameItem(R.drawable.ic_clear_24));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove1.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove2.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove3.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove4.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove5.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove6.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove7.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove8.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove9.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove10.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove11.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove12.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove13.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove14.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove15.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove16.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove17.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove18.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove19.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove20.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove21.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove22.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove23.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove24.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove25.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove26.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove27.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove28.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove29.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove30.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove31.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove32.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove33.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove35.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove36.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove37.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove38.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove39.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frlove40.webp"));


        if (dataSet3.size() > 1) {
            List<FrameItem> subList = dataSet3.subList(1, dataSet3.size());
            Collections.reverse(subList);
        }


        dataSet4 = new ArrayList<>();
        dataSet4.add(new FrameItem(R.drawable.ic_clear_24));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo1.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo2.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo3.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo4.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo5.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo6.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo7.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo8.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo9.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo10.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo11.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo12.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo13.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo14.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo15.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo16.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo17.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo18.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo19.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo20.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo21.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo22.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo23.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo24.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo25.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo26.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo27.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo28.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo29.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo30.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo31.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo32.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo33.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo35.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo36.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo37.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo38.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo39.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo40.webp"));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frhallo41.webp"));

        if (dataSet4.size() > 1) {
            List<FrameItem> subList = dataSet4.subList(1, dataSet4.size());
            Collections.reverse(subList);
        }



        dataSet5 = new ArrayList<>();
        dataSet5.add(new FrameItem(R.drawable.ic_clear_24));
        dataSet3.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist1.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist2.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist3.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist4.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist5.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist6.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist7.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist8.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist9.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist10.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist11.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist12.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist13.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist14.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist15.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist16.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist18.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist19.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist20.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist21.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist22.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist23.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist24.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist25.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist26.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist27.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist28.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist29.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist30.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist31.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist32.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist33.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist34.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist35.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist36.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist37.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist38.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist39.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist40.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist41.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist42.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist43.webp"));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frchrist44.webp"));

        if (dataSet5.size() > 1) {
            List<FrameItem> subList = dataSet5.subList(1, dataSet5.size());
            Collections.reverse(subList);
        }


        dataSet6 = new ArrayList<>();
        dataSet6.add(new FrameItem(R.drawable.ic_clear_24));
        dataSet5.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy1.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy2.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy3.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy4.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy5.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy6.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy7.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy8.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy9.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy10.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy11.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy12.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy13.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy14.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy15.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy16.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy17.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy18.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy19.webp"));
        dataSet6.add(new FrameItem("http://159.223.66.60:2025/public-pvm/frame/frnewy20.webp"));

        if (dataSet6.size() > 1) {
            List<FrameItem> subList = dataSet6.subList(1, dataSet6.size());
            Collections.reverse(subList);
        }


    }

    @Override
    public void onPause() {
        super.onPause();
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
        if(FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.FRAME_SELECTED_INTER).isOn())
        {
            InterAdManager_preloadLiveData.INSTANCE.loadAndShow(
                    getActivity(), getString(R.string.AM_frame_selected_inter), new AdShow_InterstitialCallback() {
                        @Override
                        public void onAdClicked(@NonNull String s, @NonNull AdData.LogAdClick logAdClick) {

                        }

                        @Override
                        public void onAdDismissed(@NonNull String s, @NonNull AdData.LogAdClosed logAdClosed) {

                            viewedAdPositions.add(position);
                            onAdDismissed.run();
                        }

                        @Override
                        public void onAdFailedToShow(@NonNull String s, @NonNull AdError adError, @NonNull AdData.LogAdShowFailure logAdShowFailure) {
                            onAdDismissed.run();
                        }

                        @Override
                        public void onAdImpression(@NonNull String s, @NonNull AdData.LogAdImpression logAdImpression, @NonNull AdData.LogBidderPerformance logBidderPerformance) {
                        }

                        @Override
                        public void onAdShowed(@NonNull String s) {

                        }
                    }
            );
        }else
        {
//            viewedAdPositions.add(position);
            onAdDismissed.run();
        }


    }

    private void apply(FrameItem frameItem, int position) {
        Log.d("FrameApply", "Applying frame at position: " + position +
                (frameItem.isFromUrl() ? ", URL: " + frameItem.getImgUrl() : ", ResId: " + frameItem.getImgRes()));

        if (this.prewedding_mframeFragmentListener != null) {
            this.prewedding_mframeFragmentListener.onFrame(frameItem, position);
            Log.d("FrameApply", "onFrame callback invoked");
        } else {
            Log.w("FrameApply", "prewedding_mframeFragmentListener is null");
            Toast.makeText(getActivity(), getString(R.string.try_again), Toast.LENGTH_SHORT).show();
        }
    }

}

