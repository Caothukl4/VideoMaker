package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config;

import android.graphics.Bitmap;


public class StickerUsed {
    Bitmap sticker;
    long timeEnd;
    long timeStart;

    public StickerUsed(Bitmap bitmap, long j, long j2) {
        this.sticker = bitmap;
        this.timeStart = j;
        this.timeEnd = j2;
    }

    public Bitmap getSticker() {
        return this.sticker;
    }

    public void setSticker(Bitmap bitmap) {
        this.sticker = bitmap;
    }

    public long getTimeStart() {
        return this.timeStart;
    }

    public void setTimeStart(long j) {
        this.timeStart = j;
    }

    public long getTimeEnd() {
        return this.timeEnd;
    }

    public void setTimeEnd(long j) {
        this.timeEnd = j;
    }
}
