package com.slideshow.maker.features.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.maker.model.AppFeatureModel;
import com.triple.photo.video.maker.R;

import java.util.List;

public class AppFeatureAdapter extends RecyclerView.Adapter<AppFeatureAdapter.FeatureViewHolder> {


    Context context;
    List<AppFeatureModel> appFeatureModelList;
    OnItemClickListener onItemClickListener;
    public interface OnItemClickListener {
        void onItemClick();
    }

    public AppFeatureAdapter(Context context, List<AppFeatureModel> appFeatureModelList, OnItemClickListener onItemClickListener) {
        this.context = context;
        this.appFeatureModelList = appFeatureModelList;
        this.onItemClickListener = onItemClickListener;
    }

    @NonNull
    @Override
    public FeatureViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_app_feature, parent, false);
        return new FeatureViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeatureViewHolder holder, int position) {
        holder.featureIcon.setImageResource(appFeatureModelList.get(position).getImageResource());
        holder.featureName.setText(appFeatureModelList.get(position).getName());
    }

    @Override
    public int getItemCount() {
        if (appFeatureModelList != null) {
            return appFeatureModelList.size();
        }
        return 0;
    }

    public class FeatureViewHolder extends RecyclerView.ViewHolder {

        ImageView featureIcon;
        TextView featureName;

        public FeatureViewHolder(View itemView) {
            super(itemView);
            featureIcon = itemView.findViewById(R.id.featureIcon);
            featureName = itemView.findViewById(R.id.featureName);
            featureIcon.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AppFeatureAdapter.this.onItemClickListener.onItemClick();
                }
            });
        }
    }
}
