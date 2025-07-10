package com.slideshow.maker.adaper;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import android.graphics.drawable.Drawable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.slideshow.maker.model.AnimationTemplate;
import com.triple.photo.video.maker.R;

import java.util.List;
import android.os.Handler;
import android.os.Looper;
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

        holder.progressBar.setVisibility(View.VISIBLE);
        holder.gifImageView.setVisibility(View.GONE);
        holder.exampleImageView.setVisibility(View.GONE);

        Handler timeoutHandler = new Handler(Looper.getMainLooper());
        timeoutHandler.postDelayed(() -> {
            if (holder.progressBar.getVisibility() == View.VISIBLE) {
                holder.progressBar.setVisibility(View.GONE);
                holder.exampleImageView.setVisibility(View.VISIBLE);
                holder.gifImageView.setVisibility(View.VISIBLE);
            }
        }, 3000);


        Glide.with(context)
                .load(template.getPreviewImageRes())
                .apply(new RequestOptions()
                        .diskCacheStrategy(DiskCacheStrategy.ALL)
                        .centerCrop()
                )
                .listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                        Log.e("TemplateAdapter", "Preview image load failed", e);
                        holder.progressBar.setVisibility(View.GONE);
                        holder.exampleImageView.setVisibility(View.VISIBLE);
                        return false;
                    }

                    @Override
                    public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                        Log.d("TemplateAdapter", "Preview image loaded");
                        holder.exampleImageView.setVisibility(View.VISIBLE);
                        return false;
                    }
                })
                .into(holder.exampleImageView);
        String framePath = template.getFramePath();
        if (framePath != null && !framePath.isEmpty()) {
            Glide.with(context)
                    .asGif()
                    .load(framePath)
                    .listener(new RequestListener<GifDrawable>() {
                        @Override
                        public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<GifDrawable> target, boolean isFirstResource) {
                            Log.e("TemplateAdapter", "GIF load failed", e);
                            holder.progressBar.setVisibility(View.GONE);
                            // Không hiện gif nếu lỗi, chỉ hiện ảnh preview
                            holder.gifImageView.setVisibility(View.GONE);
                            return false;
                        }

                        @Override
                        public boolean onResourceReady(GifDrawable resource, Object model, Target<GifDrawable> target, DataSource dataSource, boolean isFirstResource) {
                            Log.d("TemplateAdapter", "GIF loaded");
                            holder.progressBar.setVisibility(View.GONE);
                            holder.gifImageView.setVisibility(View.VISIBLE);
                            return false;
                        }
                    })
                    .into(holder.gifImageView);
        } else {
            holder.progressBar.setVisibility(View.GONE);
            holder.gifImageView.setVisibility(View.GONE);
            holder.exampleImageView.setVisibility(View.VISIBLE);
        }

        holder.templateName.setText(template.getName());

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
        ProgressBar progressBar;
        public TemplateViewHolder(@NonNull View itemView) {
            super(itemView);
            gifImageView = itemView.findViewById(R.id.gif_frame);
            exampleImageView = itemView.findViewById(R.id.example_image);
            templateName = itemView.findViewById(R.id.template_name);
            progressBar = itemView.findViewById(R.id.progress_bar);
        }
    }

    public interface OnTemplateClickListener {
        void onTemplateClick(AnimationTemplate template);
    }

    public void updateData(List<AnimationTemplate> newData) {
        this.templates = newData;
        notifyDataSetChanged();
    }

    @Override
    public void onViewRecycled(@NonNull TemplateViewHolder holder) {
        super.onViewRecycled(holder);
        Glide.with(context).clear(holder.gifImageView);
    }
}