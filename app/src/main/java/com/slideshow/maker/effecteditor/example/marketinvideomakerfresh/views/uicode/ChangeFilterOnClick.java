package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.uicode;

import android.view.View;


public final class ChangeFilterOnClick implements View.OnClickListener {
    private final FilterButtonCallback _filterButtonCallback;
    private final int anInt;

    public ChangeFilterOnClick(FilterButtonCallback filterButtonCallback, int i) {
        this._filterButtonCallback = filterButtonCallback;
        this.anInt = i;
    }

    @Override
    public final void onClick(View view) {
        this._filterButtonCallback.changeFilter(this.anInt);
    }
}
