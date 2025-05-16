package com.slideshow.maker.adaper;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.ichime.photo.editor.collage.maker.remote_v2.AdConfig;
import com.ichime.photo.editor.collage.maker.remote_v2.FbRemoteConfig_v2;
import com.library.ads.code.admanager.NativeAdManager;
import com.library.ads.code.admanager_v1_9.NativeAdManager_preloadLiveData;
import com.slideshow.maker.model.AnimationTemplate;
import com.slideshow.maker.remotev2.Config_ad;
import com.triple.photo.video.maker.R;

import java.util.List;

import pl.droidsonroids.gif.GifImageView;

public class TemplateAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int VIEW_TYPE_TEMPLATE = 0;
    public static final int VIEW_TYPE_AD = 1;

    private Activity context;
    private List<Object> mixedItems;
    private OnTemplateClickListener listener;

    public TemplateAdapter(Activity context, List<AnimationTemplate> templates, OnTemplateClickListener listener) {
        this.context = context;
        this.listener = listener;
        this.mixedItems = createMixedItemsList(templates);
    }

    private List<Object> createMixedItemsList(List<AnimationTemplate> templates) {
        List<Object> result = new java.util.ArrayList<>();
        int count = 0;
        for (AnimationTemplate item : templates) {
            result.add(item);
            count++;
            if (count % 4 == 0) {
                result.add(new Object()); // Placeholder for ad
            }
        }
        return result;
    }

    @Override
    public int getItemViewType(int position) {
        if (mixedItems.get(position) instanceof AnimationTemplate) {
            return VIEW_TYPE_TEMPLATE;
        } else {
            return VIEW_TYPE_AD;
        }
    }

    @Override
    public int getItemCount() {
        return mixedItems.size();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_TEMPLATE) {
            View view = LayoutInflater.from(context).inflate(R.layout.item_template, parent, false);
            return new TemplateViewHolder(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.item_ads, parent, false);
            return new AdViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof TemplateViewHolder) {
            AnimationTemplate template = (AnimationTemplate) mixedItems.get(position);
            TemplateViewHolder templateHolder = (TemplateViewHolder) holder;

            // Load image preview
            Glide.with(context)
                    .load(template.getPreviewImageRes())
                    .apply(new RequestOptions().diskCacheStrategy(DiskCacheStrategy.ALL).centerCrop())
                    .into(templateHolder.exampleImageView);

            // Load gif
            try {
                Glide.with(context)
                        .asGif()
                        .load(template.getFramePath())
                        .into(templateHolder.gifImageView);
            } catch (Exception e) {
                e.printStackTrace();
            }

            templateHolder.templateName.setText(template.getName());
            templateHolder.itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onTemplateClick(template);
                }
            });
        } else {
            AdViewHolder adHolder = (AdViewHolder) holder;
            loadNativeAd(adHolder.adContainer);
        }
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

    public static class AdViewHolder extends RecyclerView.ViewHolder {
        LinearLayout adContainer;

        public AdViewHolder(@NonNull View itemView) {
            super(itemView);
            adContainer = itemView.findViewById(R.id.ad_container);
        }
    }

    public interface OnTemplateClickListener {
        void onTemplateClick(AnimationTemplate template);
    }

    public void updateData(List<AnimationTemplate> newTemplates) {
        this.mixedItems = createMixedItemsList(newTemplates);
        notifyDataSetChanged();
    }

    private void loadNativeAd(LinearLayout adContainer) {
        Config_ad adConfig = FbRemoteConfig_v2.INSTANCE.find_remoteConfig_ad(AdConfig.HOME_NATIVE2);
        if (adConfig != null && adConfig.isOn()) {
            NativeAdManager.NativeAdProperties props = new NativeAdManager.NativeAdProperties(
                    adConfig.getCtaColor(),
                    adConfig.getBackGroundColor(),
                    adConfig.getTextContentColor(),
                    adConfig.getTextCTAColor()
            );
            NativeAdManager_preloadLiveData.INSTANCE.showPreloadedAd(
                    context,
                    adContainer,
                    NativeAdManager.NativeAdType.MEDIUM_CTA_RIGHT,
                    props,
                    context.getString(R.string.AM_home_native2
            ));
        }
    }
}
