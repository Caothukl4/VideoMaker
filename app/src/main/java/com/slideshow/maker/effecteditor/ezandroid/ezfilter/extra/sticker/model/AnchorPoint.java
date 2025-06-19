package com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.sticker.model;

import android.graphics.PointF;

import java.io.Serializable;


public class AnchorPoint extends PointF implements Serializable {

    private static final long serialVersionUID = 1L;

    
    public static final int LEFT_TOP = -1;
    
    public static final int RIGHT_TOP = -2;
    
    public static final int LEFT_BOTTOM = -3;
    
    public static final int RIGHT_BOTTOM = -4;
    
    public static final int CENTER = -5;

    
    public int id;

    public AnchorPoint() {
    }

    public AnchorPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public AnchorPoint(int id, int x, int y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "AnchorPoint{" +
                "id=" + id +
                ", x=" + x +
                ", y=" + y +
                '}';
    }
}
