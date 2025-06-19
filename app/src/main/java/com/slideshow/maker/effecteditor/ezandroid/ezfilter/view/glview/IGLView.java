package com.slideshow.maker.effecteditor.ezandroid.ezfilter.view.glview;

import android.view.Surface;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment.IGLEnvironment;



public interface IGLView {


    int getWidth();


    int getHeight();


    void setSurface(Surface surface);


    void setGLEnvironment(IGLEnvironment render);


    void setRenderMode(int model);
}
