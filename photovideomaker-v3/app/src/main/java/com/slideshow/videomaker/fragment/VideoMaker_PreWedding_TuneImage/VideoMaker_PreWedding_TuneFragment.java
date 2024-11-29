package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_TuneImage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

import com.triple.photo.video.maker.R;
import com.slideshow.maker.listener.TuneImageFragmentListener;

public class VideoMaker_PreWedding_TuneFragment extends Fragment {
    TuneFragmentListener prewedding_listener;
    TabLayout prewedding_tabLayoutTune;
    ViewPager prewedding_viewPagerTune;

    public interface TuneFragmentListener {
        void onBrightnessChosse(int i);

        void onConstrastChosse(int i);

        void onHueChosee(int i);

        void onSaturationChosse(int i);
    }

    public void setTuneFragmentListener(TuneFragmentListener tuneFragmentListener) {
        this.prewedding_listener = tuneFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_image_tune, viewGroup, false);
        this.prewedding_tabLayoutTune = inflate.findViewById(R.id.tablayoutTune);
        ViewPager findViewById = inflate.findViewById(R.id.viewpagerTune);
        this.prewedding_viewPagerTune = findViewById;
        findViewById.setAdapter(new VideoMaker_PreWedding_TuneViewPagerAdapter(getChildFragmentManager(), getActivity(), new TuneImageFragmentListener() {
            public void onBrightnessChanged(int i) {
                VideoMaker_PreWedding_TuneFragment.this.prewedding_listener.onBrightnessChosse(i - 50);
            }

            public void onSaturationChanged(int i) {
                VideoMaker_PreWedding_TuneFragment.this.prewedding_listener.onSaturationChosse(i);
            }

            public void onConstrantChanged(int i) {
                VideoMaker_PreWedding_TuneFragment.this.prewedding_listener.onConstrastChosse(i);
            }

            public void onHueChanged(int i) {
                VideoMaker_PreWedding_TuneFragment.this.prewedding_listener.onHueChosee(i);
            }
        }));
        this.prewedding_viewPagerTune.setOffscreenPageLimit(4);
        this.prewedding_tabLayoutTune.setupWithViewPager(this.prewedding_viewPagerTune);
        return inflate;
    }
}
