package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.TrimTimeline;

import android.widget.TextView;

import com.google.android.exoplayer2.SimpleExoPlayer;

import java.text.ParseException;
import java.util.concurrent.TimeUnit;


public class TrimTimelineViewCallbackImplementation implements Trim_TimelineViewCallback {
    TextView endTimeTextView;
    long endTrim;
    private boolean isPLaying;
    SimpleExoPlayer simpleExoPlayer;
    SimpleExoPlayer simpleExoPlayerAudio;
    long startTrim;

    @Override
    public void onTrim() {
    }

    public TrimTimelineViewCallbackImplementation(SimpleExoPlayer simpleExoPlayer, SimpleExoPlayer simpleExoPlayer2) {
        this.simpleExoPlayer = simpleExoPlayer;
        this.simpleExoPlayerAudio = simpleExoPlayer2;
    }

    public void setSimpleExoPlayer(SimpleExoPlayer simpleExoPlayer) {
        this.simpleExoPlayer = simpleExoPlayer;
    }

    public void setSimpleExoPlayerAudio(SimpleExoPlayer simpleExoPlayer) {
        this.simpleExoPlayerAudio = simpleExoPlayer;
    }

    public void SetEndTimeTextView(TextView textView) {
        this.endTimeTextView = textView;
    }

    @Override
    public void onSeekEnd(long j) {
        this.simpleExoPlayer.seekTo(j);
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayerAudio;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.seekTo(j);
        }
        if (this.isPLaying) {
            this.simpleExoPlayer.setPlayWhenReady(true);
            SimpleExoPlayer simpleExoPlayer2 = this.simpleExoPlayerAudio;
            if (simpleExoPlayer2 != null) {
                simpleExoPlayer2.setPlayWhenReady(true);
            }
        }
    }

    @Override
    public void onSeekStart(long j) {
        this.isPLaying = this.simpleExoPlayer.isPlaying();
        this.simpleExoPlayer.setPlayWhenReady(false);
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayerAudio;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setPlayWhenReady(false);
        }
    }

    @Override
    public void setTiming(long j, long j2) {
        try {
            this.endTimeTextView.setText(formatTimeUnit_EchoMirror(j2 - j));
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public static String formatTimeUnit_EchoMirror(long j) throws ParseException {
        return String.format("%02d:%02d", Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(j)), Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(j))));
    }
}
