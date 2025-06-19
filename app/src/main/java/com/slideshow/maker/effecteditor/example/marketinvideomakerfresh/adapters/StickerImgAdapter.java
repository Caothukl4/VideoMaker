package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;


public class StickerImgAdapter extends RecyclerView.Adapter<StickerImgAdapter.Vholder> {

    private ArrayList<Integer> stickerResIds;
    private Context context;
    private int selectedResId = -1;
    private onImageStickerClick stkclick;

    public interface onImageStickerClick {
        void stickerClick(int resId);
    }

    public StickerImgAdapter(ArrayList<Integer> stickerResIds) {
        this.stickerResIds = stickerResIds;
    }

    @Override
    public Vholder onCreateViewHolder(ViewGroup viewGroup, int i) {
        this.context = viewGroup.getContext();
        return new Vholder(LayoutInflater.from(context).inflate(R.layout.rv_singleimgsticker, viewGroup, false));
    }

    @Override
    public void onBindViewHolder(Vholder holder, int position) {
        holder.setData(position);
    }

    @Override
    public int getItemCount() {
        return stickerResIds.size();
    }

    public void selectedSticker(int resId) {
        this.selectedResId = resId;
        notifyDataSetChanged();
    }

    public void setOnImageStickeClickListner(onImageStickerClick listener) {
        this.stkclick = listener;
    }

    public class Vholder extends RecyclerView.ViewHolder {
        ImageView iv_img;
        LinearLayout ll_Stickerbackground;

        public Vholder(View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_img);
            ll_Stickerbackground = itemView.findViewById(R.id.ll_Stickerbackground);
        }

        public void setData(final int position) {
            final int resId = stickerResIds.get(position);

            Glide.with(context)
                    .load(resId)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(iv_img);

            if (selectedResId == resId) {
                ll_Stickerbackground.setBackground(ContextCompat.getDrawable(context, R.drawable.imgsticker_selected));
            } else {
                ll_Stickerbackground.setBackground(ContextCompat.getDrawable(context, R.drawable.imgsticker_unselected));
            }

            itemView.setOnClickListener(v -> {
                if (stkclick != null) {
                    stkclick.stickerClick(resId);
                    selectedSticker(resId);
                }
            });
        }
    }
}


