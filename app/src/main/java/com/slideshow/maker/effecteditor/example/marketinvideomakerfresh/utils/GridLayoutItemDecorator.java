package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;

import androidx.recyclerview.widget.RecyclerView;


public class GridLayoutItemDecorator extends RecyclerView.ItemDecoration {
    private int mItemOffset;
    public GridLayoutItemDecorator(int i) {
        this.mItemOffset = i;
    }
    public GridLayoutItemDecorator(Context context, int i) {
        this(context.getResources().getDimensionPixelSize(i));
    }

    @Override
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        int i = this.mItemOffset;
        rect.set(i, i, i, i);
    }
}
