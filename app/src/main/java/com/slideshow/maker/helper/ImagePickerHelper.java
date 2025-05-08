package com.slideshow.maker.helper;

import static android.app.Activity.RESULT_OK;
import static com.slideshow.maker.features.photo.ListPhotoActivity.EXTRA_RESULT_ORIGINAL_ENABLE;
import static com.slideshow.maker.features.photo.ListPhotoActivity.EXTRA_RESULT_SELECTION;
import static com.slideshow.maker.features.photo.ListPhotoActivity.EXTRA_RESULT_SELECTION_PATH;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.ComponentActivity;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

import com.slideshow.maker.features.photo.ListPhotoActivity;
import com.slideshow.maker.imagepickerlib.model.Image;
import com.slideshow.maker.imagepickerlib.model.ImagePickerConfig;
import com.slideshow.maker.imagepickerlib.ui.imagepicker.ImagePickerLauncher;
import com.zhihu.matisse.Matisse;
import com.zhihu.matisse.internal.utils.PathUtils;

import java.util.ArrayList;
import java.util.List;

public class ImagePickerHelper {

    public static List<Uri> asListOfUri(ArrayList<Image> imageList) {
        List<Uri> uris = new ArrayList<>();
        for (Image item : imageList) {
            uris.add(item.getUri());
        }
        return uris;
    }

    public static List<String> asListOfString(@NonNull Context context, ArrayList<Image> imageList) {
        List<String> paths = new ArrayList<>();
        for (Image item : imageList) {
            paths.add(PathUtils.getPath(context, item.getUri()));
        }
        return paths;
    }

    static public void handleReceiveImage(@NonNull Class<?> cls, ArrayList<Image> imageList, @NonNull ComponentActivity sender) {
        Intent result = new Intent();
        ArrayList<Uri> selectedUris = new ArrayList<>(asListOfUri(imageList));
//        ArrayList<Uri> selectedUris = (ArrayList<Uri>) mSelectedCollection.asListOfUri();
        result.putParcelableArrayListExtra(EXTRA_RESULT_SELECTION, selectedUris);
        ArrayList<String> selectedPaths = new ArrayList<>(asListOfString(sender, imageList));
//        ArrayList<String> selectedPaths = (ArrayList<String>) mSelectedCollection.asListOfString();
        result.putStringArrayListExtra(EXTRA_RESULT_SELECTION_PATH, selectedPaths);
        result.putExtra(EXTRA_RESULT_ORIGINAL_ENABLE, true); // result.putExtra(EXTRA_RESULT_ORIGINAL_ENABLE, mOriginalEnable);
        ArrayList<String> arrayList = (ArrayList) Matisse.obtainPathResult(result);
        if (sender.getIntent().hasExtra(ListPhotoActivity.class.getName())) {
            sender.setResult(RESULT_OK, result);
            sender.finish();
        } else {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(ListPhotoActivity.class.getName(), arrayList);
            Intent intent = new Intent(sender, cls);
            intent.putExtras(bundle);
            sender.startActivity(intent);
        }
    }

    static public ImagePickerConfig pick(@NonNull ComponentActivity activity, ImagePickerLauncher launcher) {
        ImagePickerConfig config = new ImagePickerConfig();
        config.setFolderMode(false);
        config.setShowCamera(false);
        config.setLimitSize(30);
        launcher.launch(config);

        return config;
    }
    static public ImagePickerConfig pickTp(@NonNull ComponentActivity activity, ImagePickerLauncher launcher, int musicDurationInSec) {
        int imageDisplayTimeInSec = 2000;
        ImagePickerConfig config = new ImagePickerConfig();
        config.setFolderMode(false);
        config.setShowCamera(false);
        config.setMultipleMode(true);
        config.setMusicDurationInSeconds(musicDurationInSec);
        config.setImageDisplayTimeInSeconds(imageDisplayTimeInSec);


        launcher.launcher(config);
        return config;
    }
    static public void picker(@NonNull ComponentActivity activity, ImagePickerLauncher launcher, int remainingCount) {
        ImagePickerConfig config = new ImagePickerConfig();
        config.setFolderMode(false);
        config.setShowCamera(false);
        config.setLimitSize(remainingCount); // Giới hạn số lượng ảnh có thể chọn thêm
        launcher.launch(config);
}

}
