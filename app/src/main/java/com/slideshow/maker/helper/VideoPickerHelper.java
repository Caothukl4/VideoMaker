package com.slideshow.maker.helper;

import static android.app.Activity.RESULT_OK;
import static com.slideshow.maker.features.photo.ListPhotoActivity.EXTRA_RESULT_ORIGINAL_ENABLE;
import static com.slideshow.maker.features.photo.ListPhotoActivity.EXTRA_RESULT_SELECTION;
import static com.slideshow.maker.features.photo.ListPhotoActivity.EXTRA_RESULT_SELECTION_PATH;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;

import androidx.activity.ComponentActivity;
import androidx.annotation.NonNull;

import com.slideshow.maker.features.photo.ListPhotoActivity;
import com.slideshow.maker.imagepickerlib.model.Video;
import com.slideshow.maker.imagepickerlib.model.VideoPickerConfig;
import com.slideshow.maker.imagepickerlib.ui.videopicker.VideoPickerLauncher;
import com.zhihu.matisse.Matisse;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.utils.PathUtils;

import java.util.ArrayList;
import java.util.List;

public class VideoPickerHelper {

    public static List<Uri> asListOfUri(ArrayList<Video> videoList) {
        List<Uri> uris = new ArrayList<>();
        for (Video item : videoList) {
            uris.add(item.getUri());
        }
        return uris;
    }

    public static List<String> asListOfString(@NonNull Context context, ArrayList<Video> videoList) {
        List<String> paths = new ArrayList<>();
        for (Video item : videoList) {
            paths.add(PathUtils.getPath(context, item.getUri()));
        }
        return paths;
    }

    public static void handleReceiveVideo(@NonNull Class<?> cls, ArrayList<Video> videoList, @NonNull ComponentActivity sender) {
        if (videoList == null || videoList.isEmpty()) return;

        Uri videoUri = videoList.get(0).getUri();
        String videoPath = VideoPickerHelper.getPathFromUri(sender, videoUri);

        Intent intent = new Intent(sender, cls);
        intent.putExtra("uri", videoPath);
        sender.startActivity(intent);
    }


    public static void pick(@NonNull ComponentActivity activity, VideoPickerLauncher launcher) {
        VideoPickerConfig config = new VideoPickerConfig();
        config.setFolderMode(false);
        config.setShowCamera(false);
        config.setLimitSize(1); // tuỳ chỉnh tối đa số lượng video chọn
        launcher.launch(config);
    }

    public static String getPathFromUri(Context context, Uri uri) {
        String[] projection = { MediaStore.Video.Media.DATA };
        Cursor cursor = context.getContentResolver().query(uri, projection, null, null, null);
        if (cursor != null) {
            int columnIndex = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DATA);
            cursor.moveToFirst();
            String path = cursor.getString(columnIndex);
            cursor.close();
            return path;
        }
        return uri.getPath(); // fallback
    }

}