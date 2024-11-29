package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_texttools;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;

import androidx.fragment.app.Fragment;

import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_SpacingFragmentListener;
import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_SpacingTextFragment extends Fragment {

    public VideoMaker_PreWedding_SpacingFragmentListener prewedding_listener;
    private SeekBar prewedding_sbLetterSpacing;
    private SeekBar prewedding_sbLineHeight;

    public float getConvertedValue(int i) {
        return (((float) i) * 0.5f) / 10.0f;
    }

    public void setprewedding_listener(VideoMaker_PreWedding_SpacingFragmentListener spacingFragmentListener) {
        this.prewedding_listener = spacingFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_text_spacing, viewGroup, false);
        this.prewedding_sbLetterSpacing = (SeekBar) inflate.findViewById(R.id.sbLetterSpacing);
        this.prewedding_sbLineHeight = (SeekBar) inflate.findViewById(R.id.sbLineHeight);
        this.prewedding_sbLetterSpacing.setMax(90);
        this.prewedding_sbLetterSpacing.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (VideoMaker_PreWedding_SpacingTextFragment.this.prewedding_listener != null) {
                    VideoMaker_PreWedding_SpacingTextFragment.this.prewedding_listener.onSpacingLetter(VideoMaker_PreWedding_SpacingTextFragment.this.getConvertedValue(i));
                }
            }
        });
        this.prewedding_sbLineHeight.setMax(250);
        this.prewedding_sbLineHeight.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (VideoMaker_PreWedding_SpacingTextFragment.this.prewedding_listener != null) {
                    VideoMaker_PreWedding_SpacingTextFragment.this.prewedding_listener.onLineHeight(i);
                }
            }
        });
        return inflate;
    }
}
