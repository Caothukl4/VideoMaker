package com.slideshow.maker.effecteditor.ezandroid.ezfilter.camera;

import android.annotation.TargetApi;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.util.Size;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.EZFilter;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FilterRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment.IFitView;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.IAdjustable;



@TargetApi(Build.VERSION_CODES.LOLLIPOP)
public class Camera2Builder extends EZFilter.Builder {

    private CameraDevice mCameraDevice;
    private Size mPreviewSize;

    private Camera2Input mCamera2Input;

    public Camera2Builder(CameraDevice camera2, Size size) {
        mCameraDevice = camera2;
        mPreviewSize = size;
    }

    @Override
    public FBORender getStartPointRender(IFitView view) {
        if (mCamera2Input == null) {
            mCamera2Input = new Camera2Input(view, mCameraDevice, mPreviewSize);
        }
        return mCamera2Input;
    }

    @Override
    public float getAspectRatio(IFitView view) {
        return mPreviewSize.getHeight() * 1.0f / mPreviewSize.getWidth();
    }

    @Override
    public Camera2Builder addFilter(FilterRender filterRender) {
        return (Camera2Builder) super.addFilter(filterRender);
    }

    @Override
    public <T extends FilterRender & IAdjustable> Camera2Builder addFilter(T filterRender, float progress) {
        return (Camera2Builder) super.addFilter(filterRender, progress);
    }

    @Override
    public Camera2Builder enableRecord(String outputPath, boolean recordVideo, boolean recordAudio) {
        return (Camera2Builder) super.enableRecord(outputPath, recordVideo, recordAudio);
    }
}
