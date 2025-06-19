package com.slideshow.maker;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.Log;

import androidx.core.content.ContextCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;

import com.slideshow.maker.features.home.HomeActivityV2;
import com.triple.photo.video.maker.R;

import java.util.concurrent.TimeUnit;

public class Util {
    public static final String TAG_IMAGE = "image";
    public static Bitmap getBitmapFromDrawable(Context context, int i, boolean z, int i2) {
        if (HomeActivityV2.SDKVER) {
            Drawable drawable = ContextCompat.getDrawable(context, i);
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }


            if ((drawable instanceof VectorDrawableCompat) || (drawable instanceof VectorDrawable)) {
                Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                if (z) {
                    drawable.setBounds(10, 10, canvas.getWidth() - 10, canvas.getHeight() - 10);
                } else {
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                }
                drawable.draw(canvas);
                return createBitmap;
            }
            if(drawable.getIntrinsicWidth() > 0 || drawable.getIntrinsicHeight() > 0) {
                Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                if (z) {
                    drawable.setBounds(10, 10, canvas.getWidth() - 10, canvas.getHeight() - 10);
                } else {
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                }
                drawable.draw(canvas);
                return createBitmap;
            }
            throw new IllegalArgumentException("unsupported drawable type");
        } else if (i2 == 1) {
            return BitmapFactory.decodeResource(context.getResources(), R.drawable.rsz_cut_1);
        } else {
            if (i2 == 2) {
                return BitmapFactory.decodeResource(context.getResources(), R.drawable.rsz_cut_2);
            }
            if (i2 == 3) {
                return BitmapFactory.decodeResource(context.getResources(), R.drawable.scrollbar_thumb_new);
            }
            return null;
        }
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        Bitmap bitmap = null;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if(bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        if (drawable == null || drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        } else {
            bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmap);
        if (drawable != null) {
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
        }
        return bitmap;
    }
    public static boolean isShowLog = true;
    public static String CONTENT_PROVIDER_AUTHORITY = "true";

    public static void log(String str, String str2) {
        if (isShowLog) {
            Log.e(str, str2);
        }
    }

    public static float calculateProgress(String str, float f) {
        try {
            Log.e("String", str);
            String trim = str.trim();
            int indexOf = trim.indexOf("time=");
            if (indexOf != -1) {
                int i = indexOf + 5;
                float seconds = (float) TimeUnit.MILLISECONDS.toSeconds((long) f);
                String hrs = trim.substring(i, i + 2);
                String mins = trim.substring(i + 3, i + 5);
                String sec = trim.substring(i + 6, i + 8);
                String milisec = trim.substring(i + 9, i + 11);
                Log.e("here", "hrs: " + hrs + "mins: " + mins + "sec: " + sec + " milisec: " + milisec);
                float parseFloat = (Float.parseFloat(hrs) * 3600.0f) + (Float.parseFloat(mins) * 60.0f) + Float.parseFloat(sec) + (Float.parseFloat(milisec) / 1000.0f);
                float f2 = (parseFloat / seconds) * 100.0f;
                Log.i("percent pro ", "" + f2 + " " + seconds + " " + parseFloat);
                Log.e("con_progress", String.valueOf(f2));
                return f2;
            }
        } catch (Exception unused) {
        }
        return 0.0f;
    }

    public static int getProgressPercentage(int i, int i2) {
        int i3 = (i * 100) / i2;
        if (i3 >= 100) {
            return 100;
        }
        return i3;
    }
}
