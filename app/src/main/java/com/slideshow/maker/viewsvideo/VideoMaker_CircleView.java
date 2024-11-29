package com.slideshow.maker.viewsvideo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;

import com.triple.photo.video.maker.R;

public class VideoMaker_CircleView extends VideoMaker_ShapeOfView {
    private int prewedding_borderColor = -1;
    private final Paint prewedding_borderPaint = new Paint(1);
    private float prewedding_borderWidthPx = 0.0f;

    public VideoMaker_CircleView(Context context) {
        super(context);
        prewedding_init(context, (AttributeSet) null);
    }

    public VideoMaker_CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        prewedding_init(context, attributeSet);
    }

    public VideoMaker_CircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        prewedding_init(context, attributeSet);
    }

    @SuppressLint("ResourceType")
    private void prewedding_init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            int[] CircleView = {R.attr.shape_circle_borderColor, R.attr.shape_circle_borderWidth};
            @SuppressLint("ResourceType") TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, CircleView);
            this.prewedding_borderWidthPx = (float) obtainStyledAttributes.getDimensionPixelSize(1, (int) this.prewedding_borderWidthPx);
            this.prewedding_borderColor = obtainStyledAttributes.getColor(0, this.prewedding_borderColor);
            obtainStyledAttributes.recycle();
        }
        this.prewedding_borderPaint.setAntiAlias(true);
        this.prewedding_borderPaint.setStyle(Paint.Style.STROKE);
        super.prewedding_setClipPathCreator(new VideoMaker_ClipPathManager.ClipPathCreator() {
            public boolean requiresBitmap() {
                return false;
            }

            public Path createClipPath(int i, int i2) {
                Path path = new Path();
                float f = ((float) i) / 2.0f;
                float f2 = ((float) i2) / 2.0f;
                path.addCircle(f, f2, Math.min(f, f2), Path.Direction.CW);
                return path;
            }
        });
    }


    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float f = this.prewedding_borderWidthPx;
        if (f > 0.0f) {
            this.prewedding_borderPaint.setStrokeWidth(f);
            this.prewedding_borderPaint.setColor(this.prewedding_borderColor);
            canvas.drawCircle(((float) getWidth()) / 2.0f, ((float) getHeight()) / 2.0f, Math.min((((float) getWidth()) - this.prewedding_borderWidthPx) / 2.0f, (((float) getHeight()) - this.prewedding_borderWidthPx) / 2.0f), this.prewedding_borderPaint);
        }
    }

    public void prewedding_setBorderWidth(float f) {
        this.prewedding_borderWidthPx = f;
        prewedding_requiresShapeUpdate();
    }

    public void setprewedding_borderColor(int i) {
        this.prewedding_borderColor = i;
        prewedding_requiresShapeUpdate();
    }

    public void setBorderWidthDp(float f) {
        prewedding_setBorderWidth(dpToPx(f));
    }

    public float prewedding_getBorderWidth() {
        return this.prewedding_borderWidthPx;
    }

    public float getBorderWidthDp() {
        return pxToDp(prewedding_getBorderWidth());
    }

    public int getprewedding_borderColor() {
        return this.prewedding_borderColor;
    }
}
