package com.slideshow.maker.effecteditor.ezandroid.ezfilter.split;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.EZFilter;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FilterRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment.IFitView;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.IAdjustable;


public class SplitBuilder extends EZFilter.Builder {

    private EZFilter.Builder mOriginalBuilder;
    private SplitInput mSplitInput;

    public SplitBuilder(EZFilter.Builder builder, SplitInput splitInput) {
        mOriginalBuilder = builder;
        mSplitInput = splitInput;
    }

    @Override
    public FBORender getStartPointRender(IFitView view) {
        FBORender startRender = mOriginalBuilder.getStartPointRender(view);
        mSplitInput.setRootRender(startRender);
        return mSplitInput;
    }

    @Override
    public float getAspectRatio(IFitView view) {
        return mOriginalBuilder.getAspectRatio(view);
    }

    @Override
    public SplitBuilder addFilter(FilterRender filterRender) {
        return (SplitBuilder) super.addFilter(filterRender);
    }

    @Override
    public <T extends FilterRender & IAdjustable> SplitBuilder addFilter(T filterRender, float progress) {
        return (SplitBuilder) super.addFilter(filterRender, progress);
    }

    @Override
    public SplitBuilder enableRecord(String outputPath, boolean recordVideo, boolean recordAudio) {
        return (SplitBuilder) super.enableRecord(outputPath, recordVideo, recordAudio);
    }
}
