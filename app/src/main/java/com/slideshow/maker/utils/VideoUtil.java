package com.slideshow.maker.utils;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import com.arthenica.ffmpegkit.ReturnCode;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class VideoUtil {
    public static void addOverlayImage(Context context, File inputVideo, int resourceId, VideoProcessorListener listener) {

        File outputVideo = new File(context.getExternalFilesDir(Environment.DIRECTORY_MOVIES), "output_video" + System.currentTimeMillis() + ".mp4");

        String inputVideoPath = inputVideo.getAbsolutePath();
        String inputImagePath = createTempImageFile(context, resourceId);
        String outputVideoPath = outputVideo.getAbsolutePath();

        if(inputImagePath == null) {
            listener.onVideoProcessingFailed();
            return;
        }

        String command = "-loglevel error -i " + inputVideoPath + " -i " + inputImagePath +
                " -filter_complex \"[1:v]scale=w=iw*min(1\\,ow/iw):h=ih*min(1\\,oh/ih)[scaled];[0:v][scaled]overlay=(W-w)/2:(H-h)/2\" " +
                "-c:a copy -c:v h264 -pix_fmt yuv420p " + outputVideoPath;

        FFmpegKit.executeAsync(command, session -> {
            if (ReturnCode.isSuccess(session.getReturnCode())) {
                Log.d("VideoProcessor", "Video processing succeeded!");
                new Handler(Looper.getMainLooper()).post(() -> {
                    listener.onVideoProcessed(outputVideo);
                });
            } else {
                Log.e("VideoProcessor", "Video processing failed: " + session.getFailStackTrace());
                new Handler(Looper.getMainLooper()).post(listener::onVideoProcessingFailed);
            }
        });

    }

    public static String createTempImageFile(Context context, int resourceId) {
        if(resourceId == -1){
            return "";
        }
        Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), resourceId);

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

    public interface VideoProcessorListener {
        void onVideoProcessed(File outputVideo);
        void onVideoProcessingFailed();
    }
}