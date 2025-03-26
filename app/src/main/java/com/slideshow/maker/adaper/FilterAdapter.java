package com.slideshow.maker.adaper;

import static android.view.View.GONE;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.slideshow.maker.model.FilterType;
import com.triple.photo.video.maker.R;
import com.slideshow.maker.model.FilterItem;
import com.slideshow.maker.viewsvideo.VideoMaker_RoundRectView;

public class FilterAdapter extends RecyclerView.Adapter<FilterAdapter.ViewHolderFilter> {
    ArrayList<FilterItem> prewedding_filterArrayList;
    FilterAdapterListener prewedding_listener;
    Context prewedding_mContext;
    int prewedding_row_selected = 0;
    private final Set<Integer> viewedAdPositions = new HashSet<>();

    public interface FilterAdapterListener {
        void onFilterSelected(FilterItem filterItem);
    }

    public FilterAdapter(ArrayList<FilterItem> arrayList, Context context, FilterAdapterListener filterAdapterListener) {
        this.prewedding_filterArrayList = arrayList;
        this.prewedding_mContext = context;
        this.prewedding_listener = filterAdapterListener;
    }

    public ViewHolderFilter onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolderFilter(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_filter, viewGroup, false));
    }

    @SuppressLint("ResourceType")
    public void onBindViewHolder(ViewHolderFilter viewHolderFilter, int i) {
        FilterItem filterItem = prewedding_filterArrayList.get(i);
        viewHolderFilter.ic_ads.setVisibility(GONE);
        if (this.prewedding_row_selected == i) {
            Glide.with(this.prewedding_mContext).load(Integer.valueOf(this.prewedding_filterArrayList.get(i).getImgRes())).thumbnail(0.1f).into(viewHolderFilter.filter_section);
            viewHolderFilter.filterContainer.setBorderWidth(this.prewedding_mContext.getResources().getDimension(R.dimen.border_width));
            viewHolderFilter.filterContainer.setprewedding_borderColor(this.prewedding_mContext.getResources().getColor(R.color.colorPrimary));
            viewHolderFilter.filter_name.setText(this.prewedding_filterArrayList.get(i).getName());
            viewHolderFilter.filter_name.setTextColor(this.prewedding_mContext.getResources().getColor(R.color.black));
            return;
        }
        Glide.with(this.prewedding_mContext).load(Integer.valueOf(this.prewedding_filterArrayList.get(i).getImgRes())).thumbnail(0.1f).into(viewHolderFilter.filter_section);
        viewHolderFilter.filterContainer.setBorderWidth(0.0f);
        viewHolderFilter.filterContainer.setprewedding_borderColor(this.prewedding_mContext.getResources().getColor(17170445));
        viewHolderFilter.filter_name.setText(this.prewedding_filterArrayList.get(i).getName());
        viewHolderFilter.filter_name.setTextColor(this.prewedding_mContext.getResources().getColor(R.color.black));
        if (shouldShowAd(filterItem.getType()) && !viewedAdPositions.contains(i)&& FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.FILTER_SELECTED_INTER).isOn()) {
            viewHolderFilter.ic_ads.setVisibility(View.VISIBLE);
        } else {
            viewHolderFilter.ic_ads.setVisibility(View.GONE);
        }

    }
    private boolean shouldShowAd(FilterType filterType) {
        return filterType == FilterType.GRAY || filterType == FilterType.SNOW ||
                filterType == FilterType.LUT2 || filterType == FilterType.LUT5;
    }
    public int getItemCount() {
        return this.prewedding_filterArrayList.size();
    }

    public class ViewHolderFilter extends RecyclerView.ViewHolder {
        VideoMaker_RoundRectView filterContainer;
        TextView filter_name;
        ImageView filter_section;
        ImageView ic_ads;

        public ViewHolderFilter(View view) {
            super(view);
            this.filterContainer = (VideoMaker_RoundRectView) view.findViewById(R.id.filterContainer);
            this.filter_section = (ImageView) view.findViewById(R.id.filter_img);
            this.filter_name = (TextView) view.findViewById(R.id.filter_txt);
            ic_ads = view.findViewById(R.id.ic_ads);
            view.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    int position = getAdapterPosition();
                    if (FilterAdapter.this.prewedding_filterArrayList.size() > ViewHolderFilter.this.getAdapterPosition() && ViewHolderFilter.this.getAdapterPosition() >= 0) {
                        FilterItem selectedFilter = prewedding_filterArrayList.get(position);

                        if (prewedding_listener != null) {
                            // Nếu filter thuộc loại có quảng cáo, đánh dấu là đã xem
                            if (shouldShowAd(selectedFilter.getType())) {
                                viewedAdPositions.add(position);
                            }

                            prewedding_listener.onFilterSelected(selectedFilter);
                        }

                        // Cập nhật vị trí đã chọn và thông báo thay đổi giao diện
                        int previousSelected = prewedding_row_selected;
                        prewedding_row_selected = position;

                        if (previousSelected != prewedding_row_selected) {
                            notifyItemChanged(previousSelected);
                        }
                        notifyItemChanged(prewedding_row_selected);
                    }
                }
            });

        }
    }
}
