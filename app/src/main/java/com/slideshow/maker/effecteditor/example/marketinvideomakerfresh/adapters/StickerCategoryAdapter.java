package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters;

import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.recyclerview.widget.RecyclerView;


import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity.VideoEditActivity;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;


public class StickerCategoryAdapter extends RecyclerView.Adapter<StickerCategoryAdapter.MyViewHolder> {
    public static int pos;
    StickerImgAdapter adp_imgSticker;
    ArrayList<String> arrayNamesCat;
    ArrayList<Integer> arraylistItemIcons;
    VideoEditActivity editorActivity;
    ArrayList<ArrayList<Integer>> listOfSticker;
    RecyclerView rv_imgsticker;

    public StickerCategoryAdapter(VideoEditActivity editorActivity, ArrayList<Integer> arrayList, ArrayList<String> arrayList2, ArrayList<ArrayList<Integer>> arrayList3, RecyclerView recyclerView) {
        this.editorActivity = editorActivity;
        this.arraylistItemIcons = arrayList;
        this.listOfSticker = arrayList3;
        this.rv_imgsticker = recyclerView;
        this.arrayNamesCat = arrayList2;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.rv_sticker_cat_item, viewGroup, false));
    }

    @Override
    public void onBindViewHolder(MyViewHolder myViewHolder, int i) {
        // Lấy vị trí thực tế thay vì sử dụng 'i'
        int adapterPosition = myViewHolder.getAdapterPosition();

        if (adapterPosition == pos) {
            myViewHolder.ll_stickerbackground.setBackgroundResource(R.drawable.dot_selected);
        } else {
            myViewHolder.ll_stickerbackground.setBackgroundColor(Color.TRANSPARENT);
        }

        myViewHolder.iv_img.setOnClickListener(view -> {
            int newPos = myViewHolder.getAdapterPosition(); // Lấy vị trí mới nhất
            if (newPos == RecyclerView.NO_POSITION) return; // Tránh lỗi nếu item bị xóa

            int oldPos = pos;
            pos = newPos;

            // Chỉ cập nhật hai item thay vì toàn bộ danh sách
            notifyItemChanged(oldPos);
            notifyItemChanged(pos);

            StickerCategoryAdapter.this.adp_imgSticker =
                    new StickerImgAdapter(StickerCategoryAdapter.this.listOfSticker.get(newPos));



            StickerCategoryAdapter.this.adp_imgSticker.setOnImageStickeClickListner(str ->
                    StickerCategoryAdapter.this.editorActivity.addNewImageSticker(str)
            );

            StickerCategoryAdapter.this.rv_imgsticker.setAdapter(StickerCategoryAdapter.this.adp_imgSticker);
        });

        try {
            // Dòng code nghi ngờ gây lỗi
            myViewHolder.iv_img.setImageResource(this.arraylistItemIcons.get(adapterPosition));
        } catch (Exception e) {
            Log.e("ResourceError", "Error with resource: " + e.getMessage(), e);
        }

//        String categoryIconPath = "file:///android_asset/category_icons/" + this.arrayNamesCat.get(adapterPosition) + ".png";
//        Glide.with(myViewHolder.itemView.getContext())
//                .load(Uri.parse(categoryIconPath))
//                .into(myViewHolder.iv_img);
    }


    @Override
    public int getItemCount() {
        return this.arraylistItemIcons.size();
    }


    public static class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView iv_img;
        LinearLayout ll_stickerbackground;

        public MyViewHolder(View view) {
            super(view);
            this.iv_img = (ImageView) view.findViewById(R.id.iv_img);
            this.ll_stickerbackground = (LinearLayout) view.findViewById(R.id.ll_Stickerbackground);
        }
    }
}
