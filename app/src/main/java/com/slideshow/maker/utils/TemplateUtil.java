package com.slideshow.maker.utils;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class TemplateUtil {
    private static final String TAG = "TemplateUtil";

    /**
     * Load a resource from the provided android.resource URI
     */
    private static Bitmap loadGifBitmap(Context context, String framePath) {
        try {
            if (framePath.startsWith("http://") || framePath.startsWith("https://")) {
                URL url = new URL(framePath);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.connect();
                InputStream inputStream = connection.getInputStream();
                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                inputStream.close();
                connection.disconnect();
                return bitmap;
            } else if (framePath.startsWith("android.resource://")) {
                Uri uri = Uri.parse(framePath);
                int resourceId = Integer.parseInt(uri.getLastPathSegment());
                return BitmapFactory.decodeResource(context.getResources(), resourceId);
            } else {
                Log.e(TAG, "Unsupported framePath format: " + framePath);
                return null;
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to load GIF/overlay bitmap from path: " + framePath, e);
            return null;
        }
    }


    /**
     * Tạo thumbnail từ video và thêm overlay GIF từ resource URI.
     */
    public static String createThumbnailWithOverlay(Context context, String videoPath, String framePath) {
        try {
            // Extract thumbnail from video
            Bitmap thumbnailBitmap = extractThumbnailFromVideo(videoPath);
            if (thumbnailBitmap == null) {
                Log.e(TAG, "Failed to extract thumbnail from video: " + videoPath);
                return null;
            }

            Bitmap overlayImage = loadGifBitmap(context, framePath);
            if (overlayImage == null) {
                Log.e(TAG, "Failed to load overlay GIF from URI: " + framePath);
                return null;
            }

            // Calculate dimensions for the result image
            int padding = thumbnailBitmap.getWidth() / 10; // Adjust padding as needed
            int resultWidth = thumbnailBitmap.getWidth() + (padding * 2);
            int resultHeight = thumbnailBitmap.getHeight() + (padding * 2);

            // Scale the overlay to match the size of the result image
            Bitmap scaledOverlay = Bitmap.createScaledBitmap(overlayImage, resultWidth, resultHeight, true);

            // Create result bitmap and canvas
            Bitmap resultBitmap = Bitmap.createBitmap(resultWidth, resultHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(resultBitmap);

            // Draw the overlay/frame first as the background
            canvas.drawBitmap(scaledOverlay, 0, 0, null);

            // Draw the thumbnail in the center, inside the frame
            canvas.drawBitmap(thumbnailBitmap, padding, padding, null);

            // Save the result to a file
            return saveBitmapToFile(context, resultBitmap, "template_thumbnail_" + System.currentTimeMillis() + ".png");

        } catch (Exception e) {
            Log.e(TAG, "Error creating thumbnail with overlay", e);
            return null;
        }
    }

    private static String saveBitmapToFile(Context context, Bitmap bitmap, String fileName) {
        File storageDir = getStorageDir(context);
        File file = new File(storageDir, fileName);

        try (FileOutputStream fos = new FileOutputStream(file)) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.flush();
            return file.getAbsolutePath();
        } catch (IOException e) {
            Log.e(TAG, "Error saving image", e);
            return null;
        }
    }
    private static File getStorageDir(Context context) {
        File storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (storageDir == null || !storageDir.exists()) {
            storageDir.mkdirs();
        }
        return storageDir;
    }
    private static Bitmap extractThumbnailFromVideo(String videoPath) throws IOException {
        MediaMetadataRetriever retriever = new MediaMetadataRetriever();
        try {
            retriever.setDataSource(videoPath);
            return retriever.getFrameAtTime(0, MediaMetadataRetriever.OPTION_CLOSEST_SYNC);
        } catch (Exception e) {
            Log.e(TAG, "Failed to extract thumbnail from video", e);
            return null;
        } finally {
            retriever.release();
        }
    }
}
