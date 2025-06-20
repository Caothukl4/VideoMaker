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
        // THÊM DEBUG
        Log.d("StickerImgAdapter", "Constructor called with " + (stickerResIds != null ? stickerResIds.size() : "null") + " stickers");
        if (stickerResIds != null && !stickerResIds.isEmpty()) {
            Log.d("StickerImgAdapter", "First sticker ID: " + stickerResIds.get(0));
        }
    }

    @Override
    public Vholder onCreateViewHolder(ViewGroup viewGroup, int i) {
        this.context = viewGroup.getContext();
        Log.d("StickerImgAdapter", "onCreateViewHolder called");
        return new Vholder(LayoutInflater.from(context).inflate(R.layout.rv_singleimgsticker, viewGroup, false));
    }

    @Override
    public void onBindViewHolder(Vholder holder, int position) {
        Log.d("StickerImgAdapter", "onBindViewHolder called for position: " + position);
        holder.setData(position);
    }

    @Override
    public int getItemCount() {
        int count = stickerResIds != null ? stickerResIds.size() : 0;
        Log.d("StickerImgAdapter", "getItemCount: " + count);
        return count;
    }

    // THÊM METHOD ĐỂ UPDATE DATA
    public void updateData(ArrayList<Integer> newStickerResIds) {
        this.stickerResIds = newStickerResIds;
        Log.d("StickerImgAdapter", "Data updated with " + (newStickerResIds != null ? newStickerResIds.size() : "null") + " stickers");
        notifyDataSetChanged();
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

            // THÊM DEBUG
            if (iv_img == null) Log.e("StickerImgAdapter", "iv_img is null!");
            if (ll_Stickerbackground == null) Log.e("StickerImgAdapter", "ll_Stickerbackground is null!");
        }

        public void setData(final int position) {
            if (stickerResIds == null || position >= stickerResIds.size()) {
                Log.e("StickerImgAdapter", "Invalid position or null data: " + position);
                return;
            }

            final int resId = stickerResIds.get(position);
            Log.d("StickerImgAdapter", "Loading sticker at position " + position + " with resId: " + resId);

            try {
                Glide.with(context)
                        .load(resId)
                        .diskCacheStrategy(DiskCacheStrategy.ALL)
//                        .error(R.drawable.ic_error) // THÊM ERROR PLACEHOLDER
//                        .placeholder(R.drawable.ic_placeholder) // THÊM LOADING PLACEHOLDER
                        .into(iv_img);
            } catch (Exception e) {
                Log.e("StickerImgAdapter", "Error loading image: " + e.getMessage());
            }

            if (selectedResId == resId) {
                ll_Stickerbackground.setBackground(ContextCompat.getDrawable(context, R.drawable.imgsticker_selected));
            } else {
                ll_Stickerbackground.setBackground(ContextCompat.getDrawable(context, R.drawable.imgsticker_unselected));
            }

            itemView.setOnClickListener(v -> {
                Log.d("StickerImgAdapter", "Sticker clicked: " + resId);
                if (stkclick != null) {
                    stkclick.stickerClick(resId);
                    selectedSticker(resId);
                }
            });
        }
    }
}


