package com.slideshow.videomaker.adapter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import com.slideshow.maker.model.FontModel;
import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_FontAdapter extends RecyclerView.Adapter<VideoMaker_PreWedding_FontAdapter.FontViewHolder> {
    Context prewedding_context;
    List<FontModel> prewedding_fontList;
    FontAdapterClickListener prewedding_listener;
    public int selectedPosition = 0;

    public void setSelectedPosition(int selectedPosition) {
        if(selectedPosition != this.selectedPosition){
            notifyItemChanged(this.selectedPosition);
            this.selectedPosition = selectedPosition;
            notifyItemChanged(this.selectedPosition);
        }
    }

    public interface FontAdapterClickListener {
        void onFontItemSelected(int position);
    }

    public VideoMaker_PreWedding_FontAdapter(Context context2, FontAdapterClickListener fontAdapterClickListener, List<FontModel> list) {
        this.prewedding_context = context2;
        this.prewedding_listener = fontAdapterClickListener;
        this.prewedding_fontList = list;
    }

    public FontViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new FontViewHolder(LayoutInflater.from(this.prewedding_context).inflate(R.layout.item_font, viewGroup, false));

    }

    public void onBindViewHolder(FontViewHolder fontViewHolder, int i) {
        AssetManager assets = this.prewedding_context.getAssets();
        fontViewHolder.txt_font_demo.setTypeface(Typeface.createFromAsset(assets, "font/" + this.prewedding_fontList.get(i).getFont()));
        fontViewHolder.fontName.setText(this.prewedding_fontList.get(i).getName());
        if(this.selectedPosition == i){
            fontViewHolder.font_section.setBackgroundResource(R.drawable.bg_font_item_selected);
        }
        else{
            fontViewHolder.font_section.setBackgroundResource(R.drawable.bg_font_item);
        }
    }

    public int getItemCount() {
        return this.prewedding_fontList.size();
    }

    public class FontViewHolder extends RecyclerView.ViewHolder {
        RelativeLayout font_section;
        TextView txt_font_demo, fontName;
        public FontViewHolder(View view) {
            super(view);
            this.txt_font_demo =  view.findViewById(R.id.txt_font_demo);
            this.font_section =  view.findViewById(R.id.font_section);
            this.fontName = view.findViewById(R.id.fontName);
            this.font_section.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    VideoMaker_PreWedding_FontAdapter.this.prewedding_listener.onFontItemSelected(getAdapterPosition());
                    notifyItemChanged(selectedPosition);
                    selectedPosition = getAdapterPosition();
                    notifyItemChanged(selectedPosition);
                }
            });
        }
    }
}
