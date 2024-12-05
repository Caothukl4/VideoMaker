package com.slideshow.maker.utils;


import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.os.Environment;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class ImageUtil {

    public static String addOverlayImage(Context context, String baseImagePath, int overlayImageResId) {

        Bitmap baseImage = BitmapFactory.decodeFile(baseImagePath);
        if (baseImage == null) {
            Log.e("ImageProcessor", "Base image not found at: " + baseImagePath);
            return null;
        }

        Bitmap overlayImage = BitmapFactory.decodeResource(context.getResources(), overlayImageResId);

        Bitmap scaledOverlayImage = Bitmap.createScaledBitmap(overlayImage, baseImage.getWidth(), baseImage.getHeight(), false);

        Bitmap resultBitmap = Bitmap.createBitmap(baseImage.getWidth(), baseImage.getHeight(), baseImage.getConfig());

        Canvas canvas = new Canvas(resultBitmap);

        canvas.drawBitmap(baseImage, 0, 0, null);

        canvas.drawBitmap(scaledOverlayImage, 0, 0, null);

        return saveBitmapToFile(context, resultBitmap);
    }

    private static String saveBitmapToFile(Context context, Bitmap bitmap) {

        // Tạo thư mục lưu trữ trong bộ nhớ ngoài
        File storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (!storageDir.exists()) {
            storageDir.mkdirs();
        }

        // Đặt tên file
        String fileName = "overlay_image_" + System.currentTimeMillis() + ".png";
        File file = new File(storageDir, fileName);

        FileOutputStream fos = null;
        try {
            // Mở file output stream để ghi dữ liệu
            fos = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.flush();

            return file.getAbsolutePath();
        } catch (IOException e) {
            Log.e("ImageUtil", "Error saving image", e);
            return null;
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}


