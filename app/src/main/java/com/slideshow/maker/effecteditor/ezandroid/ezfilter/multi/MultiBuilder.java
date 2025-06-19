package com.slideshow.maker.effecteditor.ezandroid.ezfilter.multi;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.EZFilter;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FilterRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment.IFitView;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.IAdjustable;

import java.util.List;



public class MultiBuilder extends EZFilter.Builder {

    private List<EZFilter.Builder> mBuilders;
    private MultiInput mMultiInput;

    public MultiBuilder(List<EZFilter.Builder> builders, MultiInput multiInput) {
        mBuilders = builders;
        mMultiInput = multiInput;
    }

    @Override
    public FBORender getStartPointRender(IFitView view) {
        mMultiInput.clearRegisteredFilters();
        for (EZFilter.Builder builder : mBuilders) {
            FBORender render = builder.getStartPointRender(view);
            mMultiInput.registerFilter(render);
        }
        return mMultiInput;
    }

    @Override
    public float getAspectRatio(IFitView view) {
        return mMultiInput.getWidth() * 1.0f / mMultiInput.getHeight();
    }

    @Override
    public MultiBuilder addFilter(FilterRender filterRender) {
        return (MultiBuilder) super.addFilter(filterRender);
    }

    @Override
    public <T extends FilterRender & IAdjustable> MultiBuilder addFilter(T filterRender, float progress) {
        return (MultiBuilder) super.addFilter(filterRender, progress);
    }

    @Override
    public MultiBuilder enableRecord(String outputPath, boolean recordVideo, boolean recordAudio) {
        return (MultiBuilder) super.enableRecord(outputPath, recordVideo, recordAudio);
    }
}
