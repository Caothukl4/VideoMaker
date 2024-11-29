package com.slideshow.videomaker.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import com.slideshow.videomaker.view.VideoMaker_PreWedding_RoundFrameLayout;
import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_ColorAdapter extends RecyclerView.Adapter<VideoMaker_PreWedding_ColorAdapter.ColorViewHolder> {
    List<Integer> prewedding_colorList;
    Context prewedding_context;
    ColorAdapterListener prewedding_listener;
    int prewedding_row_selected = -1;

    public interface ColorAdapterListener {
        void onColorItemSelected(int i);
    }

    public VideoMaker_PreWedding_ColorAdapter(Context context2, ColorAdapterListener colorAdapterListener) {
        this.prewedding_context = context2;
        this.prewedding_colorList = prewedding_genColorList();
        this.prewedding_listener = colorAdapterListener;
    }

    public ColorViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ColorViewHolder(LayoutInflater.from(this.prewedding_context).inflate(R.layout.item_color, viewGroup, false));
    }

    public void onBindViewHolder(ColorViewHolder colorViewHolder, int i) {
        if (this.prewedding_row_selected == i) {
            colorViewHolder.color_section.getprewedding_delegate().setprewedding_strokeColor(this.prewedding_context.getResources().getColor(R.color.icChecked));
        } else {
            colorViewHolder.color_section.getprewedding_delegate().setprewedding_strokeColor(17170445);
        }
        colorViewHolder.color_section.getprewedding_delegate().setprewedding_backgroundColor(this.prewedding_colorList.get(i).intValue());
    }

    public int getItemCount() {
        return this.prewedding_colorList.size();
    }

    public class ColorViewHolder extends RecyclerView.ViewHolder {
        VideoMaker_PreWedding_RoundFrameLayout color_section;

        public ColorViewHolder(View view) {
            super(view);
            this.color_section =  view.findViewById(R.id.color_section);
            view.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (ColorViewHolder.this.getAdapterPosition() < VideoMaker_PreWedding_ColorAdapter.this.prewedding_colorList.size()) {
                        VideoMaker_PreWedding_ColorAdapter.this.prewedding_listener.onColorItemSelected(VideoMaker_PreWedding_ColorAdapter.this.prewedding_colorList.get(ColorViewHolder.this.getAdapterPosition()).intValue());
                        VideoMaker_PreWedding_ColorAdapter.this.prewedding_row_selected = ColorViewHolder.this.getAdapterPosition();
                        VideoMaker_PreWedding_ColorAdapter.this.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    private List<Integer> prewedding_genColorList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(Color.parseColor("#FFFFFF")));
        arrayList.add(Integer.valueOf(Color.parseColor("#000000")));
        arrayList.add(Integer.valueOf(Color.parseColor("#0098F1")));
        arrayList.add(Integer.valueOf(Color.parseColor("#4CC259")));
        arrayList.add(Integer.valueOf(Color.parseColor("#FFC859")));
        arrayList.add(Integer.valueOf(Color.parseColor("#FF8523")));
        arrayList.add(Integer.valueOf(Color.parseColor("#FF3A4A")));
        arrayList.add(Integer.valueOf(Color.parseColor("#E90060")));
        arrayList.add(Integer.valueOf(Color.parseColor("#B300B6")));
        arrayList.add(Integer.valueOf(Color.parseColor("#FF0000")));
        arrayList.add(Integer.valueOf(Color.parseColor("#FF7E88")));
        arrayList.add(Integer.valueOf(Color.parseColor("#FFD0D1")));
        arrayList.add(Integer.valueOf(Color.parseColor("#FFDAB2")));
        arrayList.add(Integer.valueOf(Color.parseColor("#FFC07E")));
        arrayList.add(Integer.valueOf(Color.parseColor("#E18B42")));
        arrayList.add(Integer.valueOf(Color.parseColor("#a36138")));
        arrayList.add(Integer.valueOf(Color.parseColor("#4A2829")));
        arrayList.add(Integer.valueOf(Color.parseColor("#004C30")));
        arrayList.add(Integer.valueOf(Color.parseColor("#2C2C2C")));
        arrayList.add(Integer.valueOf(Color.parseColor("#393939")));
        arrayList.add(Integer.valueOf(Color.parseColor("#555555")));
        arrayList.add(Integer.valueOf(Color.parseColor("#727272")));
        arrayList.add(Integer.valueOf(Color.parseColor("#989898")));
        arrayList.add(Integer.valueOf(Color.parseColor("#B1B1B1")));
        arrayList.add(Integer.valueOf(Color.parseColor("#C7C7C7")));
        arrayList.add(Integer.valueOf(Color.parseColor("#DBDBDB")));
        arrayList.add(Integer.valueOf(Color.parseColor("#F0F0F0")));
        return arrayList;
    }
}
