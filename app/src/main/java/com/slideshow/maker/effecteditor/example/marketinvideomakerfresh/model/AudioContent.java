package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.model;

import android.content.Context;
import android.net.Uri;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class AudioContent {
    public Map<String, AudioItem> ITEM_MAP = new HashMap();
    public ArrayList<AudioItem> items = new ArrayList<>();


    public class AudioItem {
        public String artist;
        public String length = "";
        public String path;
        public String title;
        public String type;
        public Uri uri;

        public AudioItem(String str, String str2, String str3, String str4, Uri uri) {
            this.path = str;
            this.title = str2;
            this.artist = str3;
            this.type = str4;
            this.uri = uri;
        }

        public String toString() {
            return this.title;
        }
    }

    public void loadMusicList(Context context) {
        this.items.clear();
        File[] listFiles = new File(context.getFilesDir().getAbsolutePath() + "/resources/music").listFiles();
        for (int i = 0; i < listFiles.length; i++) {
            addItem(new AudioItem(listFiles[i].getAbsolutePath(), listFiles[i].getName(), "", "local", Uri.fromFile(listFiles[i])));
        }
    }

    private void addItem(AudioItem audioItem) {
        this.items.add(audioItem);
        this.ITEM_MAP.put(audioItem.path, audioItem);
    }
}
