package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_texttools;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.SeekBar;

import androidx.fragment.app.Fragment;

import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_FormatTextFragmentListener;
import com.slideshow.videomaker.view.VideoMaker_PreWedding_ToggleImageButton;
import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_FormatTextFragment extends Fragment implements View.OnClickListener {
    ImageView prewedding_btnAlignCenter;
    ImageView prewedding_btnAlignLeft;
    ImageView prewedding_btnAlignRight;
    VideoMaker_PreWedding_ToggleImageButton prewedding_btnAllCaps;
    VideoMaker_PreWedding_ToggleImageButton prewedding_btnBold;
    VideoMaker_PreWedding_ToggleImageButton prewedding_btnItalic;
    VideoMaker_PreWedding_FormatTextFragmentListener prewedding_listener;
    SeekBar prewedding_seekBarPadding;
    SeekBar prewedding_seekBarTextSize;

    public void setprewedding_listener(VideoMaker_PreWedding_FormatTextFragmentListener formatTextFragmentListener) {
        this.prewedding_listener = formatTextFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_text_format, viewGroup, false);
        this.prewedding_btnAlignLeft =  inflate.findViewById(R.id.btn_align_left);
        this.prewedding_btnAlignCenter =  inflate.findViewById(R.id.btn_align_center);
        this.prewedding_btnAlignRight =  inflate.findViewById(R.id.btn_align_right);
        this.prewedding_btnAlignLeft.setOnClickListener(this);
        this.prewedding_btnAlignRight.setOnClickListener(this);
        this.prewedding_btnAlignCenter.setOnClickListener(this);
        this.prewedding_btnBold =  inflate.findViewById(R.id.btn_bold);
        this.prewedding_btnItalic =  inflate.findViewById(R.id.btn_italic);
        this.prewedding_btnAllCaps =  inflate.findViewById(R.id.btn_all_caps);
        SeekBar seekBar =  inflate.findViewById(R.id.seebar_text_size);
        this.prewedding_seekBarTextSize = seekBar;
        seekBar.setMax(60);
        this.prewedding_seekBarTextSize.setProgress(15);
        this.prewedding_seekBarTextSize.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener != null) {
                    VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextSize(i);
                }
            }
        });
        SeekBar seekBar2 =  inflate.findViewById(R.id.sbPadding);
        this.prewedding_seekBarPadding = seekBar2;
        seekBar2.setMax(100);
        this.prewedding_seekBarPadding.setProgress(5);
        this.prewedding_seekBarPadding.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener != null) {
                    VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextPadding(i);
                }
            }
        });
        this.prewedding_btnBold.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener == null) {
                    return;
                }
                if (z) {
                    if (VideoMaker_PreWedding_FormatTextFragment.this.prewedding_btnItalic.isChecked()) {
                        VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextStyle(1);
                    } else {
                        VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextStyle(2);
                    }
                } else if (VideoMaker_PreWedding_FormatTextFragment.this.prewedding_btnItalic.isChecked()) {
                    VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextStyle(3);
                } else {
                    VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextStyle(4);
                }
            }
        });
        this.prewedding_btnItalic.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener == null) {
                    return;
                }
                if (z) {
                    if (VideoMaker_PreWedding_FormatTextFragment.this.prewedding_btnBold.isChecked()) {
                        VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextStyle(1);
                    } else if (!VideoMaker_PreWedding_FormatTextFragment.this.prewedding_btnBold.isChecked()) {
                        VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextStyle(3);
                    }
                } else if (VideoMaker_PreWedding_FormatTextFragment.this.prewedding_btnBold.isChecked()) {
                    VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextStyle(2);
                } else if (!VideoMaker_PreWedding_FormatTextFragment.this.prewedding_btnBold.isChecked()) {
                    VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextStyle(4);
                }
            }
        });
        this.prewedding_btnAllCaps.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener == null) {
                    return;
                }
                if (z) {
                    VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextStyle(5);
                } else {
                    VideoMaker_PreWedding_FormatTextFragment.this.prewedding_listener.onTextStyle(6);
                }
            }
        });
        return inflate;
    }

    public void onClick(View view) {
        if (this.prewedding_listener != null) {
            switch (view.getId()) {
                case R.id.btn_align_center:
                    this.prewedding_listener.onTextAlign(2);
                    return;
                case R.id.btn_align_left:
                    this.prewedding_listener.onTextAlign(1);
                    return;
                case R.id.btn_align_right:
                    this.prewedding_listener.onTextAlign(3);
                    return;
                default:
            }
        }
    }
}
