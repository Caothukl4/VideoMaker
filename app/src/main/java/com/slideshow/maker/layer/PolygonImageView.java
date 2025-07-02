package com.slideshow.maker.layer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;

import androidx.annotation.NonNull;

public class PolygonImageView extends View {
    private final Bitmap bitmap;
    private final PointF[] polygon;
    private final Paint debugPaint = new Paint();

    public PolygonImageView(Context context, Bitmap bitmap, PointF[] polygon) {
        super(context);
        this.bitmap = bitmap;
        this.polygon = polygon;

        debugPaint.setColor(0xFFFF0000);
        debugPaint.setStyle(Paint.Style.STROKE);
        debugPaint.setStrokeWidth(2);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        if (bitmap == null || polygon == null || polygon.length < 3) return;

        Path path = new Path();
        path.moveTo(polygon[0].x, polygon[0].y);
        for (int i = 1; i < polygon.length; i++) {
            path.lineTo(polygon[i].x, polygon[i].y);
        }
        path.close();

        canvas.save();
        canvas.clipPath(path);

        canvas.drawBitmap(bitmap, null, new RectF(0, 0, getWidth(), getHeight()), null);

        canvas.restore();

//        Paint linePaint = new Paint();
//        linePaint.setStrokeWidth(5);
//        linePaint.setStyle(Paint.Style.STROKE);
//        linePaint.setAntiAlias(true);
//
//        canvas.drawPath(path, linePaint);
    }

}
