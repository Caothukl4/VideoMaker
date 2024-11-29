package com.slideshow.videomaker.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.fragment.app.Fragment;

import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_OverlaysFragmentListener;
import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_OverlaysFragment extends Fragment implements View.OnClickListener {
    LinearLayout prewedding_icChristmas;
    LinearLayout prewedding_icFood;
    LinearLayout prewedding_icLove;
    LinearLayout prewedding_icMotivation;
    LinearLayout prewedding_icPhrases;
    LinearLayout prewedding_icSayings;
    LinearLayout prewedding_icSummer;
    LinearLayout prewedding_icTravel;
    LinearLayout prewedding_icWinter;
    VideoMaker_PreWedding_OverlaysFragmentListener prewedding_listener;

    public void setprewedding_listener(VideoMaker_PreWedding_OverlaysFragmentListener overlaysFragmentListener) {
        this.prewedding_listener = overlaysFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_image_overlays, viewGroup, false);
        this.prewedding_icPhrases =  inflate.findViewById(R.id.ic_phrases);
        this.prewedding_icFood =  inflate.findViewById(R.id.ic_food);
        this.prewedding_icLove =  inflate.findViewById(R.id.ic_love);
        this.prewedding_icChristmas =  inflate.findViewById(R.id.ic_christmas);
        this.prewedding_icSayings =  inflate.findViewById(R.id.ic_sayings);
        this.prewedding_icSummer =  inflate.findViewById(R.id.ic_summer);
        this.prewedding_icWinter =  inflate.findViewById(R.id.ic_winter);
        this.prewedding_icTravel =  inflate.findViewById(R.id.ic_travel);
        this.prewedding_icMotivation =  inflate.findViewById(R.id.ic_motivation);
        this.prewedding_icPhrases.setOnClickListener(this);
        this.prewedding_icFood.setOnClickListener(this);
        this.prewedding_icLove.setOnClickListener(this);
        this.prewedding_icChristmas.setOnClickListener(this);
        this.prewedding_icSayings.setOnClickListener(this);
        this.prewedding_icSummer.setOnClickListener(this);
        this.prewedding_icWinter.setOnClickListener(this);
        this.prewedding_icTravel.setOnClickListener(this);
        this.prewedding_icMotivation.setOnClickListener(this);
        return inflate;
    }

    @SuppressLint("NonConstantResourceId")
    public void onClick(View view) {
        if (this.prewedding_listener != null) {
            switch (view.getId()) {
                case R.id.ic_christmas -> {
                    this.prewedding_listener.onChristmas();
                    return;
                }
                case R.id.ic_food -> {
                    this.prewedding_listener.onFood();
                    return;
                }
                case R.id.ic_love -> {
                    this.prewedding_listener.onLove();
                    return;
                }
                case R.id.ic_motivation -> {
                    this.prewedding_listener.onMotivation();
                    return;
                }
                case R.id.ic_phrases -> {
                    this.prewedding_listener.onPhrases();
                    return;
                }
                case R.id.ic_sayings -> {
                    this.prewedding_listener.onSayings();
                    return;
                }
                case R.id.ic_summer -> {
                    this.prewedding_listener.onSummer();
                    return;
                }
                case R.id.ic_travel -> {
                    this.prewedding_listener.onTravel();
                    return;
                }
                case R.id.ic_winter -> {
                    this.prewedding_listener.onWinter();
                    return;
                }
                default -> {
                }
            }
        }
    }
}/////
