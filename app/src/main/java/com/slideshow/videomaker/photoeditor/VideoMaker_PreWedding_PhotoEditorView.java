package com.slideshow.videomaker.photoeditor;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_PhotoEditorView extends RelativeLayout {
    public static final String TAG = "PhotoEditorView";
    public VideoMaker_PreWedding_BrushDrawingView prewedding_mBrushDrawingView;

    public VideoMaker_PreWedding_ImageFilterView prewedding_mImageFilterView;

    public VideoMaker_PreWedding_FilterImageView prewedding_mImgSource;

    public VideoMaker_PreWedding_PhotoEditorView(Context context) {
        super(context);
        init((AttributeSet) null);
    }

    public VideoMaker_PreWedding_PhotoEditorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet);
    }

    public VideoMaker_PreWedding_PhotoEditorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet);
    }

    public VideoMaker_PreWedding_PhotoEditorView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(attributeSet);
    }

    @SuppressLint("ResourceType")
    private void init(AttributeSet attributeSet) {
        Drawable drawable;
        VideoMaker_PreWedding_FilterImageView filterImageView = new VideoMaker_PreWedding_FilterImageView(getContext());
        this.prewedding_mImgSource = filterImageView;
        filterImageView.setId(1);
        this.prewedding_mImgSource.setAdjustViewBounds(true);
        LayoutParams layoutParams = new LayoutParams(-1, -2);
        layoutParams.addRule(13, -1);
        int[] PhotoEditorView = {R.attr.photo_src};
        if (!(attributeSet == null || (drawable = getContext().obtainStyledAttributes(attributeSet,PhotoEditorView).getDrawable(0)) == null)) {
            this.prewedding_mImgSource.setImageDrawable(drawable);
        }
        VideoMaker_PreWedding_BrushDrawingView brushDrawingView = new VideoMaker_PreWedding_BrushDrawingView(getContext());
        this.prewedding_mBrushDrawingView = brushDrawingView;
        brushDrawingView.setVisibility(GONE);
        this.prewedding_mBrushDrawingView.setId(2);
        LayoutParams layoutParams2 = new LayoutParams(-1, -2);
        layoutParams2.addRule(13, -1);
        layoutParams2.addRule(6, 1);
        layoutParams2.addRule(8, 1);
        VideoMaker_PreWedding_ImageFilterView imageFilterView = new VideoMaker_PreWedding_ImageFilterView(getContext());
        this.prewedding_mImageFilterView = imageFilterView;
        imageFilterView.setId(3);
        this.prewedding_mImageFilterView.setVisibility(View.GONE);
        LayoutParams layoutParams3 = new LayoutParams(-1, -2);
        layoutParams3.addRule(13, -1);
        layoutParams3.addRule(6, 1);
        layoutParams3.addRule(8, 1);
        this.prewedding_mImgSource.setOnImageChangedListener(new VideoMaker_PreWedding_FilterImageView.OnImageChangedListener() {
            public void onBitmapLoaded(Bitmap bitmap) {
                VideoMaker_PreWedding_PhotoEditorView.this.prewedding_mImageFilterView.setFilterEffect(VideoMaker_PreWedding_PhotoFilter.NONE);
                VideoMaker_PreWedding_PhotoEditorView.this.prewedding_mImageFilterView.setSourceBitmap(bitmap);
                Log.d("PhotoEditorView", "onBitmapLoaded() called with: sourceBitmap = [" + bitmap + "]");
            }
        });
        addView(this.prewedding_mImgSource, layoutParams);
        addView(this.prewedding_mImageFilterView, layoutParams3);
        addView(this.prewedding_mBrushDrawingView, layoutParams2);
    }

    public ImageView getSource() {
        return this.prewedding_mImgSource;
    }


    public VideoMaker_PreWedding_BrushDrawingView getBrushDrawingView() {
        return this.prewedding_mBrushDrawingView;
    }


    public void prewedding_saveFilter(final VideoMaker_PreWedding_OnSaveBitmap onSaveBitmap) {
        if (this.prewedding_mImageFilterView.getVisibility() == VISIBLE) {
            this.prewedding_mImageFilterView.saveBitmap(new VideoMaker_PreWedding_OnSaveBitmap() {
                public void onBitmapReady(Bitmap bitmap) {
                    Log.e(VideoMaker_PreWedding_PhotoEditorView.TAG, "saveFilter: " + bitmap);
                    VideoMaker_PreWedding_PhotoEditorView.this.prewedding_mImgSource.setImageBitmap(bitmap);
                    VideoMaker_PreWedding_PhotoEditorView.this.prewedding_mImageFilterView.setVisibility(GONE);
                    onSaveBitmap.onBitmapReady(bitmap);
                }

                public void onFailure(Exception exc) {
                    onSaveBitmap.onFailure(exc);
                }
            });
        } else {
            onSaveBitmap.onBitmapReady(this.prewedding_mImgSource.getBitmap());
        }
    }


    public void prewedding_setFilterEffect(VideoMaker_PreWedding_PhotoFilter photoFilter) {
        this.prewedding_mImageFilterView.setVisibility(VISIBLE);
        this.prewedding_mImageFilterView.setSourceBitmap(this.prewedding_mImgSource.getBitmap());
        this.prewedding_mImageFilterView.setFilterEffect(photoFilter);
    }


    public void prewedding_setFilterEffect(VideoMaker_PreWedding_CustomEffect customEffect) {
        this.prewedding_mImageFilterView.setVisibility(VISIBLE);
        this.prewedding_mImageFilterView.setSourceBitmap(this.prewedding_mImgSource.getBitmap());
        this.prewedding_mImageFilterView.setFilterEffect(customEffect);
    }
}
