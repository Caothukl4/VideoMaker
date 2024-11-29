package com.slideshow.maker.model;

import com.slideshow.video.PhotoMovieFactory;

public class VideoMaker_TransferItem {
    public int imgRes;
    public String name;
    public PhotoMovieFactory.PhotoMovieType type;

    public VideoMaker_TransferItem(int i, String str, PhotoMovieFactory.PhotoMovieType photoMovieType) {
        this.imgRes = i;
        this.name = str;
        this.type = photoMovieType;
    }

    public int getImgRes() {
        return this.imgRes;
    }

    public void setImgRes(int i) {
        this.imgRes = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public PhotoMovieFactory.PhotoMovieType getType() {
        return this.type;
    }

    public void setType(PhotoMovieFactory.PhotoMovieType photoMovieType) {
        this.type = photoMovieType;
    }
}
