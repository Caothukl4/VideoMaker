package com.slideshow.videomaker.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.builder.ColorPickerClickListener;
import com.flask.colorpicker.builder.ColorPickerDialogBuilder;

import com.slideshow.videomaker.adapter.VideoMaker_PreWedding_ColorAdapter;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_ColorFragmentListener;
import com.slideshow.videomaker.view.VideoMaker_PreWedding_RoundFrameLayout;
import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_ColorFragment extends Fragment implements VideoMaker_PreWedding_ColorAdapter.ColorAdapterListener {
    private VideoMaker_PreWedding_ColorAdapter prewedding_adapterTextColor;

    public VideoMaker_PreWedding_RoundFrameLayout prewedding_btn_color_picker_text;

    public VideoMaker_PreWedding_ColorFragmentListener prewedding_listener;
    private RecyclerView prewedding_recyclerColorText;
    private SeekBar prewedding_sbTranparencyText;

    public void setprewedding_listener(VideoMaker_PreWedding_ColorFragmentListener colorFragmentListener) {
        this.prewedding_listener = colorFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_text_color, viewGroup, false);
        this.prewedding_sbTranparencyText = (SeekBar) inflate.findViewById(R.id.sbTranparencyText);
        RecyclerView findViewById = inflate.findViewById(R.id.recycler_color_text);
        this.prewedding_recyclerColorText = findViewById;
        findViewById.setHasFixedSize(true);
        this.prewedding_recyclerColorText.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.HORIZONTAL, false));
        VideoMaker_PreWedding_ColorAdapter colorAdapter = new VideoMaker_PreWedding_ColorAdapter(getActivity(), this);
        this.prewedding_adapterTextColor = colorAdapter;
        this.prewedding_recyclerColorText.setAdapter(colorAdapter);
        VideoMaker_PreWedding_RoundFrameLayout roundFrameLayout =  inflate.findViewById(R.id.btn_picker_color_text);
        this.prewedding_btn_color_picker_text = roundFrameLayout;
        roundFrameLayout.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ColorPickerDialogBuilder.with(VideoMaker_PreWedding_ColorFragment.this.getActivity()).setTitle("Select color").wheelType(ColorPickerView.WHEEL_TYPE.FLOWER).density(12).setPositiveButton((CharSequence) "OK", (ColorPickerClickListener) new ColorPickerClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i, Integer[] numArr) {
                        if (VideoMaker_PreWedding_ColorFragment.this.prewedding_listener != null) {
                            VideoMaker_PreWedding_ColorFragment.this.prewedding_listener.onColorSelected(i);
                            VideoMaker_PreWedding_ColorFragment.this.prewedding_btn_color_picker_text.getprewedding_delegate().setprewedding_backgroundColor(i);
                            VideoMaker_PreWedding_ColorFragment.this.prewedding_btn_color_picker_text.getprewedding_delegate().setprewedding_strokeColor(VideoMaker_PreWedding_ColorFragment.this.getResources().getColor(R.color.icChecked));
                        }
                    }
                }).setNegativeButton( "Cancel",  new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                }).build().show();
            }
        });
        this.prewedding_sbTranparencyText.setMax(255);
        this.prewedding_sbTranparencyText.setProgress(255);
        this.prewedding_sbTranparencyText.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (VideoMaker_PreWedding_ColorFragment.this.prewedding_listener != null) {
                    VideoMaker_PreWedding_ColorFragment.this.prewedding_listener.onColorOpacityChangeListerner(i);
                }
            }
        });
        return inflate;
    }

    public void onColorItemSelected(int i) {
        VideoMaker_PreWedding_ColorFragmentListener colorFragmentListener = this.prewedding_listener;
        if (colorFragmentListener != null) {
            colorFragmentListener.onColorSelected(i);
        }
    }
}
