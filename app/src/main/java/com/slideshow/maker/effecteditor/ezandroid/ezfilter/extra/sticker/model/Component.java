package com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.sticker.model;

import java.io.Serializable;
import java.util.List;


public class Component implements Serializable {

    private static final long serialVersionUID = 1L;


    public String src;


    public int duration;


    public TextureAnchor textureAnchor;


    public int width;


    public int height;

    @Override
    public String toString() {
        return "Component{" +
                "src='" + src + '\'' +
                ", length=" + length +
                '}';
    }


    public int length;


    public List<String> resources;
}
