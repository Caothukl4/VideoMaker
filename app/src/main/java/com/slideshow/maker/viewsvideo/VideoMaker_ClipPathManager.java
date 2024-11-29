package com.slideshow.maker.viewsvideo;

import android.graphics.Paint;
import android.graphics.Path;

public class VideoMaker_ClipPathManager implements VideoMaker_ClipManager {
    private ClipPathCreator prewedding_createClipPath;
    private final Paint prewedding_paint;
    protected final Path prewedding_path = new Path();

    public interface ClipPathCreator {
        Path createClipPath(int i, int i2);

        boolean requiresBitmap();
    }

    public VideoMaker_ClipPathManager() {
        Paint paint2 = new Paint(1);
        this.prewedding_paint = paint2;
        this.prewedding_createClipPath = null;
        paint2.setColor(-16777216);
        this.prewedding_paint.setStyle(Paint.Style.FILL);
        this.prewedding_paint.setAntiAlias(true);
        this.prewedding_paint.setStrokeWidth(1.0f);
    }

    public Paint getprewedding_paint() {
        return this.prewedding_paint;
    }

    public boolean requiresBitmap() {
        ClipPathCreator clipPathCreator = this.prewedding_createClipPath;
        return clipPathCreator != null && clipPathCreator.requiresBitmap();
    }


    public final Path createClipPath(int i, int i2) {
        ClipPathCreator clipPathCreator = this.prewedding_createClipPath;
        if (clipPathCreator != null) {
            return clipPathCreator.createClipPath(i, i2);
        }
        return null;
    }

    public void setClipPathCreator(ClipPathCreator clipPathCreator) {
        this.prewedding_createClipPath = clipPathCreator;
    }

    public Path createMask(int i, int i2) {
        return this.prewedding_path;
    }

    public Path getShadowConvexPath() {
        return this.prewedding_path;
    }

    public void setupClipLayout(int i, int i2) {
        this.prewedding_path.reset();
        Path createClipPath2 = createClipPath(i, i2);
        if (createClipPath2 != null) {
            this.prewedding_path.set(createClipPath2);
        }
    }
}
