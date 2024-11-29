package com.slideshow.maker.viewsvideo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;

import com.triple.photo.video.maker.R;

public class VideoMaker_ArcView extends VideoMaker_ShapeOfView {

    public float prewedding_arcHeightPx = 0.0f;

    public int prewedding_arcPosition = 2;

    public @interface ArcPosition {
    }

    public @interface CropDirection {
    }

    public VideoMaker_ArcView(Context context) {
        super(context);
        prewedding_init(context, (AttributeSet) null);
    }

    public VideoMaker_ArcView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        prewedding_init(context, attributeSet);
    }

    public VideoMaker_ArcView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        prewedding_init(context, attributeSet);
    }

    @SuppressLint("ResourceType")
    private void prewedding_init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            int[] ArcView = {R.attr.shape_arc_height, R.attr.shape_arc_position};
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet,ArcView);
            this.prewedding_arcHeightPx = (float) obtainStyledAttributes.getDimensionPixelSize(0, (int) this.prewedding_arcHeightPx);
            this.prewedding_arcPosition = obtainStyledAttributes.getInteger(1, this.prewedding_arcPosition);
            obtainStyledAttributes.recycle();
        }
        super.prewedding_setClipPathCreator(new VideoMaker_ClipPathManager.ClipPathCreator() {
            public boolean requiresBitmap() {
                return false;
            }

            public Path createClipPath(int i, int i2) {
                Path path = new Path();
                boolean z = VideoMaker_ArcView.this.prewedding_getCropDirection() == 1;
                float abs = Math.abs(VideoMaker_ArcView.this.prewedding_arcHeightPx);
                int access$100 = VideoMaker_ArcView.this.prewedding_arcPosition;
                if (access$100 != 1) {
                    if (access$100 != 2) {
                        if (access$100 != 3) {
                            if (access$100 == 4) {
                                if (z) {
                                    path.moveTo(0.0f, 0.0f);
                                    float f = (float) i;
                                    path.lineTo(f, 0.0f);
                                    float f2 = (float) i2;
                                    path.quadTo(f - (abs * 2.0f), (float) (i2 / 2), f, f2);
                                    path.lineTo(0.0f, f2);
                                    path.close();
                                } else {
                                    path.moveTo(0.0f, 0.0f);
                                    float f3 = (float) i;
                                    float f4 = f3 - abs;
                                    path.lineTo(f4, 0.0f);
                                    float f5 = (float) i2;
                                    path.quadTo(f3 + abs, (float) (i2 / 2), f4, f5);
                                    path.lineTo(0.0f, f5);
                                    path.close();
                                }
                            }
                        } else if (z) {
                            float f6 = (float) i;
                            path.moveTo(f6, 0.0f);
                            path.lineTo(0.0f, 0.0f);
                            float f7 = (float) i2;
                            path.quadTo(abs * 2.0f, (float) (i2 / 2), 0.0f, f7);
                            path.lineTo(f6, f7);
                            path.close();
                        } else {
                            float f8 = (float) i;
                            path.moveTo(f8, 0.0f);
                            path.lineTo(abs, 0.0f);
                            float f9 = (float) i2;
                            path.quadTo(-abs, (float) (i2 / 2), abs, f9);
                            path.lineTo(f8, f9);
                            path.close();
                        }
                    } else if (z) {
                        float f10 = (float) i2;
                        path.moveTo(0.0f, f10);
                        path.lineTo(0.0f, 0.0f);
                        float f11 = (float) i;
                        path.quadTo((float) (i / 2), abs * 2.0f, f11, 0.0f);
                        path.lineTo(f11, f10);
                        path.close();
                    } else {
                        path.moveTo(0.0f, abs);
                        float f12 = (float) i;
                        path.quadTo((float) (i / 2), -abs, f12, abs);
                        float f13 = (float) i2;
                        path.lineTo(f12, f13);
                        path.lineTo(0.0f, f13);
                        path.close();
                    }
                } else if (z) {
                    path.moveTo(0.0f, 0.0f);
                    float f14 = (float) i2;
                    path.lineTo(0.0f, f14);
                    float f15 = (float) i;
                    path.quadTo((float) (i / 2), f14 - (abs * 2.0f), f15, f14);
                    path.lineTo(f15, 0.0f);
                    path.close();
                } else {
                    path.moveTo(0.0f, 0.0f);
                    float f16 = (float) i2;
                    float f17 = f16 - abs;
                    path.lineTo(0.0f, f17);
                    float f18 = (float) i;
                    path.quadTo((float) (i / 2), f16 + abs, f18, f17);
                    path.lineTo(f18, 0.0f);
                    path.close();
                }
                return path;
            }
        });
    }

    public int getprewedding_arcPosition() {
        return this.prewedding_arcPosition;
    }

    public void setprewedding_arcPosition(int i) {
        this.prewedding_arcPosition = i;
        prewedding_requiresShapeUpdate();
    }

    public int prewedding_getCropDirection() {
        return this.prewedding_arcHeightPx > 0.0f ? 2 : 1;
    }

    public float getArcHeight() {
        return this.prewedding_arcHeightPx;
    }

    public void prewedding_setArcHeight(float f) {
        this.prewedding_arcHeightPx = f;
        prewedding_requiresShapeUpdate();
    }

    public float prewedding_getArcHeightDp() {
        return pxToDp(this.prewedding_arcHeightPx);
    }

    public void prewedding_setArcHeightDp(float f) {
        prewedding_setArcHeight(dpToPx(f));
    }
}
