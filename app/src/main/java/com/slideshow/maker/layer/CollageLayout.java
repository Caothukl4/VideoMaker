package com.slideshow.maker.layer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.List;

public class CollageLayout {
    public int[][] exceptionIndexForShapes = null;
    boolean isScalable = false;
    public List<MaskPair> maskPairList = new ArrayList();
    int porterDuffClearBorderIntex = -1;
    public List shapeList;
    public boolean useLine = true;

    public CollageLayout() {
    }

    public CollageLayout(List list) {
        this.shapeList = list;
    }

    public int getClearIndex() {
        return this.porterDuffClearBorderIntex;
    }

    public int[] getexceptionIndex(int i) {
        int[][] iArr = this.exceptionIndexForShapes;
        if (iArr == null || i >= iArr.length || i < 0) {
            return null;
        }
        return iArr[i];
    }

    public void setClearIndex(int i) {
        if (i >= 0 && i < this.shapeList.size()) {
            this.porterDuffClearBorderIntex = i;
        }
    }
    private Bitmap centerCropBitmap(Bitmap originalBitmap, int targetWidth, int targetHeight) {
        if (originalBitmap == null) {
            return null;
        }

        int originalWidth = originalBitmap.getWidth();
        int originalHeight = originalBitmap.getHeight();

        if (targetWidth >= originalWidth && targetHeight >= originalHeight) {
            return originalBitmap;
        }

        int cropWidth = Math.min(targetWidth, originalWidth);
        int cropHeight = Math.min(targetHeight, originalHeight);

        int startX = (originalWidth - cropWidth) / 2;
        int startY = (originalHeight - cropHeight) / 2;

        return Bitmap.createBitmap(originalBitmap, startX, startY, cropWidth, cropHeight);
    }

    private Bitmap centerCropBitmapWithRatio(Bitmap originalBitmap, int targetWidth, int targetHeight) {
        if (originalBitmap == null) {
            return null;
        }

        int originalWidth = originalBitmap.getWidth();
        int originalHeight = originalBitmap.getHeight();

        float targetRatio = (float) targetWidth / targetHeight;
        float originalRatio = (float) originalWidth / originalHeight;

        int cropWidth, cropHeight;

        if (originalRatio > targetRatio) {
            cropHeight = originalHeight;
            cropWidth = (int) (cropHeight * targetRatio);
        } else {
            cropWidth = originalWidth;
            cropHeight = (int) (cropWidth / targetRatio);
        }

        int startX = (originalWidth - cropWidth) / 2;
        int startY = (originalHeight - cropHeight) / 2;

        // Crop bitmap
        Bitmap croppedBitmap = Bitmap.createBitmap(originalBitmap, startX, startY, cropWidth, cropHeight);

        if (cropWidth != targetWidth || cropHeight != targetHeight) {
            Bitmap scaledBitmap = Bitmap.createScaledBitmap(croppedBitmap, targetWidth, targetHeight, true);
            if (croppedBitmap != originalBitmap) {
                croppedBitmap.recycle();
            }
            return scaledBitmap;
        }

        return croppedBitmap;
    }

    public View createCollageView(Context context, List<Bitmap> bitmaps) {
        FrameLayout rootLayout = new FrameLayout(context);
        rootLayout.setBackgroundColor(Color.BLACK);

        if (shapeList != null && !shapeList.isEmpty()) {
            for (int i = 0; i < shapeList.size() && i < bitmaps.size(); i++) {
                Object shapeObj = shapeList.get(i);
                Bitmap bitmap = bitmaps.get(i);

                Log.d("CollageLayout", "Shape " + i + ": shapeObj=" + shapeObj +
                        (shapeObj instanceof MyShape ?
                                (" width=" + ((MyShape) shapeObj).getWidth() +
                                        " height=" + ((MyShape) shapeObj).getHeight() +
                                        " x=" + ((MyShape) shapeObj).getX() +
                                        " y=" + ((MyShape) shapeObj).getY()) : ""));

                if (shapeObj instanceof MyShape) {
                    MyShape shape = (MyShape) shapeObj;

                    ImageView imageView = new ImageView(context);

                    Bitmap croppedBitmap = centerCropBitmapWithRatio(bitmap,
                            (int) shape.getWidth(), (int) shape.getHeight());

                    Bitmap finalBitmap = applyMaskIfExists(croppedBitmap, i, context);
                    imageView.setImageBitmap(finalBitmap);

                    FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                            (int) shape.getWidth(),
                            (int) shape.getHeight());
                    params.leftMargin = (int) shape.getX();
                    params.topMargin = (int) shape.getY();

                    imageView.setScaleType(ImageView.ScaleType.MATRIX);
                    imageView.setLayoutParams(params);

                    rootLayout.addView(imageView);

                } else if (shapeObj instanceof PointF[]) {
                    PointF[] polygon = (PointF[]) shapeObj;

                    StringBuilder sb = new StringBuilder();
                    sb.append("Polygon ").append(i).append(": ");
                    for (PointF p : polygon) {
                        sb.append(String.format("(%.1f,%.1f) ", p.x, p.y));
                    }
                    Log.d("CollageLayout", sb.toString());

                    RectF bounds = calculatePolygonBounds(polygon);
                    Log.d("CollageLayout", "Bounds polygon " + i + ": " + bounds.toString());

                    PointF[] offsetPolygon = offsetPolygon(polygon, bounds);

                    Bitmap croppedBitmap = centerCropBitmapWithRatio(bitmap,
                            (int) bounds.width(), (int) bounds.height());

                    Bitmap finalBitmap = applyMaskIfExists(croppedBitmap, i, context);

                    PolygonImageView polygonView = new PolygonImageView(context, finalBitmap, offsetPolygon);

                    FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                            (int) bounds.width(), (int) bounds.height());
                    params.leftMargin = (int) bounds.left;
                    params.topMargin = (int) bounds.top;
                    polygonView.setLayoutParams(params);
                    rootLayout.addView(polygonView);

                } else {
                    Log.w("CollageLayout", "Unknown shape object type: " + shapeObj.getClass().getName());
                }
            }

        } else if (maskPairList != null && !maskPairList.isEmpty()) {
            int width = 300;
            int height = 300;

            for (int i = 0; i < maskPairList.size() && i < bitmaps.size(); i++) {
                Bitmap bitmap = bitmaps.get(i);

                ImageView imageView = new ImageView(context);

                Bitmap croppedBitmap = centerCropBitmapWithRatio(bitmap, width, height);
                Bitmap maskedBitmap = applyMaskIfExists(croppedBitmap, i, context);
                imageView.setImageBitmap(maskedBitmap);

                FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(width, height);
                params.leftMargin = 50 * i;
                params.topMargin = 50 * i;

                imageView.setScaleType(ImageView.ScaleType.MATRIX);
                imageView.setLayoutParams(params);

                rootLayout.addView(imageView);
            }
        }
        return rootLayout;
    }

    private Bitmap applyMaskIfExists(Bitmap originalBitmap, int shapeIndex, Context context) {
        if (maskPairList == null || maskPairList.isEmpty()) {
            return originalBitmap;
        }

        for (MaskPair maskPair : maskPairList) {
            if (maskPair.index == shapeIndex) {
                Log.d("CollageLayout", "Applying mask " + maskPair.id + " to shape " + shapeIndex);
                return applyMask(originalBitmap, maskPair.id, context);
            }
        }

        return originalBitmap;
    }

    private Bitmap applyMask(Bitmap originalBitmap, int maskResourceId, Context context) {
        try {
            Drawable maskDrawable = ContextCompat.getDrawable(context, maskResourceId);
            if (maskDrawable == null) {
                Log.w("CollageLayout", "Cannot load mask resource: " + maskResourceId);
                return originalBitmap;
            }

            Bitmap maskBitmap = drawableToBitmap(maskDrawable, originalBitmap.getWidth(), originalBitmap.getHeight());

            Bitmap result = Bitmap.createBitmap(originalBitmap.getWidth(), originalBitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(result);

            canvas.drawBitmap(originalBitmap, 0, 0, null);

            Paint maskPaint = new Paint();
            maskPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(maskBitmap, 0, 0, maskPaint);

            return result;

        } catch (Exception e) {
            Log.e("CollageLayout", "Error applying mask", e);
            return originalBitmap;
        }
    }

    private Bitmap drawableToBitmap(Drawable drawable, int width, int height) {
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return bitmap;
    }
    private RectF calculatePolygonBounds(PointF[] polygon) {
        float left = Float.MAX_VALUE, top = Float.MAX_VALUE;
        float right = Float.MIN_VALUE, bottom = Float.MIN_VALUE;
        for (PointF p : polygon) {
            if (p.x < left) left = p.x;
            if (p.y < top) top = p.y;
            if (p.x > right) right = p.x;
            if (p.y > bottom) bottom = p.y;
        }
        return new RectF(left, top, right, bottom);
    }
    private PointF[] offsetPolygon(PointF[] polygon, RectF bounds) {
        PointF[] result = new PointF[polygon.length];
        for (int i = 0; i < polygon.length; i++) {
            result[i] = new PointF(
                    polygon[i].x - bounds.left,
                    polygon[i].y - bounds.top);
        }
        return result;
    }
}
