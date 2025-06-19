package com.slideshow.maker.effecteditor.ezandroid.ezfilter.camera;


public interface ISupportTakePhoto {


    void takePhoto(boolean isFront, int degree, PhotoTakenCallback callback);
}
