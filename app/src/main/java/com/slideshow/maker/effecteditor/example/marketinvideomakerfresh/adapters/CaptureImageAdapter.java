package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.triple.photo.video.maker.R;

import java.util.List;

public class CaptureImageAdapter extends RecyclerView.Adapter<CaptureImageAdapter.CaptureViewHolder> {

    private final Context context;

    private int selectedImagePosition = -1;
    private OnItemClickListener listener;
    private final List<Bitmap> imageList;

    public interface OnItemClickListener {
        void onItemClick(int position, Bitmap selectedBitmap);
        void onDeleteClick(int position);
    }


    public CaptureImageAdapter(Context context, List<Bitmap> imageList) {
        this.context = context;
        this.imageList = imageList;
    }

    @NonNull
    @Override
    public CaptureViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_photo, parent, false);
        return new CaptureViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CaptureViewHolder holder, int position) {
        Bitmap bitmap = imageList.get(position);
        holder.imageCaptured.setImageBitmap(bitmap);

        holder.itemView.setBackgroundResource(0);
        holder.btnDeleteContainer.setVisibility(View.VISIBLE);

        holder.itemView.setOnClickListener(v -> {
            handleItemClick(position);
        });

        holder.btnDeleteContainer.setOnClickListener(v -> {
            handleDeleteClick(position);
        });

    }

    private void handleItemClick(int position) {
        if (position < 0 || position >= imageList.size()) {
            return;
        }

        Bitmap selectedBitmap = imageList.get(position);

        if (listener != null) {
            listener.onItemClick(position, selectedBitmap);
        }
    }

    private void handleDeleteClick(int position) {
        if (position < 0 || position >= imageList.size()) {
            return;
        }

        if (listener != null) {
            listener.onDeleteClick(position);
        }
    }

    public int getSelectedPosition() {
        return selectedImagePosition;
    }

    public void clearSelection() {
        if (selectedImagePosition != -1) {
            int oldSelected = selectedImagePosition;
            selectedImagePosition = -1;
            if (oldSelected < imageList.size()) {
                notifyItemChanged(oldSelected);
            }
        }
    }

    public void onItemRemoved(int position) {
        notifyItemRemoved(position);

        // Update remaining items if needed
        if (position < imageList.size()) {
            notifyItemRangeChanged(position, imageList.size() - position);
        }
    }

    @Override
    public int getItemCount() {
        return imageList.size();
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public static class CaptureViewHolder extends RecyclerView.ViewHolder {
        ImageView imageCaptured;
        View btnDeleteContainer;

        public CaptureViewHolder(@NonNull View itemView) {
            super(itemView);
            imageCaptured = itemView.findViewById(R.id.imgViewPhoto);
            btnDeleteContainer = itemView.findViewById(R.id.item_photo_close_container);
        }
    }
}

