package com.slideshow.maker.model;

public class FrameItem {

    private int imgRes = -1;
    private String imgUrl = null;

    // Constructor cho resource ID
    public FrameItem(int imgRes) {
        this.imgRes = imgRes;
    }

    // Constructor cho URL
    public FrameItem(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    // Getter cho resource
    public int getImgRes() {
        return imgRes;
    }

    // Getter cho URL
    public String getImgUrl() {
        return imgUrl;
    }

    // Kiểm tra xem là URL hay resource
    public boolean isFromUrl() {
        return imgUrl != null;
    }
}
