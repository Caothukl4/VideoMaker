package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.model;

import android.content.Context;
import android.net.Uri;

import com.triple.photo.video.maker.R;

import java.io.File;
import java.lang.reflect.Field;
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
        Field[] rawFields = R.raw.class.getFields();
        for (Field field : rawFields) {
            try {
                int resId = field.getInt(null);
                String title = field.getName();
                Uri uri = Uri.parse("android.resource://" + context.getPackageName() + "/" + resId);
                addItem(new AudioItem(
                        uri.toString(),
                        title,
                        "",
                        "raw",
                        uri
                ));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void addItem(AudioItem audioItem) {
        this.items.add(audioItem);
        this.ITEM_MAP.put(audioItem.path, audioItem);
    }
}
