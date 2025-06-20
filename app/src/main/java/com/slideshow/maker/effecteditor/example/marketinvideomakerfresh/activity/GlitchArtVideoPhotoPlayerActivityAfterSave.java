package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.arthenica.ffmpegkit.StreamInformation;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Utils;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.androidsizes.SizeFromVideoFile;
import com.slideshow.maker.vec.common.database.VECLocalDatabase;
import com.triple.photo.video.maker.R;


import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;


public class GlitchArtVideoPhotoPlayerActivityAfterSave extends AppCompatActivity {
    ImageView back;
    TextView cancel_btn;
    TextView currentDur;
    Dialog deleteDailog;
    TextView delete_btn;
    ImageView delte_video;
    Handler handler;
    ImageView iv_facebook;
    ImageView iv_instagram;
    ImageView iv_more;
    ImageView iv_whatsapp;
    TextView maxDuration;
    ImageView play_pause_prev;
    Runnable runnable;
    SeekBar seekBar;
    VideoView videoView;
    boolean lanscape = false;
    int seekvalue = 0;

    TextView textViewDurationPreview;

    public String settIMER(int i) {
        long j = (long) i;
        String str = "00:00";
        try {
            if (j >= 3600000) {
                try {
                    str = String.format(Locale.getDefault(), "%02d:%02d:%02d", Long.valueOf(TimeUnit.MILLISECONDS.toHours(j)), Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(j) % TimeUnit.HOURS.toMinutes(1)), Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j) % TimeUnit.MINUTES.toSeconds(1)));
                } catch (NumberFormatException unused) {
                    System.out.println(j);
                }
            } else {
                str = String.format(Locale.getDefault(), "%02d:%02d", Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(j) % TimeUnit.HOURS.toMinutes(1)), Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j) % TimeUnit.MINUTES.toSeconds(1)));
            }
        } catch (Exception unused2) {
        }
        return str;
    }

    public boolean checkLanscape(Context context, Uri uri) {
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(context, uri);
            mediaPlayer.prepare();
            mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { 
                @Override 
                public void onVideoSizeChanged(MediaPlayer mediaPlayer2, int i, int i2) {
                    if (i < i2) {
                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.lanscape = false;
                    } else {
                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.lanscape = true;
                    }
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (IllegalStateException e3) {
            e3.printStackTrace();
        } catch (SecurityException e4) {
            e4.printStackTrace();
        }
        return this.lanscape;
    }

    public static void blackIconStatusBar(Activity activity, int i) {
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().clearFlags(67108864);
        activity.getWindow().getDecorView().setSystemUiVisibility(4);
        activity.getWindow().getDecorView().setSystemUiVisibility(8192);
        activity.getWindow().setStatusBarColor(ContextCompat.getColor(activity, i));
    }

    @Override 
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_player_after_save);

//        AdAdmob adAdmob = new AdAdmob( this);
//        adAdmob.BannerAd((RelativeLayout) findViewById(R.id.banner), this);
//        adAdmob.FullscreenAd(this);



        this.iv_more = (ImageView) findViewById(R.id.iv_more);
//        this.iv_instagram = (ImageView) findViewById(R.id.iv_instagram);
//        this.iv_whatsapp = (ImageView) findViewById(R.id.iv_whatsapp);
//        this.iv_facebook = (ImageView) findViewById(R.id.iv_facebook);
        this.play_pause_prev = (ImageView) findViewById(R.id.play_pause_prev);
        this.handler = new Handler();
        this.runnable = new Runnable() { 
            @Override 
            public void run() {
//                GlitchArtVideoPhotoPlayerActivityAfterSave.this.seekBar.setProgress(GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.getCurrentPosition());
                GlitchArtVideoPhotoPlayerActivityAfterSave.this.handler.postDelayed(this, 100);
//                TextView textView = GlitchArtVideoPhotoPlayerActivityAfterSave.this.currentDur;
                GlitchArtVideoPhotoPlayerActivityAfterSave glitchArtVideoPhotoPlayerActivityAfterSave = GlitchArtVideoPhotoPlayerActivityAfterSave.this;
//                textView.setText(glitchArtVideoPhotoPlayerActivityAfterSave.settIMER(glitchArtVideoPhotoPlayerActivityAfterSave.videoView.getCurrentPosition()));
            }
        };
        Dialog dialog = new Dialog(this);
        this.deleteDailog = dialog;
        dialog.setContentView(R.layout.delete_dailog);
        this.cancel_btn = (TextView) this.deleteDailog.findViewById(R.id.cancel_btn);
        this.delete_btn = (TextView) this.deleteDailog.findViewById(R.id.exit_btn);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            final String string = extras.getString("videourl");
            final Uri uriForFile = FileProvider.getUriForFile(this, getPackageName()+".fileprovider", new File(string));
            SizeFromVideoFile sizeFromVideoFile = new SizeFromVideoFile(string);
            int width = sizeFromVideoFile.width();
            int height = sizeFromVideoFile.height();
            final File file = new File(string);
            this.videoView = (VideoView) findViewById(R.id.videoView);
//            this.maxDuration = (TextView) findViewById(R.id.maxDuration);
            this.textViewDurationPreview = (TextView) findViewById(R.id.text_view_duration_preview);
            this.back = (ImageView) findViewById(R.id.back);
//            this.currentDur = (TextView) findViewById(R.id.currentDur);
//            this.seekBar = (SeekBar) findViewById(R.id.seekDur);
            this.delte_video = (ImageView) findViewById(R.id.delte_video);
            this.videoView.setVideoPath(string);
//            if (width > height) {
//                this.videoView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
//            } else {
//                this.videoView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
//            }
            this.videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { 
                @Override 
                public void onPrepared(MediaPlayer mediaPlayer) {
//                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.maxDuration.setText(GlitchArtVideoPhotoPlayerActivityAfterSave.this.settIMER(mediaPlayer.getDuration()));
//                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.seekBar.setMax(mediaPlayer.getDuration());
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.textViewDurationPreview.setText(Utils.formatTimeUnit(mediaPlayer.getDuration()));
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.seekTo(100);
                }
            });
            this.videoView.setOnClickListener(new View.OnClickListener() { 
                @Override 
                public void onClick(View view) {
                    if (GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.isPlaying()) {
                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.pause();
                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.handler.removeCallbacks(GlitchArtVideoPhotoPlayerActivityAfterSave.this.runnable);
                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.play_pause_prev.setImageResource(R.drawable.vec_ic_play_edit);
                        return;
                    }
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.play_pause_prev.setImageResource(R.drawable.ic_pause_vide);
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.start();
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.handler.postDelayed(GlitchArtVideoPhotoPlayerActivityAfterSave.this.runnable, 100);
                }
            });
            this.back.setOnClickListener(new View.OnClickListener() { 
                @Override 
                public void onClick(View view) {
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.onBackPressed();
                }
            });
            this.delte_video.setOnClickListener(new View.OnClickListener() { 
                @Override 
                public void onClick(View view) {
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.deleteDailog.show();
                }
            });
            this.cancel_btn.setOnClickListener(new View.OnClickListener() { 
                @Override 
                public void onClick(View view) {
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.deleteDailog.dismiss();
                }
            });
            this.delete_btn.setOnClickListener(new View.OnClickListener() { 
                @Override 
                public void onClick(View view) {
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.deleteDailog.dismiss();
                    new File(string).delete();
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.onBackPressed();
                }
            });
            this.play_pause_prev.setOnClickListener(new View.OnClickListener() { 
                @Override 
                public void onClick(View view) {
                    if (GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.isPlaying()) {
                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.pause();
                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.handler.removeCallbacks(GlitchArtVideoPhotoPlayerActivityAfterSave.this.runnable);
                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.play_pause_prev.setImageResource(R.drawable.vec_ic_play_edit);
                        return;
                    }
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.play_pause_prev.setImageResource(R.drawable.ic_pause_vide);
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.start();
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { 
                        @Override 
                        public void onPrepared(MediaPlayer mediaPlayer) {
                            GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.seekTo(GlitchArtVideoPhotoPlayerActivityAfterSave.this.seekvalue);
                        }
                    });
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.handler.postDelayed(GlitchArtVideoPhotoPlayerActivityAfterSave.this.runnable, 100);
                }
            });
//            this.seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
//                @Override
//                public void onStopTrackingTouch(SeekBar seekBar) {
//                }
//
//                @Override
//                public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
//                    if (z) {
//                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.seekTo(seekBar.getProgress());
//                        TextView textView = GlitchArtVideoPhotoPlayerActivityAfterSave.this.currentDur;
//                        GlitchArtVideoPhotoPlayerActivityAfterSave glitchArtVideoPhotoPlayerActivityAfterSave = GlitchArtVideoPhotoPlayerActivityAfterSave.this;
//                        textView.setText(glitchArtVideoPhotoPlayerActivityAfterSave.settIMER(glitchArtVideoPhotoPlayerActivityAfterSave.videoView.getCurrentPosition()));
//                    }
//                }
//
//                @Override
//                public void onStartTrackingTouch(SeekBar seekBar) {
//                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.videoView.pause();
//                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.handler.removeCallbacks(GlitchArtVideoPhotoPlayerActivityAfterSave.this.runnable);
//                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.play_pause_prev.setImageResource(R.drawable.ic_play);
//                }
//            });
            this.videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { 
                @Override 
                public void onCompletion(MediaPlayer mediaPlayer) {
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.handler.removeCallbacks(GlitchArtVideoPhotoPlayerActivityAfterSave.this.runnable);
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.play_pause_prev.setImageResource(R.drawable.vec_ic_play_edit);
                }
            });
//            this.iv_whatsapp.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//                    Uri uri;
//                    try {
//                        if (Build.VERSION.SDK_INT >= 24) {
//                            uri = FileProvider.getUriForFile(GlitchArtVideoPhotoPlayerActivityAfterSave.this, getPackageName()+".provider", file);
//                        } else {
//                            uri = uriForFile;
//                        }
//                        Intent intent = new Intent("android.intent.action.SEND");
//                        intent.setType("video/*");
//                        intent.setPackage("com.whatsapp");
//                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
//                        intent.putExtra("android.intent.extra.STREAM", uri);
//                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.startActivity(intent);
//                    } catch (Exception unused) {
//                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.whatsapp")));
//                    }
//                }
//            });
//            this.iv_facebook.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//                    Uri uri;
//                    try {
//                        if (Build.VERSION.SDK_INT >= 24) {
//                            uri = FileProvider.getUriForFile(GlitchArtVideoPhotoPlayerActivityAfterSave.this, getPackageName()+".provider", file);
//                        } else {
//                            uri = uriForFile;
//                        }
//                        Intent intent = new Intent("android.intent.action.SEND");
//                        intent.setType("video/*");
//                        intent.setPackage("com.facebook.katana");
//                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
//                        intent.putExtra("android.intent.extra.STREAM", uri);
//                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.startActivity(intent);
//                    } catch (Exception unused) {
//                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.facebook.katana")));
//                    }
//                }
//            });
//            this.iv_instagram.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//                    Uri uri;
//                    try {
//                        if (Build.VERSION.SDK_INT >= 24) {
//                            uri = FileProvider.getUriForFile(GlitchArtVideoPhotoPlayerActivityAfterSave.this, getPackageName()+".provider", file);
//                        } else {
//                            uri = uriForFile;
//                        }
//                        Intent intent = new Intent("android.intent.action.SEND");
//                        intent.setType("video/*");
//                        intent.setPackage("com.instagram.android");
//                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
//                        intent.putExtra("android.intent.extra.STREAM", uri);
//                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.startActivity(intent);
//                    } catch (Exception unused) {
//                        GlitchArtVideoPhotoPlayerActivityAfterSave.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.instagram.android")));
//                    }
//                }
//            });
            this.iv_more.setOnClickListener(new View.OnClickListener() { 
                @Override 
                public void onClick(View view) {
                    Uri uri;
                    if (Build.VERSION.SDK_INT >= 24) {
                        uri = FileProvider.getUriForFile(GlitchArtVideoPhotoPlayerActivityAfterSave.this, getPackageName()+".fileprovider", file);
                    } else {
                        uri = uriForFile;
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("video/*");
                    intent.putExtra("android.intent.extra.SUBJECT", "Video");
                    intent.putExtra("android.intent.extra.STREAM", uri);
                    intent.putExtra("android.intent.extra.TEXT", GlitchArtVideoPhotoPlayerActivityAfterSave.this.getString(R.string.app_name));
                    GlitchArtVideoPhotoPlayerActivityAfterSave.this.startActivity(Intent.createChooser(intent, "Share via"));
                }
            });
            String timestamp = String.valueOf(new Date().getTime());
            VECLocalDatabase.saveCreatedAtUrl(
                    this,
                    timestamp,
                    string
            );
            VECLocalDatabase.saveUpdatedAtUrl(
                    this,
                    timestamp,
                    string
            );
        }
    }

    @Override 
    public void onBackPressed() {
        super.onBackPressed();
//        goBack();
    }

    @Override 
    protected void onResume() {
        super.onResume();
        VideoView videoView = this.videoView;
        if (videoView != null) {
            videoView.seekTo(this.seekvalue);
        }
    }

    @Override 
    protected void onPause() {
        super.onPause();
        VideoView videoView = this.videoView;
        if (videoView != null) {
            videoView.pause();
            this.handler.removeCallbacks(this.runnable);
            this.play_pause_prev.setImageResource(R.drawable.vec_ic_play_edit);
            this.seekvalue = this.videoView.getCurrentPosition();
        }
    }

//    private void goBack() {
//        Intent intent = new Intent(this, AVEMyCreation.class);
//        intent.putExtra(StreamInformation.KEY_INDEX, 0);
//        startActivity(intent);
//        finish();
//    }
}
