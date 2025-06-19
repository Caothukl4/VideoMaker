package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.uicode;

import android.view.View;


import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity.VideoEditActivity;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config.AspectRatio;


public final class ChooseRatioOnClick implements View.OnClickListener {
    private final RatioButtonCallback glitchCamEditorRatioButtonCallback;
    private final int pos;
    private final AspectRatio.RatioChoice[] ratioChoices;

    public ChooseRatioOnClick(RatioButtonCallback ratioButtonCallback, AspectRatio.RatioChoice[] ratioChoiceArr, int i) {
        this.glitchCamEditorRatioButtonCallback = ratioButtonCallback;
        this.ratioChoices = ratioChoiceArr;
        this.pos = i;
    }

    @Override 
    public final void onClick(View view) {
        this.glitchCamEditorRatioButtonCallback.chooseRatio(this.ratioChoices[this.pos]);
        VideoEditActivity.ratio_selected = this.pos;
        VideoEditActivity.selectedRatio = this.ratioChoices[this.pos];
    }
}
