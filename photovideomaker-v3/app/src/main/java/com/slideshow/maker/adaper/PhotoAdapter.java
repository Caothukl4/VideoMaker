package com.slideshow.maker.adaper;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.maker.model.VideoMaker_Photo;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.h6ah4i.android.widget.advrecyclerview.draggable.DraggableItemAdapter;
import com.h6ah4i.android.widget.advrecyclerview.draggable.ItemDraggableRange;
import com.h6ah4i.android.widget.advrecyclerview.utils.AbstractDraggableItemViewHolder;

import java.io.File;
import java.util.ArrayList;

import com.triple.photo.video.maker.R;
import com.slideshow.maker.listener.itemClickListener;
import com.slideshow.maker.viewsvideo.VideoMaker_SquareImageView;

public class PhotoAdapter extends RecyclerView.Adapter<PhotoAdapter.PhotoAdapterViewHolder> implements DraggableItemAdapter<PhotoAdapter.PhotoAdapterViewHolder> {
    itemClickListener prewedding_listener;
    private final Context prewedding_mContext;
    private ArrayList<VideoMaker_Photo> prewedding_mPhotos = new ArrayList<>();

    public boolean onCheckCanDrop(int i, int i2) {
        return true;
    }

    public boolean onCheckCanStartDrag(PhotoAdapterViewHolder photoAdapterViewHolder, int i, int i2, int i3) {
        return true;
    }

    public ItemDraggableRange onGetItemDraggableRange(PhotoAdapterViewHolder photoAdapterViewHolder, int i) {
        return null;
    }

    public void onItemDragFinished(int i, int i2, boolean z) {
    }

    public void onItemDragStarted(int i) {
    }

    public PhotoAdapter(ArrayList<VideoMaker_Photo> arrayList, Context context, itemClickListener itemClickListener) {
        this.prewedding_mPhotos = arrayList;
        this.prewedding_mContext = context;
        this.prewedding_listener = itemClickListener;
    }

    public long getItemId(int i) {
        return this.prewedding_mPhotos.get(i).id;
    }

    @Override
    public PhotoAdapterViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_photo, viewGroup, false);
        final PhotoAdapterViewHolder photoAdapterViewHolder = new PhotoAdapterViewHolder(inflate);

        // Click listener for the whole item
        inflate.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                prewedding_listener.onItemClick(view, photoAdapterViewHolder.getLayoutPosition());
            }
        });

        // Click listener for the close button
        inflate.findViewById(R.id.item_photo_close_container).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                prewedding_listener.onItemDeleteClick(view, photoAdapterViewHolder.getLayoutPosition());
            }
        });

        return photoAdapterViewHolder;
    }


    public void onBindViewHolder(PhotoAdapterViewHolder photoAdapterViewHolder, int i) {
        Uri fromFile = Uri.fromFile(new File(this.prewedding_mPhotos.get(i).paths));
        Glide.with(this.prewedding_mContext).load(fromFile).apply((BaseRequestOptions<?>) new RequestOptions()).thumbnail(0.1f).into((ImageView) photoAdapterViewHolder.ivPhoto);
    }

    public int getItemCount() {
        return this.prewedding_mPhotos.size();
    }

    public void onMoveItem(int i, int i2) {
        this.prewedding_mPhotos.add(i2, this.prewedding_mPhotos.remove(i));
    }

    public class PhotoAdapterViewHolder extends AbstractDraggableItemViewHolder {

        public VideoMaker_SquareImageView ivPhoto;

        public PhotoAdapterViewHolder(View view) {
            super(view);
            this.ivPhoto = (VideoMaker_SquareImageView) view.findViewById(R.id.imgViewPhoto);
        }
    }
}
