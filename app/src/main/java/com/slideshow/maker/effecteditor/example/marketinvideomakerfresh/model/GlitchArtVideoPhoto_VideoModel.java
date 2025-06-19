package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.model;


public class GlitchArtVideoPhoto_VideoModel {
    String duration;
    boolean isSelected;
    String videopath;

    public GlitchArtVideoPhoto_VideoModel(boolean z) {
        this.isSelected = z;
    }

    public GlitchArtVideoPhoto_VideoModel() {
        this(false);
    }

    public String getVideopath() {
        return this.videopath;
    }

    public void setVideopath(String str) {
        this.videopath = str;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String getDuration() {
        return this.duration;
    }

    public void setDuration(String str) {
        this.duration = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GlitchArtVideoPhoto_VideoModel) {
            return ((GlitchArtVideoPhoto_VideoModel) obj).getVideopath().equals(getVideopath());
        }
        return false;
    }
}
