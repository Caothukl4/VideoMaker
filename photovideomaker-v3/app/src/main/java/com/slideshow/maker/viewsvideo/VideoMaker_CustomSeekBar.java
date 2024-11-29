package com.slideshow.maker.viewsvideo;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatSeekBar;

public class VideoMaker_CustomSeekBar extends AppCompatSeekBar {
    private Paint prewedding_paint;
    private Rect prewedding_rect;
    private int prewedding_seekbar_height;

    public VideoMaker_CustomSeekBar(Context context) {
        super(context);
    }

    public VideoMaker_CustomSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.prewedding_rect = new Rect();
        this.prewedding_paint = new Paint();
        this.prewedding_seekbar_height = 6;
    }

    public VideoMaker_CustomSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }


    public synchronized void onDraw(Canvas canvas) {
        this.prewedding_rect.set(getThumbOffset(), (getHeight() / 2) - (this.prewedding_seekbar_height / 2), getWidth() - getThumbOffset(), (getHeight() / 2) + (this.prewedding_seekbar_height / 2));
        this.prewedding_paint.setColor(-7829368);
        canvas.drawRect(this.prewedding_rect, this.prewedding_paint);
        if (getProgress() > 50) {
            this.prewedding_rect.set(getWidth() / 2, (getHeight() / 2) - (this.prewedding_seekbar_height / 2), (getWidth() / 2) + ((getWidth() / 100) * (getProgress() - 50)), (getHeight() / 2) + (this.prewedding_seekbar_height / 2));
            this.prewedding_paint.setColor(Color.parseColor("#7528F0"));
            canvas.drawRect(this.prewedding_rect, this.prewedding_paint);
        }
        if (getProgress() < 50) {
            this.prewedding_rect.set((getWidth() / 2) - ((getWidth() / 100) * (50 - getProgress())), (getHeight() / 2) - (this.prewedding_seekbar_height / 2), getWidth() / 2, (getHeight() / 2) + (this.prewedding_seekbar_height / 2));
            this.prewedding_paint.setColor(Color.parseColor("#7528F0"));
            canvas.drawRect(this.prewedding_rect, this.prewedding_paint);
        }
        super.onDraw(canvas);
    }
}
