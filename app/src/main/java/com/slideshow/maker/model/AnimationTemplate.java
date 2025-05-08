package com.slideshow.maker.model;

public class AnimationTemplate {
    private int id;
    private String name;
    private String framePath;      // Resource ID của GIF frame (Drawable ID)
    private String musicPath;  // Đường dẫn đến file âm thanh
    private int previewImageRes;   // Resource ID của hình ảnh preview

    // Constructor
    public AnimationTemplate(int id, String name, String framePath, String musicPath, int previewImageRes) {
        this.id = id;
        this.name = name;
        this.framePath = framePath;
        this.musicPath = musicPath;
        this.previewImageRes = previewImageRes;
    }



    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getFramePath() {
        return framePath;
    }

    public String getMusicPath() {
        return musicPath;
    }

    public int getPreviewImageRes() {
        return previewImageRes;
    }
}
