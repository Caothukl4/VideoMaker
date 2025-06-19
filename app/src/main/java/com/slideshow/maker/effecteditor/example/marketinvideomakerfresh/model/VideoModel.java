package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.model;

import java.util.ArrayList;


public class VideoModel {
    ArrayList<String> al_vieoPath;
    String bucketId;
    long duration;
    String folder_path;
    boolean isVideo;
    String nameFile;
    String str_folder;

    public String getStr_folder() {
        return this.str_folder;
    }

    public void setStr_folder(String str) {
        this.str_folder = str;
    }

    public ArrayList<String> getAl_videoPath() {
        return this.al_vieoPath;
    }

    public void setAl_vieoPath(ArrayList<String> arrayList) {
        this.al_vieoPath = arrayList;
    }

    public String getNameFile() {
        return this.nameFile;
    }

    public void setNameFile(String str) {
        this.nameFile = str;
    }

    public boolean isVideo() {
        return this.isVideo;
    }

    public void setVideo(boolean z) {
        this.isVideo = z;
    }

    public String getBucketId() {
        return this.bucketId;
    }

    public void setBucketId(String str) {
        this.bucketId = str;
    }

    public String getFolder_path() {
        return this.folder_path;
    }

    public void setFolder_path(String str) {
        this.folder_path = str;
    }

    public long getDuration() {
        return this.duration;
    }

    public void setDuration(long j) {
        this.duration = j;
    }
}
