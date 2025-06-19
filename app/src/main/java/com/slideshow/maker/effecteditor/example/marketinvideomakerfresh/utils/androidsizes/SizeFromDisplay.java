package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.androidsizes;

import android.graphics.Point;
import android.view.Display;


public class SizeFromDisplay implements ISize {
    private final Display display;

    public SizeFromDisplay(Display display) {
        this.display = display;
    }

    @Override
    public int width() {
        Point point = new Point();
        this.display.getRealSize(point);
        return point.x;
    }

    @Override
    public int height() {
        Point point = new Point();
        this.display.getRealSize(point);
        return point.y;
    }

    public boolean equals(Object obj) {
        return SizeEqualsAndHashCode.equals(this, obj);
    }

    public int hashCode() {
        return SizeEqualsAndHashCode.hashCode(this);
    }
}
