package com.slideshow.video.util.stackblur;

import android.graphics.Bitmap;

interface BlurProcess {

    Bitmap blur(Bitmap original, float radius);
}
