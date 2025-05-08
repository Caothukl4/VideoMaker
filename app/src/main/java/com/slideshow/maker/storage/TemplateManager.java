package com.slideshow.maker.storage;

import android.util.Log;

import com.slideshow.maker.model.TemplateModel;
import com.slideshow.maker.storage.data.StorageLocal;
import com.slideshow.maker.utils.EmptyUtils;

import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class TemplateManager {

    @Inject
    public TemplateManager() {
        // Constructor rỗng cần thiết cho Hilt
    }

    private void cleanDirectory(File file) throws IOException {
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

    public void delete(File file) throws IOException {
        if (file == null) return;
        if (!file.isFile() || !file.exists()) {
            cleanDirectory(file);
        }
        deleteOrThrow(file);
    }

    private void deleteOrThrow(File file) throws IOException {
        if (file.exists()) {
            boolean isDeleted = file.delete();
            if (!isDeleted) {
                throw new IOException(String.format("File %s can't be deleted", file.getAbsolutePath()));
            }
        }
    }

    public static void saveTemplate(TemplateModel templateModel) {
        List<TemplateModel> list = StorageLocal.get(TemplateModel.class.getName());
        if (EmptyUtils.isEmpty(list)) {
            list = new ArrayList<>();
        }
        list.add(0, templateModel);
        StorageLocal.put(TemplateModel.class.getName(), list);
    }


    public static String checkNameTemplate(String nameTemplate) {
        List<TemplateModel> list = StorageLocal.get(TemplateModel.class.getName());
        int index = 0;
        if (EmptyUtils.isNotEmpty(list)) {
            for (TemplateModel templateModel : list) {
                if (templateModel.getTitle().equals(nameTemplate)) {
                    index = list.indexOf(templateModel) + 1;
                }
            }
        }
        return (index == 0) ? nameTemplate : nameTemplate + " (" + index + ")";
    }


    public void updateTemplate(TemplateModel templateToUpdate) {
        List<TemplateModel> list = StorageLocal.get(TemplateModel.class.getName());

        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).getId().equals(templateToUpdate.getId())) {
                    list.set(i, templateToUpdate);
                    break;
                }
            }
            StorageLocal.put(TemplateModel.class.getName(), list);
        }
    }

    public static void deleteTemplate(@NotNull TemplateModel templateToDelete) {
        List<TemplateModel> list = StorageLocal.get(TemplateModel.class.getName());

        if (list != null && !list.isEmpty()) {
            int beforeSize = list.size();
            list.removeIf(template -> template.equals(templateToDelete));
            int afterSize = list.size();
            Log.d("TemplateManager", "Deleted? Before: " + beforeSize + " After: " + afterSize);
            StorageLocal.put(TemplateModel.class.getName(), list);
        }
    }


    @NotNull
    public static List<TemplateModel> getListTemplate() {
        List<TemplateModel> list = StorageLocal.get(TemplateModel.class.getName());
        if (EmptyUtils.isEmpty(list)) {
            list = new ArrayList<>();
        }
        return list;
    }
}