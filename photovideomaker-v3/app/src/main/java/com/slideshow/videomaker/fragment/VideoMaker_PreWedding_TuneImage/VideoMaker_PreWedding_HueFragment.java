package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_TuneImage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.triple.photo.video.maker.R;
import com.slideshow.maker.viewsvideo.VideoMaker_CustomSeekBar;

public class VideoMaker_PreWedding_HueFragment extends Fragment {
    HueFragmentListener prewedding_listener;
    private VideoMaker_CustomSeekBar prewedding_seekBar;
    public TextView prewedding_tvProgress;

    public interface HueFragmentListener {
        void onHueChoose(int i);
    }

    public void setHueListener(HueFragmentListener hueFragmentListener) {
        this.prewedding_listener = hueFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_tune_seekbar, viewGroup, false);
        this.prewedding_seekBar = inflate.findViewById(R.id.seekbar_tune);
        this.prewedding_tvProgress = (TextView) inflate.findViewById(R.id.tvTuneProgress);
        this.prewedding_seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                int i2 = i - 50;
                VideoMaker_PreWedding_HueFragment.this.prewedding_tvProgress.setText(String.valueOf(i2));
                VideoMaker_PreWedding_HueFragment.this.prewedding_listener.onHueChoose(i2);
            }
        });
        return inflate;
    }
}
