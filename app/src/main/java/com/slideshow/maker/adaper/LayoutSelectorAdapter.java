package com.slideshow.maker.adaper;

import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.triple.photo.video.maker.R;

public class LayoutSelectorAdapter extends RecyclerView.Adapter<LayoutSelectorAdapter.ViewHolder> {

    private final int[] layoutThumbnails;
    private final OnLayoutClickListener listener;
    private int selectedIndex = 0;

    public interface OnLayoutClickListener {
        void onLayoutSelected(int layoutIndex);
    }

    public LayoutSelectorAdapter(int[] layoutThumbnails, OnLayoutClickListener listener) {
        this.layoutThumbnails = layoutThumbnails;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ImageView imageView = new ImageView(parent.getContext());
        int size = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, 80, parent.getResources().getDisplayMetrics());
        int padding = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, 4, parent.getResources().getDisplayMetrics());

        imageView.setLayoutParams(new RecyclerView.LayoutParams(size, size));
        imageView.setPadding(padding, padding, padding, padding);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

        return new ViewHolder(imageView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.imageView.setImageResource(layoutThumbnails[position]);

        // Set highlight nếu được chọn
        if (position == selectedIndex) {
            holder.imageView.setBackgroundResource(R.drawable.bg_selected_border);
        } else {
            holder.imageView.setBackgroundResource(0);
        }

        holder.imageView.setOnClickListener(v -> {
            int prevSelected = selectedIndex;
            selectedIndex = holder.getAdapterPosition();

            notifyItemChanged(prevSelected);
            notifyItemChanged(selectedIndex);

            if (listener != null) listener.onLayoutSelected(selectedIndex);
        });
    }

    @Override
    public int getItemCount() {
        return layoutThumbnails.length;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;

        ViewHolder(@NonNull ImageView itemView) {
            super(itemView);
            imageView = itemView;
        }
    }
}


