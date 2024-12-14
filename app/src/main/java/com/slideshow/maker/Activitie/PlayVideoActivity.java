package com.slideshow.maker.Activitie;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.MediaController;
import android.widget.VideoView;

import com.slideshow.maker.model.FrameItem;
import com.triple.photo.video.maker.R;


public class PlayVideoActivity extends BaseSplitActivity implements View.OnClickListener {

    public MediaController prewedding_mediaController;
    Uri prewedding_uri = null;
    public VideoView prewedding_videoView;


    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.activity_play_video);


        prewedding_addControls();
        prewedding_getDataShowVideo();
    }

    private void prewedding_getDataShowVideo() {
        this.prewedding_uri = (Uri) getIntent().getParcelableExtra("VIDEO");
        if (this.prewedding_mediaController == null) {
            MediaController mediaController2 = new MediaController(this);
            this.prewedding_mediaController = mediaController2;
            mediaController2.setAnchorView(this.prewedding_videoView);
            this.prewedding_videoView.setMediaController(this.prewedding_mediaController);
        }
        this.prewedding_videoView.setVideoURI(this.prewedding_uri);
        this.prewedding_videoView.requestFocus();
        this.prewedding_videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            public void onPrepared(MediaPlayer mediaPlayer) {
                PlayVideoActivity.this.prewedding_videoView.start();
                mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() {
                    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                        PlayVideoActivity.this.prewedding_mediaController.setAnchorView(PlayVideoActivity.this.prewedding_videoView);
                    }
                });
            }
        });
    }

    private void prewedding_addControls() {
        this.prewedding_videoView = (VideoView) findViewById(R.id.videoView);
        findViewById(R.id.btnRate).setOnClickListener(this);
        findViewById(R.id.btnBackFinal).setOnClickListener(this);
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btnBackFinal) {
            onBackPressed();
        } else if (id == R.id.btnRate) {
            showDialog();
        }
    }

    private void showDialog() {
    }


    public void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }


}
