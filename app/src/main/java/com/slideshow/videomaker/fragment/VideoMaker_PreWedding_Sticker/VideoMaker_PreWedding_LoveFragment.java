package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_Sticker;

import android.annotation.SuppressLint;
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

public class VideoMaker_PreWedding_LoveFragment extends Fragment implements VideoMaker_PreWedding_StickerAdapter.StickerAdaperListener {
    ArrayList<VideoMaker_Sample> prewedding_heartsList;
    StickerListener prewedding_listener;
    RecyclerView prewedding_recyclerView;

    public void setStickerListener(StickerListener stickerListener) {
        this.prewedding_listener = stickerListener;
    }

    @SuppressLint("WrongConstant")
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.sticker_recyclerview, viewGroup, false);
        RecyclerView findViewById = inflate.findViewById(R.id.recyclerSticker);
        this.prewedding_recyclerView = findViewById;
        findViewById.setLayoutManager(new LinearLayoutManager(getActivity(),RecyclerView.HORIZONTAL, false));
        this.prewedding_heartsList = prewedding_HeartList();
        this.prewedding_recyclerView.setAdapter(new VideoMaker_PreWedding_StickerAdapter(this.prewedding_heartsList, getActivity(), this));
        return inflate;
    }

    private ArrayList<VideoMaker_Sample> prewedding_HeartList() {
        ArrayList<VideoMaker_Sample> prewedding_arrayList = new ArrayList<>();
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart1));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart2));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart3));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart5));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart6));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart7));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart8));
        prewedding_arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart9));
        return prewedding_arrayList;
    }

    public void onStickerSelected(int i) {
        StickerListener stickerListener = this.prewedding_listener;
        if (stickerListener != null) {
            stickerListener.onStickerClick(i);
        }
    }
}
