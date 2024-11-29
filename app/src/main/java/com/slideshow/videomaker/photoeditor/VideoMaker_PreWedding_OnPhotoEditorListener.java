package com.slideshow.videomaker.photoeditor;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

import com.slideshow.videomaker.view.VideoMaker_PreWedding_RoundFrameLayout;
import com.slideshow.videomaker.view.VideoMaker_PreWedding_StrokeTextView;

public interface VideoMaker_PreWedding_OnPhotoEditorListener {
    void onAddViewListener(VideoMaker_PreWedding_ViewType viewType, int i);

    void onAdded(VideoMaker_PreWedding_StrokeTextView strokeTextView, VideoMaker_PreWedding_RoundFrameLayout roundFrameLayout);

    void onClickGetBitmapOverlay(Bitmap bitmap);

    void onClickGetEditTextChangeListener(VideoMaker_PreWedding_StrokeTextView strokeTextView, VideoMaker_PreWedding_RoundFrameLayout roundFrameLayout);

    void onClickGetGraphicViewListener(ImageView imageView, View view, View view2);

    void onClickGetImageViewListener(ImageView imageView, View view);

    void onEditTextChangeListener(View view, String str, int i);

    @Deprecated
    void onRemoveViewListener(int i);

    void onRemoveViewListener(VideoMaker_PreWedding_ViewType viewType, int i);

    void onStartViewChangeListener(VideoMaker_PreWedding_ViewType viewType);

    void onStopViewChangeListener(VideoMaker_PreWedding_ViewType viewType);

    void onChangeToTextFragment();
}
