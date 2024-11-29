package com.slideshow.maker.viewsvideo;

import android.content.Context;
import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatImageView;

public class VideoMaker_SquareImageView extends AppCompatImageView {
    public VideoMaker_SquareImageView(Context context) {
        super(context);
    }

    public VideoMaker_SquareImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VideoMaker_SquareImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }


    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        if (getMeasuredHeight() == 0) {
            measuredWidth = 0;
        }
        setMeasuredDimension(measuredWidth, measuredWidth);
    }
}
