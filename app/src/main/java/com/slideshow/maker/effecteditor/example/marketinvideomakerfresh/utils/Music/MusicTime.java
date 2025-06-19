package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Music;

import android.graphics.Rect;
import android.media.MediaPlayer;
import android.net.Uri;


public class MusicTime {
    public Uri data;
    public MediaPlayer mediaPlayer;
    public String music_Title;
    public String music_path;
    public float startTime = -1.0f;
    public float endTime = -1.0f;
    public int color = -1;
    public int playingStartTime = -1;
    public int playingEndtime = -1;
    public int volume = 100;
    public Rect rect = new Rect();

    public int getPlayingStartTime() {
        return this.playingStartTime;
    }

    public int getPlayingEndtime() {
        return this.playingEndtime;
    }

    public void setPlayingEndtime(int i) {
        this.playingEndtime = i;
    }

    public void setPlayingStartTime(int i) {
        this.playingStartTime = i;
    }

    public String getMusic_Title() {
        return this.music_Title;
    }

    public void setMusic_Title(String str) {
        this.music_Title = str;
    }

    public String getMusic_path() {
        return this.music_path;
    }

    public void setMusic_path(String str) {
        this.music_path = str;
    }

    public float getStartTime() {
        return this.startTime;
    }

    public void setStartTime(float f) {
        this.startTime = f;
    }

    public float getEndTime() {
        return this.endTime;
    }

    public void setEndTime(float f) {
        this.endTime = f;
    }

    public int getVolume() {
        return this.volume;
    }

    public void setVolume(int i) {
        this.volume = i;
    }

    public MediaPlayer getMediaPlayer() {
        return this.mediaPlayer;
    }

    public void setMediaPlayer(MediaPlayer mediaPlayer) {
        this.mediaPlayer = mediaPlayer;
    }

    public Rect getRect() {
        return this.rect;
    }

    public void setRect(Rect rect) {
        this.rect = rect;
    }

    public void setColor(int i) {
        this.color = i;
    }

    public int getColor() {
        return this.color;
    }

    public void setMusicURI(Uri uri) {
        this.data = uri;
    }

    public Uri getMusicURI() {
        return this.data;
    }
}
