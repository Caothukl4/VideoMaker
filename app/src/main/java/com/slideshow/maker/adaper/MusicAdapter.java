package com.slideshow.maker.adaper;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.slideshow.maker.model.MusicType;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.triple.photo.video.maker.R;
import com.slideshow.maker.viewsvideo.VideoMaker_SquareImageView;

public class MusicAdapter extends RecyclerView.Adapter<MusicAdapter.ViewholderMusic> {
    MusicAdapterListener prewedding_listener;
    Context prewedding_mContext;
    ArrayList<MusicType> prewedding_musicTypeArrayList;
    ArrayList<MusicType> prewedding_musicTypeAllArrayList;
    int prewedding_row_selected = -1;

    public interface MusicAdapterListener {
        void onMusicSelected(String name, String url);
    }

    public void updateData(int pos) {
        ArrayList<MusicType> newMusicList = new ArrayList<MusicType>();
// Lọc các phần tử có type là "TRENDING"
        switch (pos){
            case 1:
                newMusicList = prewedding_musicTypeAllArrayList.stream()
                        .filter(item -> item.getType().equalsIgnoreCase("TRENDING")).collect(Collectors.toCollection(ArrayList::new)); // Thu thập kết quả vào một danh sách mới
                break;
            case 2:
                newMusicList = prewedding_musicTypeAllArrayList.stream()
                        .filter(item -> item.getType().equalsIgnoreCase("LOVE")).collect(Collectors.toCollection(ArrayList::new)); // Thu thập kết quả vào một danh sách mới
                break;
            case 3:
                newMusicList = prewedding_musicTypeAllArrayList.stream()
                        .filter(item -> item.getType().equalsIgnoreCase("BIRTHDAY")).collect(Collectors.toCollection(ArrayList::new)); // Thu thập kết quả vào một danh sách mới
                break;
            case 4:
                newMusicList = prewedding_musicTypeAllArrayList.stream()
                        .filter(item -> item.getType().equalsIgnoreCase("NEWYEAR")).collect(Collectors.toCollection(ArrayList::new)); // Thu thập kết quả vào một danh sách mới
                break;
            case 5:
                newMusicList = prewedding_musicTypeAllArrayList.stream()
                        .filter(item -> item.getType().equalsIgnoreCase("CHILLS")).collect(Collectors.toCollection(ArrayList::new)); // Thu thập kết quả vào một danh sách mới
                break;
            case 6:
                newMusicList = prewedding_musicTypeAllArrayList.stream()
                        .filter(item -> item.getType().equalsIgnoreCase("CEREMONY")).collect(Collectors.toCollection(ArrayList::new)); // Thu thập kết quả vào một danh sách mới
                break;
            default:newMusicList = this.prewedding_musicTypeAllArrayList;
        }

        this.prewedding_musicTypeArrayList.clear();
        this.prewedding_musicTypeArrayList.addAll(newMusicList);
        this.prewedding_row_selected = -1;

        notifyDataSetChanged(); // Cập nhật lại giao diện.
    }
    public MusicAdapter(ArrayList<MusicType> arrayList, Context context, MusicAdapterListener musicAdapterListener) {
        this.prewedding_musicTypeArrayList = arrayList;
        this.prewedding_musicTypeAllArrayList = new ArrayList<>(arrayList);;
        this.prewedding_mContext = context;
        this.prewedding_listener = musicAdapterListener;
        this.prewedding_row_selected = 0;
    }

    public ViewholderMusic onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewholderMusic(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_music, viewGroup, false));
    }

    public void onBindViewHolder(ViewholderMusic viewholderMusic, int i) {
        if (this.prewedding_row_selected == i) {
            viewholderMusic.prewedding_nameMusic.setText(this.prewedding_musicTypeArrayList.get(i).getNameMusic());
            viewholderMusic.prewdding_item_music.setBackgroundResource(R.drawable.selected_music);
            viewholderMusic.prewedding_ic_music.setImageResource(R.drawable.ic_music);
            viewholderMusic.prewedding_nameMusic.setTextColor(Color.parseColor("#CECDCD"));
            viewholderMusic.prewedding_ic_playbtn.setImageResource(R.drawable.ic_playbtn_selected);
            //Glide.with(this.prewedding_mContext).load(Integer.valueOf(this.prewedding_musicTypeArrayList.get(i).getImgMusic())).apply((BaseRequestOptions<?>) new RequestOptions().centerCrop()).into((ImageView) viewholderMusic.prewedding_imgMusic);
            //viewholderMusic.prewedding_imgUnChecked.setImageResource(R.drawable.vb_ic_music_check_shape);
            return;
        }

        if(this.prewedding_musicTypeArrayList.get(i).getNameMusic().equalsIgnoreCase("NONE")){
            viewholderMusic.prewedding_nameMusic.setText(this.prewedding_musicTypeArrayList.get(i).getNameMusic());
            viewholderMusic.prewedding_nameMusic.setTextColor(Color.BLACK);
            viewholderMusic.prewdding_item_music.setBackgroundResource(R.drawable.unselected_music);
            viewholderMusic.prewedding_ic_music.setImageResource(R.drawable.noneicon);
            viewholderMusic.prewedding_ic_playbtn.setImageResource(R.drawable.ic_playbtn_unselected);
            return;
        }

        viewholderMusic.prewedding_nameMusic.setText(this.prewedding_musicTypeArrayList.get(i).getNameMusic());
        viewholderMusic.prewedding_nameMusic.setTextColor(Color.BLACK);
        viewholderMusic.prewdding_item_music.setBackgroundResource(R.drawable.unselected_music);
        viewholderMusic.prewedding_ic_music.setImageResource(R.drawable.ic_unselected_music);
        viewholderMusic.prewedding_ic_playbtn.setImageResource(R.drawable.ic_playbtn_unselected);
        //Glide.with(this.prewedding_mContext).load(Integer.valueOf(this.prewedding_musicTypeArrayList.get(i).getImgMusic())).apply((BaseRequestOptions<?>) new RequestOptions().centerCrop()).into((ImageView) viewholderMusic.prewedding_imgMusic);
        //viewholderMusic.prewedding_imgUnChecked.setImageResource(R.drawable.vb_ic_music_uncheck_shape);
    }

    public int getItemCount() {
        return this.prewedding_musicTypeArrayList.size();
    }

    public class ViewholderMusic extends RecyclerView.ViewHolder {
        VideoMaker_SquareImageView prewedding_imgMusic;
        VideoMaker_SquareImageView prewedding_imgUnChecked;
        ImageView prewedding_ic_music;
        TextView prewedding_nameMusic;
        FrameLayout prewdding_item_music;
        ImageView prewedding_ic_playbtn;

        public ViewholderMusic(View view) {
            super(view);
            //this.prewedding_imgMusic = (VideoMaker_SquareImageView) view.findViewById(R.id.imgMusic);
            //this.prewedding_imgUnChecked = (VideoMaker_SquareImageView) view.findViewById(R.id.imgUnChecked);
            this.prewedding_nameMusic = (TextView) view.findViewById(R.id.nameMusic);
            this.prewdding_item_music = (FrameLayout) view.findViewById(R.id.item_music);
            this.prewedding_ic_music = (ImageView) view.findViewById(R.id.ic_music);
            this.prewedding_ic_playbtn = (ImageView) view.findViewById(R.id.music_playbtn);
            view.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    int position = ViewholderMusic.this.getAdapterPosition();
                    MusicType selected = prewedding_musicTypeArrayList.get(position);
                    if (MusicAdapter.this.prewedding_listener != null) {
                        MusicAdapter.this.prewedding_listener.onMusicSelected(
                                selected.getNameMusic(),
                                selected.getUrl()
                        );
                    }
                    MusicAdapter.this.prewedding_row_selected = position;
                    MusicAdapter.this.notifyDataSetChanged();
                }
            });

        }
    }

    public void setRowSelected(int i) {
        this.prewedding_row_selected = i;
    }
}
