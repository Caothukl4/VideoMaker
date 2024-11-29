package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_Sticker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import com.triple.photo.video.maker.R;
import com.slideshow.maker.model.VideoMaker_Sample;
import com.slideshow.maker.viewsvideo.VideoMaker_SquareImageView;

public class VideoMaker_PreWedding_StickerAdapter extends RecyclerView.Adapter<VideoMaker_PreWedding_StickerAdapter.ViewHolderSticker> {
    StickerAdaperListener prewedding_listener;
    Context prewedding_mContext;
    ArrayList<VideoMaker_Sample> prewedding_stickerArrayList;
    int selectedPosition = RecyclerView.NO_POSITION;

    public interface StickerAdaperListener {
        void onStickerSelected(int i);
    }

    public VideoMaker_PreWedding_StickerAdapter(ArrayList<VideoMaker_Sample> arrayList, Context context, StickerAdaperListener stickerAdaperListener) {
        this.prewedding_stickerArrayList = arrayList;
        this.prewedding_mContext = context;
        this.prewedding_listener = stickerAdaperListener;
    }

    public ViewHolderSticker onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolderSticker(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_sticker, viewGroup, false));
    }

    public void onBindViewHolder(ViewHolderSticker viewHolderSticker, int i) {
        viewHolderSticker.prewedding_imgSticker.setImageResource(this.prewedding_stickerArrayList.get(i).getImgSample());
        if(this.selectedPosition == i){
            viewHolderSticker.prewedding_imgSticker.setBackgroundResource(R.drawable.bg_sticker_card_selected);
        }
        else{
            viewHolderSticker.prewedding_imgSticker.setBackgroundResource(R.drawable.bg_sticker_card);
        }
    }

    public int getItemCount() {
        return this.prewedding_stickerArrayList.size();
    }

    public class ViewHolderSticker extends RecyclerView.ViewHolder {
        VideoMaker_SquareImageView prewedding_imgSticker;
        View view;
        public ViewHolderSticker(View view) {
            super(view);
            this.prewedding_imgSticker = view.findViewById(R.id.imgSticker);
            this.view = view;
            view.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    VideoMaker_PreWedding_StickerAdapter.this.prewedding_listener.onStickerSelected(VideoMaker_PreWedding_StickerAdapter.this.prewedding_stickerArrayList.get(ViewHolderSticker.this.getAdapterPosition()).getImgSample());
                    notifyItemChanged(selectedPosition);
                    selectedPosition = getAdapterPosition();
                    notifyItemChanged(selectedPosition);
                }
            });
        }
    }
}
