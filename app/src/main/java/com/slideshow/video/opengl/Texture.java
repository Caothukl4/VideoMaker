package com.slideshow.video.opengl;


public interface Texture {
    int getWidth();

    int getHeight();

    void draw(GLESCanvas canvas, int x, int y);

    void draw(GLESCanvas canvas, int x, int y, int w, int h);

    boolean isOpaque();
}
