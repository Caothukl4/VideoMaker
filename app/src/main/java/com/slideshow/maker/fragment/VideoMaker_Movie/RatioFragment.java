package com.slideshow.maker.fragment.VideoMaker_Movie;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.triple.photo.video.maker.R;

public class RatioFragment extends Fragment implements View.OnClickListener {
    private ImageView prewedding_border1;
    private ImageView prewedding_border2;
    private ImageView prewedding_border3;
    private ImageView prewedding_border4;
    private ImageView prewedding_border5;
    private RatioFragmentListener prewedding_listener;

    public interface RatioFragmentListener {
        void onRatio(int i);
    }

    public void RatioFragmentListener(RatioFragmentListener ratioFragmentListener) {
        this.prewedding_listener = ratioFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_movie_ratio, viewGroup, false);
        inflate.findViewById(R.id.btn_square).setOnClickListener(this);
        inflate.findViewById(R.id.btn34).setOnClickListener(this);
        inflate.findViewById(R.id.btn43).setOnClickListener(this);
        inflate.findViewById(R.id.btn169).setOnClickListener(this);
        inflate.findViewById(R.id.btn916).setOnClickListener(this);
        this.prewedding_border1 = inflate.findViewById(R.id.border_1);
        this.prewedding_border2 = inflate.findViewById(R.id.border_2);
        this.prewedding_border3 = inflate.findViewById(R.id.border_3);
        this.prewedding_border4 = inflate.findViewById(R.id.border_4);
        this.prewedding_border5 = inflate.findViewById(R.id.border_5);
        prewedding_setBorder(1);
        return inflate;
    }

    public void onClick(View view) {
        if (this.prewedding_listener != null) {
            int id = view.getId();
            if (id != R.id.btn_square) {
                switch (id) {
                    case R.id.btn169:
                        this.prewedding_listener.onRatio(169);
                        prewedding_setBorder(2);
                        return;
                    case R.id.btn34:
                        this.prewedding_listener.onRatio(34);
                        prewedding_setBorder(3);
                        return;
                    case R.id.btn43:
                        this.prewedding_listener.onRatio(43);
                        prewedding_setBorder(4);
                        return;
                    case R.id.btn916:
                        this.prewedding_listener.onRatio(916);
                        prewedding_setBorder(1);
                        return;
                    default:
                }
            } else {
                this.prewedding_listener.onRatio(11);
                prewedding_setBorder(0);
            }
        } else {
            Toast.makeText(getActivity(), getString(R.string.try_again), Toast.LENGTH_SHORT).show();
        }
    }

    private void prewedding_setBorder(int i) {
        ImageView[] frameLayoutArr = {this.prewedding_border1, this.prewedding_border2, this.prewedding_border3, this.prewedding_border4, this.prewedding_border5};
        for (int i2 = 0; i2 < 5; i2++) {
            if (i2 == i) {
                frameLayoutArr[i2].setSelected(true);
            } else {
                frameLayoutArr[i2].setSelected(false);
            }
        }
    }
}
