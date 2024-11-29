package com.slideshow.video.segment;

import android.graphics.Bitmap;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.slideshow.video.model.ErrorReason;
import com.slideshow.video.model.PhotoData;
import com.slideshow.video.opengl.BitmapTexture;
import com.slideshow.video.util.Utils;


public abstract class MulitBitmapSegment extends GLMovieSegment implements PhotoData.OnDataLoadListener {

    protected Map<PhotoData, BitmapInfo> prewedding_mPhotoDataMap = new HashMap<PhotoData, BitmapInfo>();
    private int prewedding_mLoaded;

    public MulitBitmapSegment() {
    }

    public MulitBitmapSegment(int duration) {
        prewedding_prewedding_mDuration = duration;
    }

    @Override
    public void allocPhotos(List<PhotoData> photos) {
        super.allocPhotos(photos);
        prewedding_mLoaded = 0;
    }

    @Override
    public void onPrepare() {
        prewedding_mPhotoDataMap.clear();
        for (PhotoData photoData : prewedding_mPhotos) {
            prewedding_mPhotoDataMap.put(photoData, new BitmapInfo());
        }
        prewedding_mLoaded = 0;
        for (PhotoData photoData : prewedding_mPhotos) {
            photoData.prepareData(PhotoData.STATE_BITMAP, this);
        }
    }

    @Override
    public void onRelease() {
        Collection<BitmapInfo> bitmapInfos = prewedding_mPhotoDataMap.values();
        for (Iterator<BitmapInfo> it = bitmapInfos.iterator(); it.hasNext(); ) {
            BitmapInfo bitmapInfo = it.next();
            if (bitmapInfo.prewedding_bitmapTexture != null) {
                bitmapInfo.prewedding_bitmapTexture.recycle();
                bitmapInfo.prewedding_bitmapTexture = null;
            }
        }
    }

    @Override
    public void onDataLoaded(PhotoData photoData, Bitmap bitmap) {
        prewedding_mLoaded++;
        BitmapInfo bitmapInfo = prewedding_mPhotoDataMap.get(photoData);
        if (bitmapInfo == null) {
            return;
        }
        if (Utils.isBitmapAvailable(bitmap)) {
            bitmapInfo.prewedding_bitmapTexture = new BitmapTexture(bitmap);
            bitmapInfo.prewedding_srcRect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
            bitmapInfo.prewedding_applyScaleType(prewedding_mViewportRect);
        }
        prewedding_checkAllLoaded();
    }

    @Override
    public void setViewport(int l, int t, int r, int b) {
        super.setViewport(l, t, r, b);
        for (BitmapInfo bitmapInfo : prewedding_mPhotoDataMap.values()) {
            bitmapInfo.prewedding_applyScaleType(prewedding_mViewportRect);
        }
    }

    private void prewedding_checkAllLoaded() {
        if (prewedding_mLoaded != prewedding_mPhotoDataMap.size()) {
            return;
        }

        boolean success = true;
        Collection<BitmapInfo> bitmapInfos = prewedding_mPhotoDataMap.values();
        for (Iterator<BitmapInfo> it = bitmapInfos.iterator(); it.hasNext(); ) {
            BitmapInfo bitmapInfo = it.next();
            if (bitmapInfo.prewedding_bitmapTexture == null) {
                success = false;
                break;
            }
        }

        if (prewedding_mOnSegmentPrepareListener != null) {
            prewedding_mOnSegmentPrepareListener.onSegmentPrepared(success);
        }
        if (success) {
            onDataPrepared();
        }
    }

    @Override
    public void onDownloaded(PhotoData photoData) {

    }

    @Override
    public void onDownloadProgressUpdate(PhotoData photoData, int current, int total) {

    }

    @Override
    public void onError(PhotoData photoData, ErrorReason errorReason) {
        prewedding_mLoaded++;
        prewedding_checkAllLoaded();
    }

    @Override
    protected boolean checkPrepared() {
        Collection<BitmapInfo> bitmapInfos = prewedding_mPhotoDataMap.values();
        for (Iterator<BitmapInfo> it = bitmapInfos.iterator(); it.hasNext(); ) {
            BitmapInfo bitmapInfo = it.next();
            if (!bitmapInfo.prewedding_isTextureAvailable()) {
                return false;
            }
        }
        return true;
    }
}
