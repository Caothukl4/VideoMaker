package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.androidsizes;

import android.util.Size;


public class SizeFromAndroidSize implements ISize {
    private final Size size;

    public SizeFromAndroidSize(Size size) {
        this.size = size;
    }

    @Override 
    public int width() {
        return this.size.getWidth();
    }

    @Override 
    public int height() {
        return this.size.getHeight();
    }

    public boolean equals(Object obj) {
        return SizeEqualsAndHashCode.equals(this, obj);
    }

    public int hashCode() {
        return SizeEqualsAndHashCode.hashCode(this);
    }
}
