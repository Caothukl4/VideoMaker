package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.FilterTypesName;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.uicode.ChangeFilterOnClick;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.uicode.FilterButtonCallback;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity.VideoEditActivity;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.FilterButtonBinding;

public class FilterAdapter extends RecyclerView.Adapter<FilterAdapter.MyViewHolder> {
    Context context;
    DisplayMetrics displayMetrics = new DisplayMetrics();
    FilterButtonCallback filterButtonCallback;
    int height;
    String[] names;
    int width;

    public FilterAdapter(VideoEditActivity editorActivity, String[] strArr, FilterButtonCallback filterButtonCallback) {
        this.context = editorActivity;
        this.names = strArr;
        this.filterButtonCallback = filterButtonCallback;
        editorActivity.getWindowManager().getDefaultDisplay().getMetrics(this.displayMetrics);
        int i = (this.displayMetrics.widthPixels / 6) - 4;
        this.width = i;
        this.height = i;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new MyViewHolder(FilterButtonBinding.inflate(LayoutInflater.from(this.context), viewGroup, false));
    }

    @Override
    public void onBindViewHolder(MyViewHolder myViewHolder, int position) {
        int adapterPosition = myViewHolder.getAdapterPosition();
        if (adapterPosition == RecyclerView.NO_POSITION) {
            return; // Tránh lỗi khi vị trí không hợp lệ
        }

        // Cập nhật văn bản
        myViewHolder.binding.filterText.setText(this.names[adapterPosition]);

        // Hiển thị/quảng cáo xen kẽ
        myViewHolder.binding.filterImageAds.setVisibility((adapterPosition + 1) % 2 == 0 ? View.VISIBLE : View.GONE);

        // Cập nhật trạng thái lựa chọn
        boolean isSelected = (VideoEditActivity.filterType == adapterPosition);
        myViewHolder.binding.filterImageSelectedLayout.setBackgroundResource(
                isSelected ? R.drawable.selection_effect_item_press : R.drawable.selection_effect_item_unpress
        );
        myViewHolder.binding.filterImageSelectedLayout.setVisibility(isSelected ? View.VISIBLE : View.GONE);

        // Cập nhật ảnh filter
        myViewHolder.binding.filterImage.setImageResource(FilterTypesName.getFilterIcons()[adapterPosition]);

        // Xử lý sự kiện click
        myViewHolder.binding.toolcont1.setOnClickListener(view -> {
            if (VideoEditActivity.filterType != adapterPosition) {
                VideoEditActivity.filterType = adapterPosition;
                notifyItemChanged(VideoEditActivity.previousFilterType); // Cập nhật filter cũ
                notifyItemChanged(adapterPosition); // Cập nhật filter mới
                VideoEditActivity.previousFilterType = adapterPosition; // Lưu vị trí filter trước đó
                new ChangeFilterOnClick(FilterAdapter.this.filterButtonCallback, adapterPosition).onClick(view);
            }
        });
    }



    @Override
    public int getItemCount() {
        return this.names.length;
    }

    public void updateUI() {
        FilterAdapter.this.notifyDataSetChanged();
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        FilterButtonBinding binding;

        public MyViewHolder(FilterButtonBinding filterButtonBinding) {
            super(filterButtonBinding.getRoot());
            this.binding = filterButtonBinding;
//            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(FilterAdpter.this.width, FilterAdpter.this.height);
//            marginLayoutParams.setMargins(4, 2, 4, 2);
//            filterButtonBinding.toolcont1.setLayoutParams(marginLayoutParams);
        }
    }
}
