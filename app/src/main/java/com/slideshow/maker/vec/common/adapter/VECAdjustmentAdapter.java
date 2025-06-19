package com.slideshow.maker.vec.common.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity.VideoEditActivity;
import com.slideshow.maker.vec.common.VECGlFilterItem;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.List;

public class VECAdjustmentAdapter extends RecyclerView.Adapter<VECAdjustmentAdapter.MyViewHolder> {

    Context context;
    VECGlFilterItem vecGlFilterItemFocused;
    List<VECGlFilterItem> vecGlFilterItemList;
    VECAdjustmentAdapterListener adjustmentAdapterListener;

    public VECAdjustmentAdapter(@NonNull Context context, @NonNull VECAdjustmentAdapterListener adjustmentAdapterListener, @NonNull List<VECGlFilterItem> vecGlFilterItemList) {
        this.context = context;
        this.adjustmentAdapterListener = adjustmentAdapterListener;
        this.vecGlFilterItemList = vecGlFilterItemList;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(LayoutInflater.from(this.context).inflate(R.layout.vec_item_adjustment, viewGroup, false));
    }

    public void onBindViewHolder(final MyViewHolder myViewHolder, final int i) {
        VECGlFilterItem vecGlFilterItem = vecGlFilterItemList.get(i);
        myViewHolder.imageView.setSelected(VideoEditActivity.ratio_selected == i);
        if (vecGlFilterItemFocused != null && vecGlFilterItemFocused.equals(vecGlFilterItem)) {
            myViewHolder.textView.setTextColor(context.getColor(R.color.colorPrimary));
            myViewHolder.imageView.setColorFilter(ContextCompat.getColor(context, R.color.white), android.graphics.PorterDuff.Mode.SRC_IN);
            myViewHolder.imageView.setBackground(ContextCompat.getDrawable(context, R.drawable.vec_bg_button_circle_primary));
        } else {
            myViewHolder.textView.setTextColor(context.getColor(R.color.vec_textColor));
            myViewHolder.imageView.setColorFilter(ContextCompat.getColor(context, R.color.vec_textColor), android.graphics.PorterDuff.Mode.SRC_IN);
            myViewHolder.imageView.setBackground(ContextCompat.getDrawable(context, R.drawable.vec_bg_button_circle_grey));
        }
        myViewHolder.textView.setText(vecGlFilterItem.getName());
        myViewHolder.imageView.setImageResource(vecGlFilterItem.getDrawableId());
        myViewHolder.imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                myViewHolder.imageView.setSelected(true);
                VECAdjustmentAdapter.this.vecGlFilterItemFocused = vecGlFilterItem;
                VECAdjustmentAdapter.this.notifyDataSetChanged();
                adjustmentAdapterListener.onClickAdjustment(vecGlFilterItem);
            }
        });
    }

    @Override
    public int getItemCount() {
        return this.vecGlFilterItemList.size();
    }

    public void updateList(@NonNull List<VECGlFilterItem> filterList) {
        List<VECGlFilterItem> clonedList = new ArrayList(filterList);
        if (!clonedList.isEmpty()) {
            vecGlFilterItemList.clear();
            vecGlFilterItemList.addAll(clonedList);
            notifyDataSetChanged();
        }
    }

    public void updateVECGlFilterItemFocused(@Nullable VECGlFilterItem filter) {
        vecGlFilterItemFocused = filter;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;

        public MyViewHolder(View view) {
            super(view);
            this.imageView = (ImageView) view.findViewById(R.id.adjustment_image);
            this.textView = (TextView) view.findViewById(R.id.adjustment_text);
        }
    }

    public interface VECAdjustmentAdapterListener {
        void onClickAdjustment(@NonNull VECGlFilterItem filter);
    }
}
