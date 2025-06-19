package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;


import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.StickerView.view.BubbleTextView;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity.VideoEditActivity;
import com.triple.photo.video.maker.R;

import java.io.File;
import java.util.ArrayList;


public class FonstyleAdapter extends RecyclerView.Adapter<FonstyleAdapter.MyViewHolder> {
    Context context;
    ArrayList<String> fontPath;
    int selected = -1;

    public FonstyleAdapter(Context context, ArrayList<String> arrayList) {
        this.context = context;
        this.fontPath = arrayList;
        Log.d("AdapterLogCheck", "WorksCalled");
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(this.context).inflate(R.layout.vec_item_font, viewGroup, false);
        Log.d("AdapterLogCheck", "WorksCalled_onCreateViewHolder");
        return new MyViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(MyViewHolder myViewHolder, int i) {
        int adapterPosition = myViewHolder.getAdapterPosition();
        if (adapterPosition == RecyclerView.NO_POSITION) {
            return; // Tránh lỗi khi ViewHolder không hợp lệ
        }

        String path = this.fontPath.get(adapterPosition);
        String[] pathSplit = path.split("/");
        String[] fontNameSplit = pathSplit[pathSplit.length - 1].split("\\.");
        String[] fontNameSplit2 = fontNameSplit[0].split("_");
        String fontNameFinal = fontNameSplit2[0];

        myViewHolder.fontNameItem.setText(fontNameFinal);

        // Caching Typeface để tránh tạo mới liên tục
        Typeface typeface = Typeface.createFromFile(new File(path));
        myViewHolder.fontTextItem.setTypeface(typeface);

        if (VideoEditActivity.mCurrentView instanceof BubbleTextView) {
            this.selected = ((BubbleTextView) VideoEditActivity.mCurrentView).getSelectedFontPos();
        }

        if (this.selected == adapterPosition) {
            myViewHolder.fontNameItem.setTextColor(context.getColor(R.color.colorPrimary));
            myViewHolder.fontTextItem.setBackgroundResource(R.drawable.vec_bg_button_export);
            myViewHolder.fontTextItem.setTextColor(context.getColor(R.color.white));
        } else {
            myViewHolder.fontNameItem.setTextColor(context.getColor(R.color.vec_textColor));
            myViewHolder.fontTextItem.setBackgroundResource(R.drawable.bg_native_home);
            myViewHolder.fontTextItem.setTextColor(context.getColor(R.color.vec_textColor));
        }

        myViewHolder.fontTextItem.setOnClickListener(view -> {
            if (VideoEditActivity.mCurrentView instanceof BubbleTextView) {
                VideoEditActivity._updateVECBubbleTextView(adapterPosition);
                FonstyleAdapter.this.selected = adapterPosition;
                FonstyleAdapter.this.notifyDataSetChanged();
            }
        });
    }


    @Override
    public int getItemCount() {
        return this.fontPath.size();
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView fontNameItem;
        TextView fontTextItem;

        public MyViewHolder(View view) {
            super(view);
            this.fontNameItem = (TextView) view.findViewById(R.id.fontNameItem);
            this.fontTextItem = (TextView) view.findViewById(R.id.fontTextItem);
        }
    }
}
