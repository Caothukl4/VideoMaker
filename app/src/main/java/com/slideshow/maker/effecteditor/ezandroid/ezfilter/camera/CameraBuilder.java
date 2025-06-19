package com.slideshow.maker.effecteditor.ezandroid.ezfilter.camera;

import android.hardware.Camera;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.EZFilter;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FilterRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment.IFitView;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.IAdjustable;



public class CameraBuilder extends EZFilter.Builder {

    private Camera mCamera;
    private Camera.Size mPreviewSize;

    private CameraInput mCameraInput;

    public CameraBuilder(Camera camera, Camera.Size size) {
        mCamera = camera;
        mPreviewSize = size;
    }

    @Override
    public FBORender getStartPointRender(IFitView view) {
        if (mCameraInput == null) {
            mCameraInput = new CameraInput(view, mCamera, mPreviewSize);
        }
        return mCameraInput;
    }

    @Override
    public float getAspectRatio(IFitView view) {
        return mPreviewSize.height * 1.0f / mPreviewSize.width;
    }

    @Override
    public CameraBuilder addFilter(FilterRender filterRender) {
        return (CameraBuilder) super.addFilter(filterRender);
    }

    @Override
    public <T extends FilterRender & IAdjustable> CameraBuilder addFilter(T filterRender, float progress) {
        return (CameraBuilder) super.addFilter(filterRender, progress);
    }

    @Override
    public CameraBuilder enableRecord(String outputPath, boolean recordVideo, boolean recordAudio) {
        return (CameraBuilder) super.enableRecord(outputPath, recordVideo, recordAudio);
    }
}
