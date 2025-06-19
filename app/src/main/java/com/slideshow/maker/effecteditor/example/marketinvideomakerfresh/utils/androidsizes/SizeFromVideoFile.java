package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.androidsizes;

import android.media.MediaMetadataRetriever;


public class SizeFromVideoFile implements ISize {
    private final String filePath;

    public SizeFromVideoFile(String str) {
        this.filePath = str;
    }

    @Override
    public int width() {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this.filePath);
        return Integer.valueOf(mediaMetadataRetriever.extractMetadata(18)).intValue();
    }

    @Override
    public int height() {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this.filePath);
        return Integer.valueOf(mediaMetadataRetriever.extractMetadata(19)).intValue();
    }

    public boolean equals(Object obj) {
        return SizeEqualsAndHashCode.equals(this, obj);
    }

    public int hashCode() {
        return SizeEqualsAndHashCode.hashCode(this);
    }
}
