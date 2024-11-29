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

public class VideoMaker_PreWedding_FireWorkFragment extends Fragment implements VideoMaker_PreWedding_StickerAdapter.StickerAdaperListener {
    ArrayList<VideoMaker_Sample> prewedding_fireWorkList;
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
        this.prewedding_fireWorkList = prewedding_FireWorks();
        this.prewedding_recyclerView.setAdapter(new VideoMaker_PreWedding_StickerAdapter(this.prewedding_fireWorkList, getActivity(), this));
        return inflate;
    }

    public ArrayList<VideoMaker_Sample> prewedding_FireWorks() {
        ArrayList<VideoMaker_Sample> prewedding_arrayList = new ArrayList<>();
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework1));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework2));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework3));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework4));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework5));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework6));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework7));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework8));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework9));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework10));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework11));
        return prewedding_arrayList;
    }

    public void onStickerSelected(int i) {
        this.prewedding_listener.onStickerClick(i);
    }
}
