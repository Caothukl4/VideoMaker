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
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.slideshow.maker.model.FilterItem;
import com.slideshow.maker.model.FilterType;
import com.slideshow.maker.model.FrameItem;
import com.slideshow.maker.viewsvideo.VideoMaker_RoundRectView;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class FrameAdapter extends RecyclerView.Adapter<FrameAdapter.ViewHolderFrame> {
    ArrayList<FrameItem> prewedding_frameArrayList;
    FrameAdapter.FrameAdapterListener prewedding_listener;
    Context prewedding_mContext;
    int prewedding_row_selected = 0;
    private final Set<Integer> viewedAdPositions = new HashSet<>();
    public interface FrameAdapterListener {
        void onFrameSelected(FrameItem frameItem, int position);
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
    @Override
    public void onBindViewHolder(FrameAdapter.ViewHolderFrame viewHolderFilter, int i) {
        FrameItem item = prewedding_frameArrayList.get(i);

        viewHolderFilter.ic_ads.setVisibility(View.GONE);

        // Scale nhỏ cho nút clear
        if (item.getImgRes() == R.drawable.ic_clear_24) {
            viewHolderFilter.frame_section.setScaleX(0.6f);
            viewHolderFilter.frame_section.setScaleY(0.6f);
            viewHolderFilter.frame_section.setScaleType(ImageView.ScaleType.FIT_XY);
            viewHolderFilter.frame_section.setAdjustViewBounds(true);
        } else {
            viewHolderFilter.frame_section.setScaleX(1f);
            viewHolderFilter.frame_section.setScaleY(1f);
        }

        // Load ảnh
        if (item.isFromUrl()) {
            Glide.with(prewedding_mContext)
                    .load(item.getImgUrl())
                    .thumbnail(0.1f)
                    .into(viewHolderFilter.frame_section);
        } else {
            Glide.with(prewedding_mContext)
                    .load(item.getImgRes())
                    .thumbnail(0.1f)
                    .into(viewHolderFilter.frame_section);
        }

        // Border khi được chọn
        if (prewedding_row_selected == i) {
            viewHolderFilter.frameContainer.setBorderWidth(
                    prewedding_mContext.getResources().getDimension(R.dimen.border_width));
            viewHolderFilter.frameContainer.setprewedding_borderColor(
                    prewedding_mContext.getResources().getColor(R.color.colorPrimary));
        } else {
            viewHolderFilter.frameContainer.setBorderWidth(0f);
            viewHolderFilter.frameContainer.setprewedding_borderColor(
                    prewedding_mContext.getResources().getColor(android.R.color.transparent));
        }

        // Hiển thị icon quảng cáo nếu cần
        if (shouldShowAd(i) && !viewedAdPositions.contains(i)
                && FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.FRAME_SELECTED_INTER).isOn()) {
            viewHolderFilter.ic_ads.setVisibility(View.VISIBLE);
        }
    }

    private boolean shouldShowAd(int position) {
        return position == 3 || position == 6 || position == 8 || position == 10 || position >= 12;
    }
    public int getItemCount() {
        return this.prewedding_frameArrayList.size();
    }

    public class ViewHolderFrame extends RecyclerView.ViewHolder {
        VideoMaker_RoundRectView frameContainer;
        ImageView frame_section;
        ImageView ic_ads;

        public ViewHolderFrame(View view) {
            super(view);
            this.frameContainer = (VideoMaker_RoundRectView) view.findViewById(R.id.frameContainer);
            this.frame_section = (ImageView) view.findViewById(R.id.frame_img);
            ic_ads = view.findViewById(R.id.ic_ads);
            view.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && position < prewedding_frameArrayList.size()) {
                    if (prewedding_listener != null) {
                        if (shouldShowAd(position)) {
                            viewedAdPositions.add(position);
                        }
                        prewedding_listener.onFrameSelected(prewedding_frameArrayList.get(position), position);

                    }

                    int previousSelected = prewedding_row_selected;
                    prewedding_row_selected = position;

                    if (previousSelected != prewedding_row_selected) {
                        notifyItemChanged(previousSelected);
                    }
                    notifyItemChanged(prewedding_row_selected);
                }
            });
        }
    }

}
