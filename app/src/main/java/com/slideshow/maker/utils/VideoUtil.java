package com.slideshow.maker.utils;
import static com.applovin.sdk.AppLovinSdkUtils.runOnUiThread;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.FragmentContainer;
import androidx.fragment.app.FragmentContainerView;

import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import com.arthenica.ffmpegkit.FFprobeKit;
import com.arthenica.ffmpegkit.MediaInformation;
import com.arthenica.ffmpegkit.MediaInformationSession;
import com.arthenica.ffmpegkit.ReturnCode;
import com.slideshow.maker.Activitie.MovieActivity;
import com.triple.photo.video.maker.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class VideoUtil {
    public static void addOverlayImage(Context context, File inputVideo, int resourceId, float width, float height, VideoProcessorListener listener, FragmentContainerView fragmentProcessing) {

        File outputVideo = new File(context.getExternalFilesDir(Environment.DIRECTORY_MOVIES), "output_video" + System.currentTimeMillis() + ".mp4");

        String inputVideoPath = inputVideo.getAbsolutePath();
        String inputImagePath = createTempImageFile(context, resourceId);
        String outputVideoPath = outputVideo.getAbsolutePath();
        long totalDurationMS=getVideoDuration(inputVideo.getPath());
        View fragmentRoot = fragmentProcessing.getRootView();
        ProgressBar progressBar = fragmentRoot.findViewById(R.id.progressBar);
//        progressBar.setProgress(0);
        TextView textViewPercentage = fragmentRoot.findViewById(R.id.tvProgress);
        if(inputImagePath == null) {
            listener.onVideoProcessingFailed();
//            Log.e("VideoProcessor", "Video processing failed Image Path null");
            Toast.makeText(context,"Video processing failed Image Path null",Toast.LENGTH_SHORT);
            return;
        }
        // Resize the image to a suitable size before passing it to FFmpeg
        try {
            int intWidth = Math.round(width);  // Rounds 3.7 to 4
            int intHeight = Math.round(height);  // Rounds 3.7 to 4

            resizeImage(context, inputImagePath, intWidth, intHeight); // Resize to 640x360 or any other desired size
        } catch (IOException e) {
            Log.e("VideoProcessor", "Error resizing image: " + e.getMessage());
            Toast.makeText(context,"Video processing ErrorResizingImage",Toast.LENGTH_SHORT);
            listener.onVideoProcessingFailed();
            return;
        }
        // Create FFmpeg command with resized image
        String command = "-loglevel error -i " + inputVideoPath + " -i " + inputImagePath +
                " -filter_complex \"[0:v][1:v]overlay=(W-w)/2:(H-h)/2\" " +
                "-c:a copy -c:v mpeg4 -qscale:v 2 " + outputVideoPath;
        FFmpegKit.executeAsync(command, session -> {
            if (ReturnCode.isSuccess(session.getReturnCode())) {
                Log.d("VideoProcessor", "Video processing succeeded!");
                new Handler(Looper.getMainLooper()).post(() -> {
                    listener.onVideoProcessed(outputVideo);
                });
            } else {
                Log.e("VideoProcessor", "Video processing failed: " + session.getFailStackTrace());
                Toast.makeText(context,"Video processing VideoProcessingFailed",Toast.LENGTH_SHORT);
                new Handler(Looper.getMainLooper()).post(listener::onVideoProcessingFailed);
            }
        },log -> {},statistics -> {
            double timeMii=statistics.getTime();
            if(totalDurationMS>0)
            {  runOnUiThread(() -> {
                int progress = 51 + (int)((timeMii * 49) / totalDurationMS);
                if(progress>100) progress=100;
                textViewPercentage.setText(String.valueOf(progress)+" %");
                progressBar.setProgress(progress);
            });
            }
        });

    }
    public static long getVideoDuration(String videoPath)
    {
        MediaInformationSession informationSession= FFprobeKit.getMediaInformation(videoPath);
        MediaInformation information=informationSession.getMediaInformation();
        if(information!=null&&information.getDuration()!=null)
        {
            float duratioSeconds=Float.parseFloat(information.getDuration());
            return (long) duratioSeconds*1000;
        }
        return 0;
    }
    /**
     * Resize the image to a specific width and height before overlay.
     */
    private static void resizeImage(Context context, String imagePath, int targetWidth, int targetHeight) throws IOException {
        // Create a new bitmap from the original image
        Bitmap bitmap = BitmapFactory.decodeFile(imagePath);

        // Resize the bitmap
        Bitmap resizedBitmap = Bitmap.createScaledBitmap(bitmap, targetWidth, targetHeight, true);

        // Save the resized image back to the file
        FileOutputStream outStream = new FileOutputStream(imagePath);
        resizedBitmap.compress(Bitmap.CompressFormat.PNG, 100, outStream);
        outStream.close();
    }
    private static String createTempImageFile(Context context, int resourceId) {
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