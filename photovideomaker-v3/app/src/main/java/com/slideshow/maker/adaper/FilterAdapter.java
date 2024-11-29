package com.slideshow.maker.adaper;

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

import com.triple.photo.video.maker.R;
import com.slideshow.maker.model.FilterItem;
import com.slideshow.maker.viewsvideo.VideoMaker_RoundRectView;

public class FilterAdapter extends RecyclerView.Adapter<FilterAdapter.ViewHolderFilter> {
    ArrayList<FilterItem> prewedding_filterArrayList;
    FilterAdapterListener prewedding_listener;
    Context prewedding_mContext;
    int prewedding_row_selected = 0;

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
        if (this.prewedding_row_selected == i) {
            Glide.with(this.prewedding_mContext).load(Integer.valueOf(this.prewedding_filterArrayList.get(i).getImgRes())).thumbnail(0.1f).into(viewHolderFilter.filter_section);
            viewHolderFilter.filterContainer.setBorderWidth(this.prewedding_mContext.getResources().getDimension(R.dimen.border_width));
            viewHolderFilter.filterContainer.setprewedding_borderColor(this.prewedding_mContext.getResources().getColor(R.color.selected_border));
            viewHolderFilter.filter_name.setText(this.prewedding_filterArrayList.get(i).getName());
            viewHolderFilter.filter_name.setTextColor(this.prewedding_mContext.getResources().getColor(R.color.color_text_app));
            return;
        }
        Glide.with(this.prewedding_mContext).load(Integer.valueOf(this.prewedding_filterArrayList.get(i).getImgRes())).thumbnail(0.1f).into(viewHolderFilter.filter_section);
        viewHolderFilter.filterContainer.setBorderWidth(0.0f);
        viewHolderFilter.filterContainer.setprewedding_borderColor(this.prewedding_mContext.getResources().getColor(17170445));
        viewHolderFilter.filter_name.setText(this.prewedding_filterArrayList.get(i).getName());
        viewHolderFilter.filter_name.setTextColor(this.prewedding_mContext.getResources().getColor(R.color.colorWhite));
    }

    public int getItemCount() {
        return this.prewedding_filterArrayList.size();
    }

    public class ViewHolderFilter extends RecyclerView.ViewHolder {
        VideoMaker_RoundRectView filterContainer;
        TextView filter_name;
        ImageView filter_section;

        public ViewHolderFilter(View view) {
            super(view);
            this.filterContainer = (VideoMaker_RoundRectView) view.findViewById(R.id.filterContainer);
            this.filter_section = (ImageView) view.findViewById(R.id.filter_img);
            this.filter_name = (TextView) view.findViewById(R.id.filter_txt);
            view.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (FilterAdapter.this.prewedding_filterArrayList.size() > ViewHolderFilter.this.getAdapterPosition() && ViewHolderFilter.this.getAdapterPosition() >= 0) {
                        if (FilterAdapter.this.prewedding_listener != null) {
                            FilterAdapter.this.prewedding_listener.onFilterSelected(FilterAdapter.this.prewedding_filterArrayList.get(ViewHolderFilter.this.getAdapterPosition()));
                        }
                        FilterAdapter.this.prewedding_row_selected = ViewHolderFilter.this.getAdapterPosition();
                        FilterAdapter.this.notifyDataSetChanged();
                    }
                }
            });
        }
    }
}
