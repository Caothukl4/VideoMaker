package com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.sticker.model;

import android.graphics.PointF;

import java.io.Serializable;


public class ScreenAnchor implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int INVALID_VALUE = Integer.MAX_VALUE;


    public AnchorPoint leftAnchor;


    public AnchorPoint rightAnchor;







    public float roll = INVALID_VALUE;


    public int width;


    public int height;

    public PointF getLeftAnchorPoint() {
        return getPoint(leftAnchor);
    }

    public PointF getRightAnchorPoint() {
        return getPoint(rightAnchor);
    }

    private PointF getPoint(AnchorPoint anchorPoint) {
        int id = anchorPoint.id;
        float x = anchorPoint.x;
        float y = anchorPoint.y;
        switch (id) {
            case AnchorPoint.LEFT_TOP:
                return new PointF(x, height - y);
            case AnchorPoint.LEFT_BOTTOM:
                return new PointF(x, -y);
            case AnchorPoint.RIGHT_BOTTOM:
                return new PointF(width + x, -y);
            case AnchorPoint.RIGHT_TOP:
                return new PointF(width + x, height - y);
            case AnchorPoint.CENTER:
                return new PointF(width / 2 + x, height / 2 - y);
        }
        return new PointF(x, y);
    }
}
