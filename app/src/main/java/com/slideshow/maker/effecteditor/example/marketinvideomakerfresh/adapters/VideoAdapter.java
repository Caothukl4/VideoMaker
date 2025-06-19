package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity.ChooseVideo_For_Editor_Activity;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity.VideoEditActivity;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.model.FileModel;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Music.MusicList;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Utils;
import com.google.android.exoplayer2.util.MimeTypes;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.SelectVideoImageItemBinding;

import java.io.File;
import java.net.URLConnection;
import java.util.ArrayList;
public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.MyViewHolder> {
    Context context;
    DisplayMetrics displayMetrics = new DisplayMetrics();
    int height;
    ArrayList<FileModel> list;
    Dialog progressDailog;
    int width;

    public VideoAdapter(ChooseVideo_For_Editor_Activity chooseVideo_For_Editor_Activity, ArrayList<FileModel> arrayList, Dialog dialog) {
        this.width = 0;
        this.height = 0;
        this.context = chooseVideo_For_Editor_Activity;
        this.list = arrayList;
        this.progressDailog = dialog;
        chooseVideo_For_Editor_Activity.getWindowManager().getDefaultDisplay().getMetrics(this.displayMetrics);
        int i = (this.displayMetrics.widthPixels / 3) - 10;
        this.width = i;
        this.height = i;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(SelectVideoImageItemBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    @Override
    public void onBindViewHolder(MyViewHolder myViewHolder, int i) {
        int adapterPosition = myViewHolder.getAdapterPosition();
        if (adapterPosition == RecyclerView.NO_POSITION) {
            return; // Tránh lỗi khi vị trí không hợp lệ
        }

        Glide.with(this.context)
                .load(this.list.get(adapterPosition).getPath())
                .apply(new RequestOptions().override(200, 200))
                .disallowHardwareConfig()
                .skipMemoryCache(true)
                .placeholder(R.drawable.ic_attach)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(myViewHolder.binding.itemVideoImage);

        myViewHolder.binding.duration.setText(Utils.formatTimeUnit(this.list.get(adapterPosition).getDuration()));

        myViewHolder.itemView.setOnClickListener(view -> {
            if (!VideoAdapter.this.progressDailog.isShowing()) {
                VideoAdapter.this.progressDailog.show();
            }

            if (VideoAdapter.isVideoFile(VideoAdapter.this.context, VideoAdapter.this.list.get(adapterPosition).getPath())) {
                if (VideoAdapter.this.progressDailog.isShowing()) {
                    VideoAdapter.this.progressDailog.dismiss();
                }
                MusicList.musicFinal.clear();
                Intent intent = new Intent(VideoAdapter.this.context, VideoEditActivity.class);
                intent.putExtra("uri", VideoAdapter.this.list.get(adapterPosition).getPath());
                VideoAdapter.this.context.startActivity(intent);
            } else {
                Toast.makeText(VideoAdapter.this.context, "Video may be corrupted!", Toast.LENGTH_SHORT).show();
            }
        });
    }


    public static boolean isVideoFile(Context context, String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, Uri.fromFile(new File(str)));
            return "yes".equals(mediaMetadataRetriever.extractMetadata(17));
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isVideoFile(String str) {
        try {
            String guessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
            if (guessContentTypeFromName == null) {
                return false;
            }
            if (guessContentTypeFromName.startsWith(MimeTypes.BASE_TYPE_VIDEO)) {
                return true;
            }
            return false;
        } catch (Exception e) {
            Log.d("Exception", "" + e);
            return false;
        }
    }

    @Override
    public int getItemCount() {
        return this.list.size();
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        SelectVideoImageItemBinding binding;

        public MyViewHolder(SelectVideoImageItemBinding selectVideoImageItemBinding) {
            super(selectVideoImageItemBinding.getRoot());
            this.binding = selectVideoImageItemBinding;
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(VideoAdapter.this.width, VideoAdapter.this.height);
            marginLayoutParams.setMargins(10, 5, 10, 5);
            selectVideoImageItemBinding.itemVideo.setLayoutParams(marginLayoutParams);
        }
    }
}
