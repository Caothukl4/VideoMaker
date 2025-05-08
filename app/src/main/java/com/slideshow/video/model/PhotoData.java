package com.slideshow.video.model;

import android.graphics.Bitmap;


public abstract class PhotoData {

    public static final int STATE_LOCAL = 2;
    public static final int STATE_LOADING = 3;
    public static final int STATE_BITMAP = 4;

    protected String mUri;
    protected volatile Bitmap mBitmap;

    protected int prewedding_mState;
    protected int prewedding_mTargetState;

    private PhotoInfo mPhotoInfo;

    public PhotoData(String uri, int state) {
        this(uri, state, null);
    }

    public PhotoData(String uri, int state, PhotoInfo photoInfo) {
        mUri = uri;
        prewedding_mState = state;
        mPhotoInfo = photoInfo;
    }

    public PhotoData() {

    }


    public Bitmap getBitmap() {
        return mBitmap;
    }


    public Bitmap getBitmapAndRelease() {
        Bitmap bitmap = mBitmap;
        mBitmap = null;
        return bitmap;
    }

    public void setBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            mBitmap = bitmap;
        }
    }

    public String getUri() {
        return mUri;
    }

    public int getState() {
        return prewedding_mState;
    }

    public int getTargetState() {
        return prewedding_mTargetState;
    }

    public PhotoInfo getPhotoInfo() {
        return mPhotoInfo;
    }

    public void setPhotoInfo(PhotoInfo photoInfo) {
        mPhotoInfo = photoInfo;
    }


    public abstract void prepareData(int targetState, OnDataLoadListener onDataLoadListener);

    public boolean isLocal() {
        return prewedding_mState == STATE_LOCAL || prewedding_mState == STATE_LOADING || prewedding_mState == STATE_BITMAP;
    }

    public static class SimpleOnDataLoadListener implements OnDataLoadListener {

        @Override
        public void onDataLoaded(PhotoData photoData, Bitmap bitmap) {

        }

        @Override
        public void onDownloaded(PhotoData photoData) {

        }

        @Override
        public void onDownloadProgressUpdate(PhotoData photoData, int current, int total) {

        }

        @Override
        public void onError(PhotoData photoData, ErrorReason errorReason) {

        }
    }

    public interface OnDataLoadListener {
        void onDataLoaded(PhotoData photoData, Bitmap bitmap);

        void onDownloaded(PhotoData photoData);

        void onDownloadProgressUpdate(PhotoData photoData, int current, int total);

        void onError(PhotoData photoData, ErrorReason errorReason);
    }
}
