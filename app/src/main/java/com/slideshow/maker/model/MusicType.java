package com.slideshow.maker.model;

public class MusicType {
    private int imgMusic;
    private String nameMusic;
    private String type;
    private int pos;
    private String url;

    public MusicType(int imgMusic, String nameMusic, String type, int pos) {
        this.imgMusic = imgMusic;
        this.nameMusic = nameMusic;
        this.type = type;
        this.pos = pos;
        this.url = null;
    }

    public MusicType(int imgMusic, String nameMusic, String type, int pos, String url) {
        this.imgMusic = imgMusic;
        this.nameMusic = nameMusic;
        this.type = type;
        this.pos = pos;
        this.url = url;
    }

    public int getImgMusic() {
        return imgMusic;
    }

    public void setImgMusic(int imgMusic) {
        this.imgMusic = imgMusic;
    }

    public String getNameMusic() {
        return nameMusic;
    }

    public void setNameMusic(String nameMusic) {
        this.nameMusic = nameMusic;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getPos() {
        return pos;
    }

    public void setPos(int pos) {
        this.pos = pos;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
