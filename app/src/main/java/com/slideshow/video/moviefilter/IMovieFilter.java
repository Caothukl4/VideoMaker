package com.slideshow.video.moviefilter;

import com.slideshow.video.PhotoMovie;
import com.slideshow.video.opengl.FboTexture;


public interface IMovieFilter {
    void doFilter(PhotoMovie photoMovie, int elapsedTime, FboTexture inputTexture, FboTexture outputTexture);
    void release();
}
