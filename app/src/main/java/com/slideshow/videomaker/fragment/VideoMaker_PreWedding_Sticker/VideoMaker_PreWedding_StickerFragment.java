package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_Sticker;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.maker.model.VideoMaker_Sample;

import com.triple.photo.video.maker.R;

import java.util.ArrayList;

public class VideoMaker_PreWedding_StickerFragment extends Fragment implements VideoMaker_PreWedding_StickerAdapter.StickerAdaperListener  {
    StickerFragmentListener prewedding_listener;
    RecyclerView prewedding_recyclerViewSticker;
    ArrayList<VideoMaker_Sample> prewedding_stickerArrays;

    @Override
    public void onStickerSelected(int i) {
        if(this.prewedding_listener != null){
            this.prewedding_listener.onStickerFragmentClick(BitmapFactory.decodeResource(this.getResources(), i));
        }
    }


    public interface StickerFragmentListener {
        void onStickerFragmentClick(Bitmap bitmap);
    }

    public void setStickerFragmentListener(StickerFragmentListener stickerFragmentListener) {
        this.prewedding_listener = stickerFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_image_sticker, viewGroup, false);
        RecyclerView findViewById = inflate.findViewById(R.id.recyclerViewSticker);
        this.prewedding_recyclerViewSticker = findViewById;
        findViewById.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.HORIZONTAL, false));
        this.prewedding_stickerArrays = prewedding_StickerList();
        this.prewedding_recyclerViewSticker.setAdapter(new VideoMaker_PreWedding_StickerAdapter(this.prewedding_stickerArrays, getActivity(), this));

        return inflate;
    }

    public ArrayList<VideoMaker_Sample> prewedding_StickerList() {
        ArrayList<VideoMaker_Sample> arrayList = new ArrayList<>();
        arrayList.add(new VideoMaker_Sample(R.drawable.aa1));
        arrayList.add(new VideoMaker_Sample(R.drawable.aa2));
        arrayList.add(new VideoMaker_Sample(R.drawable.aa3));
        arrayList.add(new VideoMaker_Sample(R.drawable.aa4));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_noel1));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_noel2));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_noel3));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_noel4));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_noel5));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_noel6));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_noel7));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_light1));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_light2));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_light6));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_light9));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_light10));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_light11));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart1));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart2));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart3));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart5));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart6));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart7));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart8));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_heart9));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco1));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco2));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco3));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco4));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco5));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco7));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco8));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco9));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_deco10));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework1));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework2));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework3));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework4));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework5));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework6));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework7));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework8));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework9));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework10));
        arrayList.add(new VideoMaker_Sample(R.drawable.vb_firework11));

//        arrayList.add(new VideoMaker_Sample(R.drawable.add2));
//        arrayList.add(new VideoMaker_Sample(R.drawable.add3));
//        arrayList.add(new VideoMaker_Sample(R.drawable.add4));
//        arrayList.add(new VideoMaker_Sample(R.drawable.add5));
//        arrayList.add(new VideoMaker_Sample(R.drawable.add6));


        return arrayList;
    }
}
