package com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment;

import android.content.Context;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.RenderPipeline;



public interface IFitView extends IGLEnvironment {

    
    void initRenderPipeline(FBORender startPointRender);

    
    RenderPipeline getRenderPipeline();

    
    void setScaleType(FitViewHelper.ScaleType scaleType);

    
    boolean setAspectRatio(float ratio, int maxWidth, int maxHeight);

    
    boolean setRotate90Degrees(int numOfTimes);

    
    void requestLayout();

    
    int getPreviewWidth();

    
    int getPreviewHeight();

    
    Context getContext();
}
