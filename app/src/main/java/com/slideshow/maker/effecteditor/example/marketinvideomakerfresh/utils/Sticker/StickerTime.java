package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Sticker;

import android.graphics.Rect;


public class StickerTime {
    public int alpha = 255;
    Rect clickable;
    public String stickerPath;
    public String stringId;

    public String getStringId() {
        return this.stringId;
    }

    public void setStringId(String str) {
        this.stringId = str;
    }

    public int getAlpha() {
        return this.alpha;
    }

    public void setAlpha(int i) {
        this.alpha = i;
    }

    public String getStickerPath() {
        return this.stickerPath;
    }

    public void setStickerPath(String str) {
        this.stickerPath = str;
    }

    public void setRect(Rect rect) {
        this.clickable = rect;
    }

    public Rect getRect() {
        return this.clickable;
    }
}
