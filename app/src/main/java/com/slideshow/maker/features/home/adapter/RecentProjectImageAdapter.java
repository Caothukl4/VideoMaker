package com.slideshow.maker.features.home.adapter;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.maker.model.VideoModel;
import com.triple.photo.video.maker.R;

import java.util.List;

public class RecentProjectImageAdapter extends RecyclerView.Adapter<RecentProjectImageAdapter.ProjectViewHolder> {

    private Context context;
    private List<VideoModel> projectImageList;
    private OnItemClickListener onItemClickListener;


    public interface OnItemClickListener {
        void onItemClick(VideoModel videoModel);
    }

    public RecentProjectImageAdapter(Context context, List<VideoModel> projectImageList, OnItemClickListener onItemClickListener) {
        this.context = context;
        this.projectImageList = projectImageList;
        this.onItemClickListener = onItemClickListener;
    }

    public void setData(List<VideoModel> projectImageList){
        this.projectImageList = projectImageList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recent_project_img, parent, false);
        return new ProjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProjectViewHolder holder, int position) {
        holder.projectImage.setImageURI(Uri.parse(projectImageList.get(position).getPathImage()));
    }

    @Override
    public int getItemCount() {
        if(projectImageList != null) {
            return projectImageList.size();
        }
        return 0;
    }

    public class ProjectViewHolder extends RecyclerView.ViewHolder {
        ImageView projectImage;
        public ProjectViewHolder(View itemView) {
            super(itemView);
            projectImage = itemView.findViewById(R.id.projectImage);
            projectImage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onItemClickListener.onItemClick(projectImageList.get(getAdapterPosition()));
                }
            });
        }
    }
}
