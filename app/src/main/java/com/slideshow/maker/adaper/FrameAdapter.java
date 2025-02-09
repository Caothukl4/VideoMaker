package com.slideshow.maker.adaper;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.slideshow.maker.model.FilterItem;
import com.slideshow.maker.model.FrameItem;
import com.slideshow.maker.viewsvideo.VideoMaker_RoundRectView;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;

public class FrameAdapter extends RecyclerView.Adapter<FrameAdapter.ViewHolderFrame> {
    ArrayList<FrameItem> prewedding_frameArrayList;
    FrameAdapter.FrameAdapterListener prewedding_listener;
    Context prewedding_mContext;
    int prewedding_row_selected = 0;

    public interface FrameAdapterListener {
        void onFrameSelected(FrameItem frameItem);
    }
    public FrameAdapter(ArrayList<FrameItem> arrayList, Context context, FrameAdapter.FrameAdapterListener frameAdapterListener) {
        this.prewedding_frameArrayList = arrayList;
        this.prewedding_mContext = context;
        this.prewedding_listener = frameAdapterListener;
    }

    public FrameAdapter.ViewHolderFrame onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new FrameAdapter.ViewHolderFrame(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_frame, viewGroup, false));
    }


    @SuppressLint("ResourceType")
    public void onBindViewHolder(FrameAdapter.ViewHolderFrame viewHolderFilter, int i) {
        if(this.prewedding_frameArrayList.get(i).getImgRes() == R.drawable.ic_clear_24){
            viewHolderFilter.frame_section.setScaleX(0.6f);
            viewHolderFilter.frame_section.setScaleY(0.6f);
            viewHolderFilter.frame_section.setScaleType(ImageView.ScaleType.FIT_XY);
            viewHolderFilter.frame_section.setAdjustViewBounds(true);
        }
        if (this.prewedding_row_selected == i) {
            Glide.with(this.prewedding_mContext).load(Integer.valueOf(this.prewedding_frameArrayList.get(i).getImgRes())).thumbnail(0.1f).into(viewHolderFilter.frame_section);
            viewHolderFilter.frameContainer.setBorderWidth(this.prewedding_mContext.getResources().getDimension(R.dimen.border_width));
            viewHolderFilter.frameContainer.setprewedding_borderColor(this.prewedding_mContext.getResources().getColor(R.color.colorPrimary));
            return;
        }
        Glide.with(this.prewedding_mContext).load(Integer.valueOf(this.prewedding_frameArrayList.get(i).getImgRes())).thumbnail(0.1f).into(viewHolderFilter.frame_section);
        viewHolderFilter.frameContainer.setBorderWidth(0.0f);
        viewHolderFilter.frameContainer.setprewedding_borderColor(this.prewedding_mContext.getResources().getColor(17170445));
    }

    public int getItemCount() {
        return this.prewedding_frameArrayList.size();
    }

    public class ViewHolderFrame extends RecyclerView.ViewHolder {
        VideoMaker_RoundRectView frameContainer;
        ImageView frame_section;

        public ViewHolderFrame(View view) {
            super(view);
            this.frameContainer = (VideoMaker_RoundRectView) view.findViewById(R.id.frameContainer);
            this.frame_section = (ImageView) view.findViewById(R.id.frame_img);
            view.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (FrameAdapter.this.prewedding_frameArrayList.size() > FrameAdapter.ViewHolderFrame.this.getAdapterPosition() &&FrameAdapter.ViewHolderFrame.this.getAdapterPosition() >= 0) {
                        if (FrameAdapter.this.prewedding_listener != null) {
                            FrameAdapter.this.prewedding_listener.onFrameSelected(FrameAdapter.this.prewedding_frameArrayList.get(FrameAdapter.ViewHolderFrame.this.getAdapterPosition()));
                        }
                        FrameAdapter.this.prewedding_row_selected = FrameAdapter.ViewHolderFrame.this.getAdapterPosition();
                        FrameAdapter.this.notifyDataSetChanged();
                    }
                }
            });
        }
    }
}
