package com.slideshow.maker.adaper;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.slideshow.maker.model.AnimationTemplate;
import com.triple.photo.video.maker.R;

import java.util.List;

import pl.droidsonroids.gif.GifImageView;

public class TemplateAdapter extends RecyclerView.Adapter<TemplateAdapter.TemplateViewHolder> {

    private Context context;
    private List<AnimationTemplate> templates;
    private OnTemplateClickListener listener;

    public TemplateAdapter(Context context, List<AnimationTemplate> templates, OnTemplateClickListener listener) {
        this.context = context;
        this.templates = templates;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TemplateViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_template, parent, false);
        return new TemplateViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TemplateViewHolder holder, int position) {
        AnimationTemplate template = templates.get(position);

//        // Điều chỉnh chiều cao dựa trên tỷ lệ (nếu có)
//        if (template.getAspectRatio() > 0) {
//            ViewGroup.LayoutParams params = holder.itemView.getLayoutParams();
//            if (params instanceof StaggeredGridLayoutManager.LayoutParams) {
//                // Tính toán chiều cao dựa trên chiều rộng và tỷ lệ
//                int screenWidth = context.getResources().getDisplayMetrics().widthPixels;
//                int itemWidth = screenWidth / 2 - 16; // 2 cột với padding 8dp mỗi bên
//                int itemHeight = (int) (itemWidth * template.getAspectRatio());
//
//                params.height = itemHeight;
//                holder.itemView.setLayoutParams(params);
//            }
//        }

        // Load preview image from resource ID
        Glide.with(context)
                .load(template.getPreviewImageRes())
                .apply(new RequestOptions()
                        .diskCacheStrategy(DiskCacheStrategy.ALL)
                        .centerCrop())
                .into(holder.exampleImageView);

        // Load GIF frame
        try {
            Glide.with(context)
                    .asGif()
                    .load(template.getFramePath())
                    .into(holder.gifImageView);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Set template name
        holder.templateName.setText(template.getName());

        // Click listener
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTemplateClick(template);
            }
        });
    }

    @Override
    public int getItemCount() {
        return templates.size();
    }

    public static class TemplateViewHolder extends RecyclerView.ViewHolder {
        GifImageView gifImageView;
        ImageView exampleImageView;
        TextView templateName;

        public TemplateViewHolder(@NonNull View itemView) {
            super(itemView);
            gifImageView = itemView.findViewById(R.id.gif_frame);
            exampleImageView = itemView.findViewById(R.id.example_image);
            templateName = itemView.findViewById(R.id.template_name);
        }
    }

    public interface OnTemplateClickListener {
        void onTemplateClick(AnimationTemplate template);
    }

    // Nếu bạn cần cập nhật danh sách template
    public void updateData(List<AnimationTemplate> newData) {
        this.templates = newData;
        notifyDataSetChanged();
    }

}