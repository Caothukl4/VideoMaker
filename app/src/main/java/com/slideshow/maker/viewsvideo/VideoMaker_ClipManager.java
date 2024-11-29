package com.slideshow.maker.viewsvideo;

import android.graphics.Paint;
import android.graphics.Path;

public interface VideoMaker_ClipManager {
    Path createMask(int i, int i2);

    Paint getprewedding_paint();

    Path getShadowConvexPath();

    boolean requiresBitmap();

    void setupClipLayout(int i, int i2);
}
