package com.slideshow.maker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.slideshow.maker.model.MediaModel;


import androidx.annotation.NonNull;

import java.util.UUID;

public class TemplateModel implements Parcelable {
    private String id;
    public String title;
    public long createdAt;
    private String duration;
    public String thumbnailPath;
    private String templatePath;

    // Constructor mặc định
    public TemplateModel() {
        this.id = UUID.randomUUID().toString();
        this.title = "";
        this.createdAt = System.currentTimeMillis();
        this.duration = "0";
        this.thumbnailPath = "";
        this.templatePath = "";
    }

    // Constructor không có id (id tự sinh)
    public TemplateModel(String title, long createdAt, String duration, String thumbnailPath, String templatePath) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.createdAt = createdAt;
        this.duration = duration;
        this.thumbnailPath = thumbnailPath;
        this.templatePath = templatePath;
    }

    // Constructor đầy đủ (id do người dùng truyền vào)
    public TemplateModel(String id, String title, long createdAt, String duration, String thumbnailPath, String templatePath) {
        this.id = id;
        this.title = title;
        this.createdAt = createdAt;
        this.duration = duration;
        this.thumbnailPath = thumbnailPath;
        this.templatePath = templatePath;
    }

    // Parcelable constructor
    protected TemplateModel(Parcel in) {
        id = in.readString();
        if (id == null) id = UUID.randomUUID().toString();

        title = in.readString();
        if (title == null) title = "";

        createdAt = in.readLong();

        duration = in.readString();
        if (duration == null) duration = "0";

        thumbnailPath = in.readString();
        if (thumbnailPath == null) thumbnailPath = "";

        templatePath = in.readString();
        if (templatePath == null) templatePath = "";
    }

    public static final Creator<TemplateModel> CREATOR = new Creator<TemplateModel>() {
        @Override
        public TemplateModel createFromParcel(Parcel in) {
            return new TemplateModel(in);
        }

        @Override
        public TemplateModel[] newArray(int size) {
            return new TemplateModel[size];
        }
    };

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(id);
        dest.writeString(title);
        dest.writeLong(createdAt);
        dest.writeString(duration);
        dest.writeString(thumbnailPath);
        dest.writeString(templatePath);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    // Getters & Setters
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getDuration() {
        return duration;
    }

    public String getThumbnailPath() {
        return thumbnailPath;
    }

    public String getTemplatePath() {
        return templatePath;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setThumbnailPath(String thumbnailPath) {
        this.thumbnailPath = thumbnailPath;
    }

    public void setTemplatePath(String templatePath) {
        this.templatePath = templatePath;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TemplateModel that = (TemplateModel) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }


}
