package com.slideshow.maker.model;

public class MusicType {
    public int imgMusic;
    public String nameMusic;
    public String type;
    public int pos;

    public MusicType(int i, String str, String type,int pos) {
        this.imgMusic = i;
        this.nameMusic = str;
        this.type = type;
        this.pos = pos;
    }

    public int getImgMusic() {
        return this.imgMusic;
    }

    public void setImgMusic(int i) {
        this.imgMusic = i;
    }

    public String getNameMusic() {
        return this.nameMusic;
    }

    public void setNameMusic(String str) {
        this.nameMusic = str;
    }
    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }
    public int getPos() {
        return this.pos;
    }

    public void setPos(int pos) {
        this.pos = pos;
    }
}
