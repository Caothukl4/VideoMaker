package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.androidsizes;

import android.graphics.BitmapFactory;


public class SizeFromImage implements ISize {
    private String path;
    private int width = -1;
    private int height = -1;

    public SizeFromImage(String str) {
        this.path = str;
    }

    @Override
    public int width() {
        if (this.width == -1) {
            init();
        }
        return this.width;
    }

    @Override
    public int height() {
        if (this.height == -1) {
            init();
        }
        return this.height;
    }

    private void init() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.path, options);
        this.width = options.outWidth;
        this.height = options.outHeight;
    }

    public boolean equals(Object obj) {
        return SizeEqualsAndHashCode.equals(this, obj);
    }

    public int hashCode() {
        return SizeEqualsAndHashCode.hashCode(this);
    }
}
