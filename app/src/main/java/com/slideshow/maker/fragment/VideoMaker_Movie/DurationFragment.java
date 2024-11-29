package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;

import com.triple.photo.video.maker.R;

public class DurationFragment extends Fragment {
    DurationFragmentListener prewedding_listener;

    public interface DurationFragmentListener {
        void onDurationSelect(int i);
    }

    public void prewedding_setDurationFragmentListener(DurationFragmentListener durationFragmentListener) {
        this.prewedding_listener = durationFragmentListener;
    }

    @SuppressLint("CutPasteId")
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_movie_duration, viewGroup, false);
        ImageView ivTwo = (ImageView) inflate.findViewById(R.id.ivTwo);
        ImageView ivThree = (ImageView) inflate.findViewById(R.id.ivThree);
        ImageView ivFour = (ImageView) inflate.findViewById(R.id.ivFour);
        ImageView ivFive = (ImageView) inflate.findViewById(R.id.ivFive);
        ImageView ivSix = (ImageView) inflate.findViewById(R.id.ivSix);
        ImageView ivEight = (ImageView) inflate.findViewById(R.id.ivEight);
        inflate.findViewById(R.id.llTwo).setOnClickListener(v -> {
            setNoActive(ivTwo, ivThree, ivFour, ivFive, ivSix, ivEight);
            ivTwo.setSelected(true);
            DurationFragment.this.prewedding_listener.onDurationSelect(2000);
        });
        inflate.findViewById(R.id.llThree).setOnClickListener(v -> {
            setNoActive(ivTwo, ivThree, ivFour, ivFive, ivSix, ivEight);
            ivThree.setSelected(true);
            DurationFragment.this.prewedding_listener.onDurationSelect(3000);
        });
        inflate.findViewById(R.id.llFour).setOnClickListener(v -> {
            setNoActive(ivTwo, ivThree, ivFour, ivFive, ivSix, ivEight);
            ivFour.setSelected(true);
            DurationFragment.this.prewedding_listener.onDurationSelect(4000);
        });
        inflate.findViewById(R.id.llFive).setOnClickListener(v -> {
            setNoActive(ivTwo, ivThree, ivFour, ivFive, ivSix, ivEight);
            ivFive.setSelected(true);
            DurationFragment.this.prewedding_listener.onDurationSelect(5000);
        });
        inflate.findViewById(R.id.llSix).setOnClickListener(v -> {
            setNoActive(ivTwo, ivThree, ivFour, ivFive, ivSix, ivEight);
            ivSix.setSelected(true);
            DurationFragment.this.prewedding_listener.onDurationSelect(6000);
        });
        inflate.findViewById(R.id.llEight).setOnClickListener(v -> {
            setNoActive(ivTwo, ivThree, ivFour, ivFive, ivSix, ivEight);
            ivEight.setSelected(true);
            DurationFragment.this.prewedding_listener.onDurationSelect(8000);
        });
        setNoActive(ivTwo, ivThree, ivFour, ivFive, ivSix, ivEight);
        ivTwo.setSelected(true);
        return inflate;
    }

    private void setNoActive(ImageView ivTwo, ImageView ivThree, ImageView ivFour, ImageView ivFive, ImageView ivSix, ImageView ivEight) {
        ivTwo.setSelected(false);
        ivThree.setSelected(false);
        ivFour.setSelected(false);
        ivFive.setSelected(false);
        ivSix.setSelected(false);
        ivEight.setSelected(false);
    }
}
