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

    static public void pick(@NonNull ComponentActivity activity, ImagePickerLauncher launcher) {
        ImagePickerConfig config = new ImagePickerConfig();
        config.setFolderMode(false);
        config.setShowCamera(false);
        config.setLimitSize(30);
//        val config = ImagePickerConfig(
//                isFolderMode = true,
//                isShowCamera = true,
//                limitSize = 10,
//                selectedIndicatorType = IndicatorType.NUMBER,
//                rootDirectory = RootDirectory.DCIM,
//                subDirectory = "Image Picker",
//                folderGridCount = GridCount(2, 4),
//                imageGridCount = GridCount(3, 5),
//                customColor = CustomColor(
//                        background = "#000000",
//                        statusBar = "#000000",
//                        toolbar = "#212121",
//                        toolbarTitle = "#FFFFFF",
//                        toolbarIcon = "#FFFFFF",
//                        ),
//                customMessage = CustomMessage(
//                        reachLimitSize = "You can only select up to 10 images.",
//                        noImage = "No image found.",
//                        noPhotoAccessPermission = "Please allow permission to access photos and media.",
//                        noCameraPermission = "Please allow permission to access camera."
//                ),
//                customDrawable = CustomDrawable(
//                        cameraIcon = R.drawable.ic_camera,
//                        selectAllIcon = R.drawable.ic_select_all,
//                        unselectAllIcon = R.drawable.ic_unselect_all,
//                        loadingImagePlaceholder = R.drawable.img_loading_placeholder
//                ),
//                // see more options below
//        )
        launcher.launch(config);
        // Origin
//        Matisse
//                .from(activity)
//                .choose(MimeType.ofImage(), false)
//                .showSingleMediaType(true)
//                .theme(R.style.Matisse_Dracula)
//                .countable(true)
//                .maxSelectable(30) // Ok
//                .restrictOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED)
//                .thumbnailScale(0.85f)
//                .imageEngine(new GlideEngine())
//                .showPreview(false)
//                .forResult(intent, 100);
    }

}
