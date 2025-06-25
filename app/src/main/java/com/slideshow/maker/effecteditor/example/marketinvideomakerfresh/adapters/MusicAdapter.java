package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegSession;
import com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback;
import com.arthenica.ffmpegkit.LogCallback;
import com.arthenica.ffmpegkit.ReturnCode;
import com.arthenica.ffmpegkit.Statistics;
import com.arthenica.ffmpegkit.StatisticsCallback;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.interfaces.MusicAddListner;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.model.AudioContent;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Utils;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.crystalrangeseekbar.interfaces.OnRangeSeekbarChangeListener;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.crystalrangeseekbar.interfaces.OnRangeSeekbarFinalValueListener;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.ActivityMusicSelectBinding;
import com.triple.photo.video.maker.databinding.MusicListItemBinding;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;


public class MusicAdapter extends RecyclerView.Adapter<MusicAdapter.MyViewHolder> {
    public static MediaPlayer mediaPlayer;
    ActivityMusicSelectBinding activityMusicSelectBinding;
    Context context;
    String convertedAudio;
    public ArrayList<AudioContent.AudioItem> items;
    MusicAddListner musicAddListner;
    Runnable playingRunnable;
    private int startTimeValue = 0;
    private int endTimeValue = 0;
    String audiotPathTobeTrim = "";
    Handler playingHandler = new Handler();

    public MusicAdapter(final Context context, ArrayList<AudioContent.AudioItem> arrayList, final ActivityMusicSelectBinding activityMusicSelectBinding, MusicAddListner musicAddListner) {
        this.items = new ArrayList<>();
        this.context = context;
        this.items = arrayList;
        this.activityMusicSelectBinding = activityMusicSelectBinding;
        this.musicAddListner = musicAddListner;
        this.playingRunnable = new Runnable() { 
            @Override 
            public void run() {
                if (MusicAdapter.mediaPlayer == null) {
                    return;
                }
                if (MusicAdapter.mediaPlayer.getCurrentPosition() < MusicAdapter.this.endTimeValue) {
                    MusicAdapter.this.playingHandler.postDelayed(this, 100);
                    return;
                }
                MusicAdapter.this.playingHandler.removeCallbacks(MusicAdapter.this.playingRunnable);
                MusicAdapter.mediaPlayer.pause();
                MusicAdapter.mediaPlayer.seekTo(MusicAdapter.this.startTimeValue);
                activityMusicSelectBinding.playPauseButton.setImageResource(R.drawable.ic_pause_vide);
            }
        };
        this.activityMusicSelectBinding.playPauseButton.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (MusicAdapter.mediaPlayer == null) {
                    return;
                }
                if (MusicAdapter.mediaPlayer.isPlaying()) {
                    MusicAdapter.mediaPlayer.pause();
                    activityMusicSelectBinding.playPauseButton.setImageResource(R.drawable.play_thumb);
                    MusicAdapter.this.playingHandler.removeCallbacks(MusicAdapter.this.playingRunnable);
                    return;
                }
                MusicAdapter.mediaPlayer.start();
                activityMusicSelectBinding.playPauseButton.setImageResource(R.drawable.ic_pause_vide);
                MusicAdapter.this.playingHandler.postDelayed(MusicAdapter.this.playingRunnable, 100);
            }
        });
        this.activityMusicSelectBinding.rangeSeekbarTrimmer.setOnRangeSeekbarChangeListener(new OnRangeSeekbarChangeListener() { 
            @Override 
            public void valueChanged(Number number, Number number2) {
                MusicAdapter.this.activityMusicSelectBinding.selectedDuration.setText(Utils.formatTimeUnit((long) (MusicAdapter.this.endTimeValue - MusicAdapter.this.startTimeValue)));
                MusicAdapter.this.startTimeValue = number.intValue();
                MusicAdapter.this.endTimeValue = number2.intValue();
                MusicAdapter.this.activityMusicSelectBinding.startTrim.setText(Utils.formatTimeUnit((long) MusicAdapter.this.startTimeValue));
                MusicAdapter.this.activityMusicSelectBinding.endTrim.setText(Utils.formatTimeUnit((long) MusicAdapter.this.endTimeValue));
                MusicAdapter.this.activityMusicSelectBinding.selectedDuration.setText(Utils.formatTimeUnit((long) (MusicAdapter.this.endTimeValue - MusicAdapter.this.startTimeValue)));
            }
        });
        this.activityMusicSelectBinding.rangeSeekbarTrimmer.setOnRangeSeekbarFinalValueListener(new OnRangeSeekbarFinalValueListener() { 
            @Override 
            public void finalValue(Number number, Number number2) {
                MusicAdapter.this.startTimeValue = number.intValue();
                MusicAdapter.this.endTimeValue = number2.intValue();
                MusicAdapter.this.activityMusicSelectBinding.startTrim.setText(Utils.formatTimeUnit((long) MusicAdapter.this.startTimeValue));
                MusicAdapter.this.activityMusicSelectBinding.endTrim.setText(Utils.formatTimeUnit((long) MusicAdapter.this.endTimeValue));
                MusicAdapter.this.activityMusicSelectBinding.selectedDuration.setText(Utils.formatTimeUnit((long) (MusicAdapter.this.endTimeValue - MusicAdapter.this.startTimeValue)));
                Log.d("Log_to_TestValues", "Start_" + MusicAdapter.this.startTimeValue + "__End_" + MusicAdapter.this.endTimeValue);
                if (MusicAdapter.mediaPlayer != null) {
                    MusicAdapter.mediaPlayer.seekTo(MusicAdapter.this.startTimeValue);
                }
            }
        });
        this.activityMusicSelectBinding.closeMusicPanel.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                activityMusicSelectBinding.playPauseButton.setImageResource(R.drawable.play_thumb);
                MusicAdapter.this.playingHandler.removeCallbacks(MusicAdapter.this.playingRunnable);
                MusicAdapter.this.activityMusicSelectBinding.musicTrimLayout.setVisibility(View.GONE);
                MusicAdapter.mediaPlayer.stop();
                MusicAdapter.mediaPlayer.release();
            }
        });
        this.activityMusicSelectBinding.addMusic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("MusicAdd", "User clicked addMusic button");

                MusicAdapter.this.playingHandler.removeCallbacks(MusicAdapter.this.playingRunnable);

                if (MusicAdapter.mediaPlayer != null) {
                    Log.d("MusicAdd", "Releasing media player");
                    MusicAdapter.mediaPlayer.pause();
                    MusicAdapter.mediaPlayer.release();
                    MusicAdapter.mediaPlayer = null;
                }

                StringBuilder sb = new StringBuilder();
                sb.append(context.getFilesDir().getAbsolutePath());
                sb.append("/musicReources/");
                String folderPath = sb.toString();
                new File(folderPath).mkdirs();
                Log.d("MusicAdd", "Output folder: " + folderPath);

                MusicAdapter musicAdapter = MusicAdapter.this;
                musicAdapter.convertedAudio = folderPath + System.currentTimeMillis() + ".mp3";
                Log.d("MusicAdd", "Output file: " + musicAdapter.convertedAudio);

                String[] strArr = {
                        "-ss", "" + Utils.ffmpegTimeFormat((long) MusicAdapter.this.startTimeValue),
                        "-i", MusicAdapter.this.audiotPathTobeTrim,
                        "-to", "" + Utils.ffmpegTimeFormat((long) MusicAdapter.this.endTimeValue),
                        "-async", "1",
                        "-c:a", "copy",
                        MusicAdapter.this.convertedAudio
                };
                Log.d("MusicAdd", "FFmpeg command: " + Arrays.toString(strArr));

                MusicAdapter.this.activityMusicSelectBinding.musicTrimLayout.setVisibility(View.GONE);
                MusicAdapter.this.ExecuteFFmpeg(strArr);

                Log.d("MusicAdd", "Started executing FFmpeg");
            }
        });
        notifyDataSetChanged();
    }

    void ExecuteFFmpeg(String[] strArr) {
        FFmpegKit.executeAsync(TextUtils.join(" ", strArr), new FFmpegSessionCompleteCallback() {
            @Override 
            public void apply(FFmpegSession session) {
                session.getState();
                ReturnCode returnCode = session.getReturnCode();
                if (ReturnCode.isSuccess(returnCode)) {
                    Log.e("TAG", "apply isSuccess: "+ musicAddListner);
                    Log.e("TAG", "apply convertedAudio: "+convertedAudio);
                    Log.e("TAG", "apply getUriForFile: "+ FileProvider.getUriForFile(MusicAdapter.this.context, MusicAdapter.this.context.getPackageName()+".fileprovider", new File(convertedAudio)));
                    MusicAdapter.this.musicAddListner.musicAdd(FileProvider.getUriForFile(MusicAdapter.this.context, MusicAdapter.this.context.getPackageName()+".fileprovider", new File(convertedAudio)), convertedAudio);
                    return;
                }
                ReturnCode.isCancel(returnCode);
            }
        }, new LogCallback() { 
            @Override 
            public void apply(com.arthenica.ffmpegkit.Log log) {
                Log.e("TAG", "apply log: "+ log);
            }
        }, new StatisticsCallback() { 
            @Override 
            public void apply(Statistics statistics) {
                Log.e("TAG", "apply statistics: "+ statistics);
            }
        });
    }

    @Override 
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(MusicListItemBinding.inflate(LayoutInflater.from(this.context), viewGroup, false));
    }

    @Override
    public void onBindViewHolder(MyViewHolder myViewHolder, int i) {
        int adapterPosition = myViewHolder.getAdapterPosition();
        if (adapterPosition == RecyclerView.NO_POSITION) {
            return; // Tránh lỗi khi ViewHolder không hợp lệ
        }

        final File file = new File(this.items.get(adapterPosition).path);
        myViewHolder.binding.titleText.setText(this.items.get(adapterPosition).title);
        myViewHolder.binding.timeSize.setText(Utils.getDurationInFormat(file) + "");

        myViewHolder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MusicAdapter.this.activityMusicSelectBinding.musicTrimLayout.setVisibility(View.VISIBLE);
                MusicAdapter.this.startTimeValue = 0;
                MusicAdapter.this.endTimeValue = (int) Utils.getDuration(file);

                MusicAdapter.this.activityMusicSelectBinding.rangeSeekbarTrimmer
                        .setDataType(2)
                        .setMinValue(0.0f)
                        .setMaxValue((float) Utils.getDuration(file))
                        .setGap(5000.0f)
                        .setMinStartValue(5000.0f)
                        .setMaxStartValue((float) Utils.getDuration(file))
                        .apply();

                MusicAdapter.this.activityMusicSelectBinding.endTrim.setText(Utils.getDurationInFormat(file));

                if (MusicAdapter.mediaPlayer != null) {
                    MusicAdapter.mediaPlayer.release();
                    MusicAdapter.mediaPlayer = null;
                }

                MusicAdapter.this.activityMusicSelectBinding.playPauseButton.setImageResource(R.drawable.play_thumb);
                MusicAdapter.this.playingHandler.removeCallbacks(MusicAdapter.this.playingRunnable);
                MusicAdapter.this.activityMusicSelectBinding.titleMusicPanel.setText(MusicAdapter.this.items.get(adapterPosition).title);

                try {
                    MusicAdapter.mediaPlayer = new MediaPlayer();
                    MusicAdapter.mediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);

                    MusicAdapter.this.audiotPathTobeTrim = MusicAdapter.this.items.get(adapterPosition).path;
                    MusicAdapter.mediaPlayer.setDataSource(MusicAdapter.this.context, MusicAdapter.this.items.get(adapterPosition).uri);
                    MusicAdapter.mediaPlayer.prepareAsync();
                    MusicAdapter.mediaPlayer.setOnPreparedListener(mp -> mp.pause());

                } catch (IOException e) {
                    e.printStackTrace();
                    Toast.makeText(MusicAdapter.this.context, "Error loading audio", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }


    @Override 
    public int getItemCount() {
        return this.items.size();
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        MusicListItemBinding binding;

        public MyViewHolder(MusicListItemBinding musicListItemBinding) {
            super(musicListItemBinding.getRoot());
            this.binding = musicListItemBinding;
        }
    }
}
