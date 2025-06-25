package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.model;

import android.content.Context;
import android.net.Uri;
import android.util.Log;

import com.triple.photo.video.maker.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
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

    public void copyMusicFromAssets(Context context) {
        String[] assetFiles;
        try {
            assetFiles = context.getAssets().list("music");
            File targetDir = new File(context.getFilesDir(), "resources/music");
            if (!targetDir.exists()) targetDir.mkdirs();

            for (String filename : assetFiles) {
                InputStream in = context.getAssets().open("music/" + filename);
                File outFile = new File(targetDir, filename);
                if (!outFile.exists()) {
                    OutputStream out = new FileOutputStream(outFile);
                    byte[] buffer = new byte[1024];
                    int read;
                    while ((read = in.read(buffer)) != -1) {
                        out.write(buffer, 0, read);
                    }
                    in.close();
                    out.flush();
                    out.close();
                }
            }

            Log.d("MusicCopy", "Copy complete.");
        } catch (IOException e) {
            e.printStackTrace();
            Log.e("MusicCopy", "Error copying music from assets", e);
        }
    }


    public void loadMusicList(Context context) {
        this.items.clear();
        File musicFolder = new File(context.getFilesDir().getAbsolutePath() + "/resources/music");

        // Đảm bảo thư mục tồn tại
        if (!musicFolder.exists()) {
            musicFolder.mkdirs(); // Tạo thư mục nếu chưa tồn tại
        }

        File[] listFiles = musicFolder.listFiles();

        if (listFiles != null && listFiles.length > 0) {
            for (File file : listFiles) {
                addItem(new AudioItem(
                        file.getAbsolutePath(),
                        file.getName(),
                        "",
                        "local",
                        Uri.fromFile(file)
                ));
            }
        } else {
            Log.w("MusicLoad", "No music files found or folder is null");
        }
    }


    private void addItem(AudioItem audioItem) {
        this.items.add(audioItem);
        this.ITEM_MAP.put(audioItem.path, audioItem);
    }
}
