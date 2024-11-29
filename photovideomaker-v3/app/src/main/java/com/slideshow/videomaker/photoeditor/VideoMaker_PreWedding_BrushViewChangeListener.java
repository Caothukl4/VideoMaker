package com.slideshow.videomaker.photoeditor;

interface VideoMaker_PreWedding_BrushViewChangeListener {
    void onStartDrawing();

    void onStopDrawing();

    void onViewAdd(VideoMaker_PreWedding_BrushDrawingView brushDrawingView);

    void onViewRemoved(VideoMaker_PreWedding_BrushDrawingView brushDrawingView);
}
