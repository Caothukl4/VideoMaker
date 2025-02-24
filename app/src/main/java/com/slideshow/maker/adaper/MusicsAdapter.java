package com.slideshow.maker.adaper;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.triple.photo.video.maker.R;
import com.slideshow.maker.model.MusicFile;
import java.io.IOException;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;


public class MusicsAdapter extends RecyclerView.Adapter<MusicsAdapter.MusicViewHolder> {
    private Context context;
    private List<MusicFile> musicList;
    private MediaPlayer mediaPlayer;
    private int currentPlayingPosition = -1;
    private MusicAdapterListener listener;

    public interface MusicAdapterListener {
        void onMusicSelected(String name, String path);
    }

    public MusicsAdapter(Context context, List<MusicFile> musicList, MusicAdapterListener listener) {
        this.context = context;
        this.musicList = musicList;
        this.listener = listener;
        this.mediaPlayer = new MediaPlayer();
    }

    @NonNull
    @Override
    public MusicViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_music, parent, false);
        return new MusicViewHolder(view, this);
    }

    @Override
    public void onBindViewHolder(@NonNull MusicViewHolder holder, int position) {
        MusicFile musicFile = musicList.get(position);
        holder.bind(musicFile, position);
    }

    @Override
    public int getItemCount() {
        return musicList.size();
    }

    public static class MusicViewHolder extends RecyclerView.ViewHolder {
        TextView txtMusicName;
        CircleImageView btnPlay;
        private MusicsAdapter adapter;

        public MusicViewHolder(@NonNull View itemView, MusicsAdapter adapter) {
            super(itemView);
            this.adapter = adapter;
            txtMusicName = itemView.findViewById(R.id.nameMusic);
            btnPlay = itemView.findViewById(R.id.music_playbtn);

            itemView.setOnClickListener(v -> {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition == RecyclerView.NO_POSITION) return;

                MusicFile musicFile = adapter.musicList.get(adapterPosition);

                if (adapterPosition == adapter.currentPlayingPosition) {
                    adapter.stopMusic();
                    adapter.currentPlayingPosition = -1;
                } else {
                    if (adapter.currentPlayingPosition != -1) {
                        adapter.notifyItemChanged(adapter.currentPlayingPosition);
                    }
                    adapter.playMusic(musicFile.getFilePath(), adapterPosition);
                    adapter.currentPlayingPosition = adapterPosition;
                }
                adapter.notifyItemChanged(adapterPosition);

                if (adapter.listener != null) {
                    adapter.listener.onMusicSelected(musicFile.getFileName(), musicFile.getFilePath());
                }
            });
        }

        public void bind(MusicFile musicFile, int position) {
            txtMusicName.setText(musicFile.getFileName());
            Drawable backgroundPlay = ContextCompat.getDrawable(adapter.context,
                    position == adapter.currentPlayingPosition ? R.drawable.ic_pause_ms : R.drawable.ic_play_ms);
            btnPlay.setBackground(backgroundPlay);
            Drawable background = ContextCompat.getDrawable(adapter.context,
                    position == adapter.currentPlayingPosition ? R.drawable.bg_unselect_itemmusic : R.drawable.bg_select_itemmusic);
            itemView.setBackground(background);
        }
    }

    private void playMusic(String filePath, int position) {
        stopMusic();
        try {
            mediaPlayer.reset();
            Uri musicUri = Uri.parse(filePath);
            mediaPlayer.setDataSource(context, musicUri);
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnPreparedListener(mp -> mp.start());
            currentPlayingPosition = position;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void stopMusic() {
        if (mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
            mediaPlayer.reset();
        }
    }

    public void releaseMediaPlayer() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
