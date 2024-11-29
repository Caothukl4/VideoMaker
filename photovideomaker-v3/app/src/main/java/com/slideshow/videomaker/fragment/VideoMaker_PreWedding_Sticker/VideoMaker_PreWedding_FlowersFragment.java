package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_Sticker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import com.triple.photo.video.maker.R;
import com.slideshow.maker.listener.StickerListener;
import com.slideshow.maker.model.VideoMaker_Sample;

public class VideoMaker_PreWedding_FlowersFragment extends Fragment implements VideoMaker_PreWedding_StickerAdapter.StickerAdaperListener {
    ArrayList<VideoMaker_Sample> prewedding_flowersList;
    StickerListener prewedding_listener;
    RecyclerView prewedding_recyclerView;

    public void setStickerListener(StickerListener stickerListener) {
        this.prewedding_listener = stickerListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.sticker_recyclerview, viewGroup, false);
        RecyclerView findViewById = inflate.findViewById(R.id.recyclerSticker);
        this.prewedding_recyclerView = findViewById;
        findViewById.setLayoutManager(new LinearLayoutManager(getActivity(),RecyclerView.HORIZONTAL, false));
        this.prewedding_flowersList = prewedding_FlowerList();
        this.prewedding_recyclerView.setAdapter(new VideoMaker_PreWedding_StickerAdapter(this.prewedding_flowersList, getActivity(), this));
        return inflate;
    }

    private ArrayList<VideoMaker_Sample> prewedding_FlowerList() {
        ArrayList<VideoMaker_Sample> arrayList = new ArrayList<>();
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco1));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco2));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco3));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco4));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco5));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco7));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco8));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco9));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco10));
        return arrayList;
    }

    public void onStickerSelected(int i) {
        this.prewedding_listener.onStickerClick(i);
    }
}
