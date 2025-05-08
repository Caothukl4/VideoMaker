package com.slideshow.maker.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;

import com.slideshow.maker.VideoMakerApp;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.FileChannel;

public class FileUtils {

    public static File getVideoDir() {
        return new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath() + File.separator + "triple_maker");
    }


    public static File moveFileNew(File srcFileOrDirectory) {
        try {
            Context context = VideoMakerApp.getInstance().getApplicationContext();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                String fileNameSave = srcFileOrDirectory.getName();

                if (fileNameSave.trim().toLowerCase().contains(".jpg") || fileNameSave.trim().toLowerCase().contains(".png")) {
                    return saveImageToMediaStore(context, srcFileOrDirectory);
                } else {
                    return saveVideoToMediaStore(context, srcFileOrDirectory);
                }
            } else {
                File fileDir = getVideoDir();
                if (!fileDir.exists()) {
                    fileDir.mkdirs();
                }
                String fileName = srcFileOrDirectory.getName();
//            if (fileName.contains(".")) {
//                String[] data = fileName.split("\\.");
//                fileName = data[data.length - 1].trim();
//            }
                File newFile = new File(getVideoDir(), "user_" + fileName);
                System.out.println("moveFileNew_srcFileOrDirectory" + fileName);
                if (newFile.exists() && newFile.length() > 0) {
                    System.out.println("moveFileNew" + newFile.length());
                    return newFile;
                }
                if (!newFile.exists()) {
                    FileChannel outputChannel = new FileOutputStream(newFile).getChannel();
                    FileChannel inputChannel = new FileInputStream(srcFileOrDirectory).getChannel();
                    inputChannel.transferTo(0, inputChannel.size(), outputChannel);
                    inputChannel.close();
                    if (srcFileOrDirectory.exists()) {
                        System.out.println("srcFileOrDirectory" + "Delete" + srcFileOrDirectory.getAbsolutePath());
                        boolean deleted = srcFileOrDirectory.delete();
                        System.out.println("File deleted: " + deleted);

                    }
                    return newFile;
                }

//                File image = new File(fileDir.getAbsolutePath(), fileName);
//                FileOutputStream outputStream = null;
//                InputStream inputStream = null;
//                try {
//                    outputStream = new FileOutputStream(image);
//                    inputStream = new FileInputStream(srcFileOrDirectory);
//                    byte[] buffer = new byte[4 * 1024]; // Kích thước buffer
//                    int bytesRead;
//                    while ((bytesRead = inputStream.read(buffer)) != -1) {
//                        outputStream.write(buffer, 0, bytesRead);
//                    }
//                    outputStream.flush();
//                    String path = image.getAbsolutePath();
//                    System.out.println("PATH" + path);
//                } catch (IOException e) {
//                    e.printStackTrace();
//                } finally {
//                    if (inputStream != null) {
//                        inputStream.close();
//                    }
//                    if (outputStream != null) {
//                        outputStream.close();
//                    }
//                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Error handling if file creation fails
        }
        return null;
    }

    private static File saveVideoToMediaStore(Context context, File srcFileOrDirectory) {
        try {
            // Get the content resolver
            String fileName = srcFileOrDirectory.getName().replace(".mp4", "");

            ContentResolver resolver = context.getContentResolver();

            // Create ContentValues to describe the image
            ContentValues contentValues = new ContentValues();
            contentValues.put(MediaStore.Video.Media.DISPLAY_NAME, fileName); // File name
            contentValues.put(MediaStore.Video.Media.MIME_TYPE, "video/mp4"); // MIME type
            contentValues.put(MediaStore.Video.Media.RELATIVE_PATH, Environment.DIRECTORY_MOVIES + "/triple_maker/"); // Directory

            // Insert the image into the MediaStore
            Uri uri = resolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);

            Log.e("ImageUtils", "Failed to insert image into MediaStore.1");
            if (uri == null) {
                Log.e("ImageUtils", "Failed to insert image into MediaStore.");
                return null;
            }

            // Open an OutputStream to the newly created MediaStore entry
            OutputStream outputStream = resolver.openOutputStream(uri);

            if (outputStream == null) {
                Log.e("ImageUtils", "Failed to open output stream to MediaStore.");
                return null;
            }

            // Open the input stream from the original file
            FileInputStream inputStream = new FileInputStream(srcFileOrDirectory.getAbsolutePath());

            // Copy the image data from input stream to output stream
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, bytesRead);
            }

            // Close streams
            inputStream.close();
            outputStream.close();
            if (srcFileOrDirectory.exists()) {
                boolean deleted = srcFileOrDirectory.delete();
                Log.d("FileUtils", "Original file deleted: " + deleted);
            }



            // Optional: Delete the original file after copying
            // File originalFile = new File(imagePath);
            // originalFile.delete();
            System.out.println("XXXXXXXX" + RealPathUtils.getRealPath(context, uri));
            return new File(RealPathUtils.getRealPath(context, uri));
        } catch (IOException e) {
            e.printStackTrace();


        }
        return null;
    }

    private static File saveImageToMediaStore(Context context, File srcFileOrDirectory) {
        try {
            // Get the content resolver
            String fileName = srcFileOrDirectory.getName().replace(".mp4", "");

            ContentResolver resolver = context.getContentResolver();

            // Create ContentValues to describe the image
            ContentValues contentValues = new ContentValues();
            contentValues.put(MediaStore.Images.Media.DISPLAY_NAME, fileName); // File name
            contentValues.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg"); // MIME type
            contentValues.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/triple_maker/"); // Directory

            // Insert the image into the MediaStore
            Uri uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            Log.e("ImageUtils", "Failed to insert image into MediaStore.1");
            if (uri == null) {
                Log.e("ImageUtils", "Failed to insert image into MediaStore.");
                return null;
            }
            // Open an OutputStream to the newly created MediaStore entry
            OutputStream outputStream = resolver.openOutputStream(uri);

            if (outputStream == null) {
                Log.e("ImageUtils", "Failed to open output stream to MediaStore.");
                return null;
            }

            // Open the input stream from the original file
            FileInputStream inputStream = new FileInputStream(srcFileOrDirectory.getAbsolutePath());

            // Copy the image data from input stream to output stream
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, bytesRead);
            }

            // Close streams
            inputStream.close();
            outputStream.close();

            // Optional: Delete the original file after copying
            // File originalFile = new File(imagePath);
            // originalFile.delete();
            System.out.println("XXXXXXXX" + RealPathUtils.getRealPath(context, uri));
            return new File(RealPathUtils.getRealPath(context, uri));
        } catch (IOException e) {
            e.printStackTrace();


        }
        return null;
    }
}
