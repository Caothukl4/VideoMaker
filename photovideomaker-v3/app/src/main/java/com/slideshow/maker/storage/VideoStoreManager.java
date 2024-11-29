package com.slideshow.maker.storage;

import com.slideshow.maker.model.VideoModel;
import com.slideshow.maker.storage.data.StorageLocal;
import com.slideshow.maker.utils.EmptyUtils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class VideoStoreManager {

    private static void cleanDirectory(File file) throws IOException {
        if (!file.exists()) {
            return;
        }
        File[] contentFiles = file.listFiles();
        if (contentFiles != null) {
            for (File contentFile : contentFiles) {
                delete(contentFile);
            }
        }
    }

    public static void delete(File file) throws IOException {
        if (file == null) return;
        if (!file.isFile() || !file.exists()) {
            cleanDirectory(file);
        }
        deleteOrThrow(file);
    }

    private static void deleteOrThrow(File file) throws IOException {
        if (file.exists()) {
            boolean isDeleted = file.delete();
            if (!isDeleted) {
                throw new IOException(String.format("File %s can't be deleted", file.getAbsolutePath()));
            }
        }
    }

    public static void saveVideo(VideoModel videoModel) {
        List<VideoModel> list = StorageLocal.get(VideoModel.class.getName());
        if (EmptyUtils.isEmpty(list)) {
            list = new ArrayList<>();
        }
        list.add(0, videoModel);
        StorageLocal.put(VideoModel.class.getName(), list);
    }

    public static List<VideoModel> getListVideo() {
        List<VideoModel> list = StorageLocal.get(VideoModel.class.getName());
        if (EmptyUtils.isEmpty(list)) {
            list = new ArrayList<>();
        }
        return list;
    }

    public static String checkNameVideo(String nameVideo) {
        List<VideoModel> list = StorageLocal.get(VideoModel.class.getName());
        int index = 0;
        if (EmptyUtils.isNotEmpty(list)) {

            for (VideoModel videoModel : list) {
                if (videoModel.getNameVideo().equals(nameVideo)) {
                    index = list.indexOf(videoModel) + 1;
                }
            }
        }
        return (index == 0) ? nameVideo : nameVideo + " (" + index + ")";
    }

    public static void deleteVideo(VideoModel videoToDelete) {
        List<VideoModel> list = StorageLocal.get(VideoModel.class.getName());

        if (list != null && !list.isEmpty()) {
            list.removeIf(video -> video.equals(videoToDelete));
            // Save the updated list back to storage
            StorageLocal.put(VideoModel.class.getName(), list);
        }

    }
}
