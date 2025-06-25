package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegSession;
import com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback;
import com.arthenica.ffmpegkit.LogCallback;
import com.arthenica.ffmpegkit.ReturnCode;
import com.arthenica.ffmpegkit.Statistics;
import com.arthenica.ffmpegkit.StatisticsCallback;
//import com.slideshow.maker.AdHelper;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.adapters.MusicAdapter;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.interfaces.MusicAddListner;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.model.AudioContent;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.RealPathUtil;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Utils;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.ActivityMusicSelectBinding;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;


public class MusicSelectActivity extends AppCompatActivity {
    ActivityMusicSelectBinding binding;
    String convertedAudio;
    Handler playingHandler;
    Runnable playingRunnable;
    Dialog progressDailog;
    public int MUSIC_PICK_REQUEST = 201;
    String audiotPathTobeTrim = "";
    private int startTimeValue = 0;
    private int endTimeValue = 0;
    private MusicAdapter musicAdapter;
    public static void blackIconStatusBar(Activity activity, int i) {
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().clearFlags(67108864);
        activity.getWindow().getDecorView().setSystemUiVisibility(4);
        activity.getWindow().getDecorView().setSystemUiVisibility(8192);
        activity.getWindow().setStatusBarColor(ContextCompat.getColor(activity, i));
    }

    @Override
    public void onBackPressed() {
        if (MusicAdapter.mediaPlayer != null) {
            MusicAdapter.mediaPlayer.pause();
            MusicAdapter.mediaPlayer.release();
            MusicAdapter.mediaPlayer = null;
        }
        if (this.binding.musicTrimLayout.getVisibility() == View.VISIBLE) {
            this.binding.musicTrimLayout.setVisibility(View.GONE);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityMusicSelectBinding inflate = ActivityMusicSelectBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());

//        AdAdmob adAdmob = new AdAdmob( this);
//        adAdmob.FullscreenAd(this);


        blackIconStatusBar(this, R.color.white);
        setSupportActionBar(this.binding.toolbar);
        Dialog dialog = new Dialog(this);
        this.progressDailog = dialog;
        dialog.setContentView(R.layout.progress_music_loading);
        AudioContent audioContent = new AudioContent();
        audioContent.copyMusicFromAssets(this);
        audioContent.loadMusicList(this);
         musicAdapter = new MusicAdapter(this, audioContent.items, this.binding, new MusicAddListner() {
            @Override
            public void musicAdd(Uri uri, String str) {
                Log.e("TestFileLogCheckFFMPEG", "CheckURI -->" + uri);
                Log.e("TestFileLogCheckFFMPEG", "CheckPATH -->" + str);
                Intent intent = new Intent();
                intent.setData(uri);
                intent.putExtra("musicpath", str);
                MusicSelectActivity.this.setResult(-1, intent);
                MusicSelectActivity.this.finish();
            }
        });
        this.binding.musicListRv.setLayoutManager(new LinearLayoutManager(this));
        this.binding.musicListRv.setAdapter(musicAdapter);
        this.playingHandler = new Handler();
        this.playingRunnable = new Runnable() {
            @Override
            public void run() {
                if (MusicAdapter.mediaPlayer == null) {
                    return;
                }
                if (MusicAdapter.mediaPlayer.getCurrentPosition() < MusicSelectActivity.this.endTimeValue) {
                    MusicSelectActivity.this.playingHandler.postDelayed(this, 100);
                    return;
                }
                MusicSelectActivity.this.playingHandler.removeCallbacks(MusicSelectActivity.this.playingRunnable);
                MusicAdapter.mediaPlayer.pause();
                MusicAdapter.mediaPlayer.seekTo(MusicSelectActivity.this.startTimeValue);
                MusicSelectActivity.this.binding.playPauseButton.setImageResource(R.drawable.play_thumb);
            }
        };
        this.binding.toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MusicSelectActivity.this.onBackPressed();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_choose_video, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_gallery) {
            return super.onOptionsItemSelected(menuItem);
        }
        chooseAudio();
        return true;
    }

    private void chooseAudio() {
//        AdHelper.fullScreenContentShowed = true;
        Intent intent = new Intent();
        intent.setType("audio/*");
        intent.setAction("android.intent.action.GET_CONTENT");
        startActivityForResult(Intent.createChooser(intent, "Select Music"), this.MUSIC_PICK_REQUEST);
    }

    @Override
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
//        AdHelper.disableWithDelay();
        if (i2 == -1 && i == this.MUSIC_PICK_REQUEST) {
            try {
                File file = new File(RealPathUtil.getRealPath(this, intent.getData()));
                Log.d("CheckTimeLog", "" + Utils.getDuration(file));
                if (Utils.getDuration(file) <= 5000) {
                    Toast.makeText(this, "something went wrong", Toast.LENGTH_SHORT).show();
                    return;
                }
                this.binding.musicTrimLayout.setVisibility(View.VISIBLE);
                this.startTimeValue = 0;
                this.endTimeValue = (int) Utils.getDuration(file);
                this.binding.rangeSeekbarTrimmer.setDataType(2).apply();
                this.binding.rangeSeekbarTrimmer.setMinValue(0.0f).apply();
                this.binding.rangeSeekbarTrimmer.setMaxValue((float) Utils.getDuration(file)).apply();
                this.binding.rangeSeekbarTrimmer.setGap(5000.0f).apply();
                this.binding.rangeSeekbarTrimmer.setMinStartValue(5000.0f).apply();
                this.binding.rangeSeekbarTrimmer.setMaxStartValue((float) Utils.getDuration(file)).apply();
                this.binding.endTrim.setText(Utils.getDurationInFormat(file));
                if (MusicAdapter.mediaPlayer != null) {
                    MusicAdapter.mediaPlayer.release();
                }
                this.binding.playPauseButton.setImageResource(R.drawable.play_thumb);
                this.playingHandler.removeCallbacks(this.playingRunnable);
                this.binding.titleMusicPanel.setText(file.getName());
                try {
                    MusicAdapter.mediaPlayer = new MediaPlayer();
                    MusicAdapter.mediaPlayer.setAudioStreamType(3);
                    this.audiotPathTobeTrim = RealPathUtil.getRealPath(this, intent.getData());
                    Log.d("MusicDebug", "Selected music real path: " + this.audiotPathTobeTrim);  // <-- LOG THÊM Ở ĐÂY
                    MusicAdapter.mediaPlayer.setDataSource(this, intent.getData());
                } catch (IOException unused) {
                }
                MusicAdapter.mediaPlayer.prepareAsync();
                if (MusicAdapter.mediaPlayer != null) {
                    MusicAdapter.mediaPlayer.pause();
                }
                this.binding.addMusic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        MusicSelectActivity.this.playingHandler.removeCallbacks(MusicSelectActivity.this.playingRunnable);
                        if (MusicAdapter.mediaPlayer != null) {
                            MusicAdapter.mediaPlayer.pause();
                            MusicAdapter.mediaPlayer.release();
                            MusicAdapter.mediaPlayer = null;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(MusicSelectActivity.this.getFilesDir().getAbsolutePath());
                        sb.append("/musicReources/");
                        new File(sb.toString()).mkdirs();
                        MusicSelectActivity musicSelectActivity = MusicSelectActivity.this;
                        musicSelectActivity.convertedAudio = sb.toString() + System.currentTimeMillis() + ".mp3";
                        String[] strArr = {"-ss", "" + Utils.ffmpegTimeFormat((long) MusicSelectActivity.this.startTimeValue), "-i", MusicSelectActivity.this.audiotPathTobeTrim, "-to", "" + Utils.ffmpegTimeFormat((long) MusicSelectActivity.this.endTimeValue), "-acodec", "libmp3lame", MusicSelectActivity.this.convertedAudio};
                        Log.d("FFmpegCommand", "FFmpeg args: " + Arrays.toString(strArr));
                        MusicSelectActivity.this.binding.musicTrimLayout.setVisibility(View.GONE);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("");
                        sb2.append(Arrays.asList(strArr));
                        Log.d("CheckHello", sb2.toString());
                        MusicSelectActivity.this.ExecuteFFmpeg(strArr);
                        MusicSelectActivity.this.progressDailog.show();
                    }
                });
            } catch (Exception unused2) {
                Toast.makeText(this, "something went wrong", Toast.LENGTH_SHORT).show();
            }
        }
    }

    void ExecuteFFmpeg(String[] strArr) {
        FFmpegKit.executeAsync(TextUtils.join(" ", strArr),
                new FFmpegSessionCompleteCallback() {
                    @Override
                    public void apply(FFmpegSession session) {
                        ReturnCode returnCode = session.getReturnCode();
                        if (ReturnCode.isSuccess(returnCode)) {
                            if (progressDailog.isShowing()) progressDailog.dismiss();

                            File outputFile = new File(convertedAudio);
                            Uri uri = FileProvider.getUriForFile(
                                    MusicSelectActivity.this,
                                    getPackageName() + ".fileprovider",
                                    outputFile
                            );

                            Log.d("MusicResult", "Trimmed music path (absolute): " + convertedAudio);
                            Log.d("MusicResult", "Trimmed music Uri (via FileProvider): " + uri.toString());

                            Intent intent = new Intent();
                            intent.setData(uri);
                            intent.putExtra("musicpath", convertedAudio);
                            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                            setResult(RESULT_OK, intent);
                            finish();
                        } else {
                            Log.e("FFmpegResult", "Trim audio failed.");
                            if (progressDailog.isShowing()) progressDailog.dismiss();
                        }
                    }
                },
                log -> Log.d("FFmpegLog", log.getMessage()),
                statistics -> {
                }
        );
    }
}
