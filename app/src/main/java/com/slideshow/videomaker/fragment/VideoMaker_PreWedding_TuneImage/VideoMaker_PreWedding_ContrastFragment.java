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

public class VideoMaker_PreWedding_ContrastFragment extends Fragment {
    ConstrastFragmentListener prewedding_listener;
    private VideoMaker_CustomSeekBar prewedding_seekBar;

    public TextView prewedding_tvProgress;

    public interface ConstrastFragmentListener {
        void onConstrastChoose(int i);
    }

    public void setConstrastListener(ConstrastFragmentListener constrastFragmentListener) {
        this.prewedding_listener = constrastFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_tune_seekbar, viewGroup, false);
        this.prewedding_seekBar = inflate.findViewById(R.id.seekbar_tune);
        this.prewedding_tvProgress =  inflate.findViewById(R.id.tvTuneProgress);
        this.prewedding_seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                int i2 = i - 50;
                VideoMaker_PreWedding_ContrastFragment.this.prewedding_tvProgress.setText(String.valueOf(i2));
                if (VideoMaker_PreWedding_ContrastFragment.this.prewedding_listener != null) {
                    VideoMaker_PreWedding_ContrastFragment.this.prewedding_listener.onConstrastChoose(i2);
                }
            }
        });
        return inflate;
    }
}
