package com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.sticker.model;

import android.graphics.PointF;

import java.io.Serializable;


public class TextureAnchor implements Serializable {

    private static final long serialVersionUID = 1L;


    public AnchorPoint leftAnchor;


    public AnchorPoint rightAnchor;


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
                return new PointF(-x, -y);
            case AnchorPoint.LEFT_BOTTOM:
                return new PointF(-x, height - y);
            case AnchorPoint.RIGHT_BOTTOM:
                return new PointF(width - x, height - y);
            case AnchorPoint.RIGHT_TOP:
                return new PointF(width - x, -y);
            case AnchorPoint.CENTER:
                return new PointF(width / 2 - x, height / 2 - y);
        }
        return new PointF(x, y);
    }
}
