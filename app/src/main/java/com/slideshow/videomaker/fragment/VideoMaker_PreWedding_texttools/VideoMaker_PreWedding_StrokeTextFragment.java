package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_texttools;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.videomaker.adapter.VideoMaker_PreWedding_ColorAdapter;
import com.slideshow.videomaker.view.VideoMaker_PreWedding_RoundFrameLayout;
import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.builder.ColorPickerClickListener;
import com.flask.colorpicker.builder.ColorPickerDialogBuilder;

import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_StrokeFragmentListener;
import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_StrokeTextFragment extends Fragment implements VideoMaker_PreWedding_ColorAdapter.ColorAdapterListener {
    private VideoMaker_PreWedding_ColorAdapter prewedding_adapter;

    public VideoMaker_PreWedding_RoundFrameLayout prewedding_btn_color_picker_stroke;

    public VideoMaker_PreWedding_StrokeFragmentListener prewedding_listener;
    private RecyclerView prewedding_recyclerStrokeColor;
    private SeekBar prewedding_sbStrokeWidth;

    public void setprewedding_listener(VideoMaker_PreWedding_StrokeFragmentListener strokeFragmentListener) {
        this.prewedding_listener = strokeFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_text_stroke, viewGroup, false);
        this.prewedding_recyclerStrokeColor = inflate.findViewById(R.id.recycler_color_stroke);
        this.prewedding_sbStrokeWidth = (SeekBar) inflate.findViewById(R.id.sb_stroke_width);
        this.prewedding_btn_color_picker_stroke = (VideoMaker_PreWedding_RoundFrameLayout) inflate.findViewById(R.id.btn_picker_color_stroke);
        this.prewedding_recyclerStrokeColor.setHasFixedSize(true);
        this.prewedding_recyclerStrokeColor.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.HORIZONTAL, false));
        VideoMaker_PreWedding_ColorAdapter colorAdapter = new VideoMaker_PreWedding_ColorAdapter(getActivity(), this);
        this.prewedding_adapter = colorAdapter;
        this.prewedding_recyclerStrokeColor.setAdapter(colorAdapter);
        this.prewedding_btn_color_picker_stroke.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ColorPickerDialogBuilder.with(VideoMaker_PreWedding_StrokeTextFragment.this.getActivity()).setTitle("Select color").wheelType(ColorPickerView.WHEEL_TYPE.FLOWER).density(12).setPositiveButton((CharSequence) "OK", (ColorPickerClickListener) new ColorPickerClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i, Integer[] numArr) {
                        if (VideoMaker_PreWedding_StrokeTextFragment.this.prewedding_listener != null) {
                            VideoMaker_PreWedding_StrokeTextFragment.this.prewedding_listener.onStrokeColorSelected(i);
                            VideoMaker_PreWedding_StrokeTextFragment.this.prewedding_btn_color_picker_stroke.getprewedding_delegate().setprewedding_backgroundColor(i);
                            VideoMaker_PreWedding_StrokeTextFragment.this.prewedding_btn_color_picker_stroke.getprewedding_delegate().setprewedding_strokeColor(VideoMaker_PreWedding_StrokeTextFragment.this.getResources().getColor(R.color.icChecked));
                        }
                    }
                }).setNegativeButton( "Cancel",  new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                }).build().show();
            }
        });
        this.prewedding_sbStrokeWidth.setMax(200);
        this.prewedding_sbStrokeWidth.setProgress(0);
        this.prewedding_sbStrokeWidth.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (VideoMaker_PreWedding_StrokeTextFragment.this.prewedding_listener != null) {
                    VideoMaker_PreWedding_StrokeTextFragment.this.prewedding_listener.onStrokeWidthChangeListener(i / 10);
                }
            }
        });
        return inflate;
    }

    public void onColorItemSelected(int i) {
        VideoMaker_PreWedding_StrokeFragmentListener strokeFragmentListener = this.prewedding_listener;
        if (strokeFragmentListener != null) {
            strokeFragmentListener.onStrokeColorSelected(i);
        }
    }
}
