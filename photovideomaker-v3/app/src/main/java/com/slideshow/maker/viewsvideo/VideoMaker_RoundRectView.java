package com.slideshow.maker.viewsvideo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;

import com.triple.photo.video.maker.R;

public class VideoMaker_RoundRectView extends VideoMaker_ShapeOfView {
    private int prewedding_borderColor = -1;
    private final Paint prewedding_borderPaint = new Paint(1);
    private final Path prewedding_borderPath = new Path();
    private final RectF prewedding_borderRectF = new RectF();
    private float prewedding_borderWidthPx = 0.0f;

    public float prewedding_bottomLeftRadius = 0.0f;

    public float prewedding_bottomRightRadius = 0.0f;

    public final RectF prewedding_rectF = new RectF();

    public float prewedding_topLeftRadius = 0.0f;

    public float prewedding_topRightRadius = 0.0f;

    public VideoMaker_RoundRectView(Context context) {
        super(context);
        prewedding_init(context, (AttributeSet) null);
    }

    public VideoMaker_RoundRectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        prewedding_init(context, attributeSet);
    }

    public VideoMaker_RoundRectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        prewedding_init(context, attributeSet);
    }

    @SuppressLint("ResourceType")
    private void prewedding_init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            int[] RoundRectView = {R.attr.shape_roundRect_borderColor, R.attr.shape_roundRect_borderWidth, R.attr.shape_roundRect_bottomLeftRadius, R.attr.shape_roundRect_bottomRightRadius, R.attr.shape_roundRect_topLeftRadius, R.attr.shape_roundRect_topRightRadius};
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, RoundRectView);
            this.prewedding_topLeftRadius = (float) obtainStyledAttributes.getDimensionPixelSize(4, (int) this.prewedding_topLeftRadius);
            this.prewedding_topRightRadius = (float) obtainStyledAttributes.getDimensionPixelSize(5, (int) this.prewedding_topRightRadius);
            this.prewedding_bottomLeftRadius = (float) obtainStyledAttributes.getDimensionPixelSize(2, (int) this.prewedding_bottomLeftRadius);
            this.prewedding_bottomRightRadius = (float) obtainStyledAttributes.getDimensionPixelSize(3, (int) this.prewedding_bottomRightRadius);
            this.prewedding_borderColor = obtainStyledAttributes.getColor(0, this.prewedding_borderColor);
            this.prewedding_borderWidthPx = (float) obtainStyledAttributes.getDimensionPixelSize(1, (int) this.prewedding_borderWidthPx);
            obtainStyledAttributes.recycle();
        }
        this.prewedding_borderPaint.setStyle(Paint.Style.STROKE);
        super.prewedding_setClipPathCreator(new VideoMaker_ClipPathManager.ClipPathCreator() {
            public boolean requiresBitmap() {
                return false;
            }

            public Path createClipPath(int i, int i2) {
                float f = (float) i;
                float f2 = (float) i2;
                VideoMaker_RoundRectView.this.prewedding_rectF.set(0.0f, 0.0f, f, f2);
                VideoMaker_RoundRectView roundRectView = VideoMaker_RoundRectView.this;
                RectF access$000 = roundRectView.prewedding_rectF;
                VideoMaker_RoundRectView roundRectView2 = VideoMaker_RoundRectView.this;
                float limitSize = roundRectView2.limitSize(roundRectView2.prewedding_topLeftRadius, f, f2);
                VideoMaker_RoundRectView roundRectView3 = VideoMaker_RoundRectView.this;
                float limitSize2 = roundRectView3.limitSize(roundRectView3.prewedding_topRightRadius, f, f2);
                VideoMaker_RoundRectView roundRectView4 = VideoMaker_RoundRectView.this;
                float limitSize3 = roundRectView4.limitSize(roundRectView4.prewedding_bottomRightRadius, f, f2);
                VideoMaker_RoundRectView roundRectView5 = VideoMaker_RoundRectView.this;
                return roundRectView.generatePath(access$000, limitSize, limitSize2, limitSize3, roundRectView5.limitSize(roundRectView5.prewedding_bottomLeftRadius, f, f2));
            }
        });
    }


    public float limitSize(float f, float f2, float f3) {
        return Math.min(f, Math.min(f2, f3));
    }

    public void prewedding_requiresShapeUpdate() {
        RectF rectF2 = this.prewedding_borderRectF;
        float f = this.prewedding_borderWidthPx;
        rectF2.set(f / 2.0f, f / 2.0f, ((float) getWidth()) - (this.prewedding_borderWidthPx / 2.0f), ((float) getHeight()) - (this.prewedding_borderWidthPx / 2.0f));
        this.prewedding_borderPath.set(generatePath(this.prewedding_borderRectF, this.prewedding_topLeftRadius, this.prewedding_topRightRadius, this.prewedding_bottomRightRadius, this.prewedding_bottomLeftRadius));
        super.prewedding_requiresShapeUpdate();
    }


    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float f = this.prewedding_borderWidthPx;
        if (f > 0.0f) {
            this.prewedding_borderPaint.setStrokeWidth(f);
            this.prewedding_borderPaint.setColor(this.prewedding_borderColor);
            canvas.drawPath(this.prewedding_borderPath, this.prewedding_borderPaint);
        }
    }


    public Path generatePath(RectF rectF2, float f, float f2, float f3, float f4) {
        return generatePath(false, rectF2, f, f2, f3, f4);
    }

    private Path generatePath(boolean z, RectF rectF2, float f, float f2, float f3, float f4) {
        RectF rectF3 = rectF2;
        Path path = new Path();
        float f5 = rectF3.left;
        float f6 = rectF3.top;
        float f7 = rectF3.bottom;
        float f8 = rectF3.right;
        float min = Math.min(rectF2.width() / 2.0f, rectF2.height() / 2.0f);
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        float abs3 = Math.abs(f4);
        float abs4 = Math.abs(f3);
        if (abs > min) {
            abs = min;
        }
        if (abs2 > min) {
            abs2 = min;
        }
        if (abs3 > min) {
            abs3 = min;
        }
        if (abs4 <= min) {
            min = abs4;
        }
        float f9 = f5 + abs;
        path.moveTo(f9, f6);
        path.lineTo(f8 - abs2, f6);
        if (z) {
            path.quadTo(f8, f6, f8, abs2 + f6);
        } else {
            float f10 = abs2 * 2.0f;
            path.arcTo(new RectF(f8 - f10, f6, f8, f10 + f6), -90.0f, f2 > 0.0f ? 90.0f : -270.0f);
        }
        path.lineTo(f8, f7 - min);
        if (z) {
            path.quadTo(f8, f7, f8 - min, f7);
        } else {
            float f11 = min > 0.0f ? 90.0f : -270.0f;
            float f12 = min * 2.0f;
            path.arcTo(new RectF(f8 - f12, f7 - f12, f8, f7), 0.0f, f11);
        }
        path.lineTo(f5 + abs3, f7);
        if (z) {
            path.quadTo(f5, f7, f5, f7 - abs3);
        } else {
            float f13 = abs3 > 0.0f ? 90.0f : -270.0f;
            float f14 = abs3 * 2.0f;
            path.arcTo(new RectF(f5, f7 - f14, f14 + f5, f7), 90.0f, f13);
        }
        path.lineTo(f5, f6 + abs);
        if (z) {
            path.quadTo(f5, f6, f9, f6);
        } else {
            float f15 = abs > 0.0f ? 90.0f : -270.0f;
            float f16 = abs * 2.0f;
            path.arcTo(new RectF(f5, f6, f5 + f16, f16 + f6), 180.0f, f15);
        }
        path.close();
        return path;
    }

    public float getprewedding_topLeftRadius() {
        return this.prewedding_topLeftRadius;
    }

    public void setprewedding_topLeftRadius(float f) {
        this.prewedding_topLeftRadius = f;
        prewedding_requiresShapeUpdate();
    }

    public float getTopLeftRadiusDp() {
        return pxToDp(getprewedding_topLeftRadius());
    }

    public void setTopLeftRadiusDp(float f) {
        setprewedding_topLeftRadius(dpToPx(f));
    }

    public float getprewedding_topRightRadius() {
        return this.prewedding_topRightRadius;
    }

    public void setprewedding_topRightRadius(float f) {
        this.prewedding_topRightRadius = f;
        prewedding_requiresShapeUpdate();
    }

    public float getTopRightRadiusDp() {
        return pxToDp(getprewedding_topRightRadius());
    }

    public void setTopRightRadiusDp(float f) {
        setprewedding_topRightRadius(dpToPx(f));
    }

    public float getprewedding_bottomRightRadius() {
        return this.prewedding_bottomRightRadius;
    }

    public void setprewedding_bottomRightRadius(float f) {
        this.prewedding_bottomRightRadius = f;
        prewedding_requiresShapeUpdate();
    }

    public float getBottomRightRadiusDp() {
        return pxToDp(getprewedding_bottomRightRadius());
    }

    public void setBottomRightRadiusDp(float f) {
        setprewedding_bottomRightRadius(dpToPx(f));
    }

    public float getBottomLeftRadius() {
        return this.prewedding_bottomLeftRadius;
    }

    public void setBottomLeftRadius(float f) {
        this.prewedding_bottomLeftRadius = f;
        prewedding_requiresShapeUpdate();
    }

    public float getBottomLeftRadiusDp() {
        return pxToDp(getBottomLeftRadius());
    }

    public void setBottomLeftRadiusDp(float f) {
        setBottomLeftRadius(dpToPx(f));
    }

    public float getprewedding_borderColor() {
        return (float) this.prewedding_borderColor;
    }

    public void setprewedding_borderColor(int i) {
        this.prewedding_borderColor = i;
        prewedding_requiresShapeUpdate();
    }

    public float getBorderWidth() {
        return this.prewedding_borderWidthPx;
    }

    public void setBorderWidth(float f) {
        this.prewedding_borderWidthPx = f;
        prewedding_requiresShapeUpdate();
    }

    public float getBorderWidthDp() {
        return pxToDp(getBorderWidth());
    }

    public void setBorderWidthDp(float f) {
        setBorderWidth(dpToPx(f));
    }
}
