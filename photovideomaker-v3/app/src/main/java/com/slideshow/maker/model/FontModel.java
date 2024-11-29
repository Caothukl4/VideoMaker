package com.slideshow.maker.model;

public class FontModel {
    private String font;
    private String name;

    public FontModel(String font, String name) {
        this.font = font;
        this.name = name;
    }

    public String getFont() {
        return font;
    }

    public void setFont(String font) {
        this.font = font;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
