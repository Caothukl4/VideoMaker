package com.slideshow.videomaker.photoeditor;

import android.graphics.Bitmap;

public interface VideoMaker_PreWedding_OnSaveBitmap {
    void onBitmapReady(Bitmap bitmap);

    void onFailure(Exception exc);
}
