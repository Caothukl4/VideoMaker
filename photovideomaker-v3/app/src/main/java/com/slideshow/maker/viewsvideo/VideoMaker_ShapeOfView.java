package com.slideshow.maker.viewsvideo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;

import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;

import com.triple.photo.video.maker.R;

public class VideoMaker_ShapeOfView extends FrameLayout {
    private Bitmap prewedding_clipBitmap;

    public VideoMaker_ClipManager prewedding_clipManager = new VideoMaker_ClipPathManager();
    private final Paint prewedding_clipPaint = new Paint(1);
    private final Path prewedding_clipPath = new Path();
    protected Drawable prewedding_drawable = null;
    protected PorterDuffXfermode prewedding_pdMode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    final Path prewedding_rectView = new Path();
    private boolean prewedding_requiersShapeUpdate = true;

    public void setBackground(Drawable drawable2) {
    }

    public void setBackgroundColor(int i) {
    }

    public void setBackgroundResource(int i) {
    }

    public VideoMaker_ShapeOfView(Context context) {
        super(context);
        init(context, (AttributeSet) null);
    }

    public VideoMaker_ShapeOfView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public VideoMaker_ShapeOfView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        int resourceId;
        this.prewedding_clipPaint.setAntiAlias(true);
        setDrawingCacheEnabled(true);
        setWillNotDraw(false);
        this.prewedding_clipPaint.setColor(-16776961);
        this.prewedding_clipPaint.setStyle(Paint.Style.FILL);
        this.prewedding_clipPaint.setStrokeWidth(1.0f);
        if (Build.VERSION.SDK_INT <= 27) {
            this.prewedding_clipPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            setLayerType(View.LAYER_TYPE_SOFTWARE, this.prewedding_clipPaint);
        } else {
            this.prewedding_clipPaint.setXfermode(this.prewedding_pdMode);
            setLayerType(View.LAYER_TYPE_SOFTWARE, (Paint) null);
        }
        if (attributeSet != null) {
            int[] ShapeOfView = {R.attr.shape_clip_drawable};
            @SuppressLint("ResourceType") TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet,ShapeOfView);
            if (obtainStyledAttributes.hasValue(0) && -1 != (resourceId = obtainStyledAttributes.getResourceId(0, -1))) {
                setDrawable(resourceId);
            }
            obtainStyledAttributes.recycle();
        }
    }


    public float dpToPx(float f) {
        return f * getContext().getResources().getDisplayMetrics().density;
    }


    public float pxToDp(float f) {
        return f / getContext().getResources().getDisplayMetrics().density;
    }


    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            prewedding_requiresShapeUpdate();
        }
    }


    private boolean requiresBitmap() {
        VideoMaker_ClipManager clipManager2 = null;
        return isInEditMode() || (clipManager2 != null && clipManager2.requiresBitmap()) || this.prewedding_drawable != null;
    }

    public void setprewedding_drawable(Drawable drawable2) {
        this.prewedding_drawable = drawable2;
        prewedding_requiresShapeUpdate();
    }

    public void setDrawable(int i) {
        setprewedding_drawable(AppCompatResources.getDrawable(getContext(), i));
    }


    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.prewedding_requiersShapeUpdate) {
            calculateLayout(canvas.getWidth(), canvas.getHeight());
            this.prewedding_requiersShapeUpdate = false;
        }
        if (requiresBitmap()) {
            this.prewedding_clipPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(this.prewedding_clipBitmap, 0.0f, 0.0f, this.prewedding_clipPaint);
        } else if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.prewedding_clipPath, this.prewedding_clipPaint);
        } else {
            canvas.drawPath(this.prewedding_rectView, this.prewedding_clipPaint);
        }
        if (Build.VERSION.SDK_INT <= 27) {
            setLayerType(View.LAYER_TYPE_HARDWARE, (Paint) null);
        }
    }

    private void calculateLayout(int i, int i2) {
        this.prewedding_rectView.reset();
        this.prewedding_rectView.addRect(0.0f, 0.0f, ((float) getWidth()), ((float) getHeight()), Path.Direction.CW);
        VideoMaker_ClipManager clipManager2 = this.prewedding_clipManager;
        if (clipManager2 != null && i > 0 && i2 > 0) {
            clipManager2.setupClipLayout(i, i2);
            this.prewedding_clipPath.reset();
            this.prewedding_clipPath.set(this.prewedding_clipManager.createMask(i, i2));
            if (requiresBitmap()) {
                Bitmap bitmap = this.prewedding_clipBitmap;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.prewedding_clipBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.prewedding_clipBitmap);
                Drawable drawable2 = this.prewedding_drawable;
                if (drawable2 != null) {
                    drawable2.setBounds(0, 0, i, i2);
                    this.prewedding_drawable.draw(canvas);
                } else {
                    canvas.drawPath(this.prewedding_clipPath, this.prewedding_clipManager.getprewedding_paint());
                }
            }
            if (Build.VERSION.SDK_INT > 27) {
                this.prewedding_rectView.op(this.prewedding_clipPath, Path.Op.DIFFERENCE);
            }
            if (Build.VERSION.SDK_INT >= 21 && ViewCompat.getElevation(this) > 0.0f) {
                try {
                    setOutlineProvider(getOutlineProvider());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        postInvalidate();
    }

    public ViewOutlineProvider getOutlineProvider() {
        return new ViewOutlineProvider() {
            public void getOutline(View view, Outline outline) {
                Path shadowConvexPath;
                if (VideoMaker_ShapeOfView.this.prewedding_clipManager != null && !VideoMaker_ShapeOfView.this.isInEditMode() && (shadowConvexPath = VideoMaker_ShapeOfView.this.prewedding_clipManager.getShadowConvexPath()) != null) {
                    try {
                        outline.setConvexPath(shadowConvexPath);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        };
    }

    public void prewedding_setClipPathCreator(VideoMaker_ClipPathManager.ClipPathCreator clipPathCreator) {
        ((VideoMaker_ClipPathManager) this.prewedding_clipManager).setClipPathCreator(clipPathCreator);
        prewedding_requiresShapeUpdate();
    }

    public void prewedding_requiresShapeUpdate() {
        this.prewedding_requiersShapeUpdate = true;
        postInvalidate();
    }
}
