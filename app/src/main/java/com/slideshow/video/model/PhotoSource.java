package com.slideshow.video.model;

import android.graphics.Bitmap;
import android.util.SparseArray;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import com.slideshow.video.util._MLog;


public class PhotoSource implements PhotoData.OnDataLoadListener {
    private static final String TAG = "PhotoSource";
    private final AtomicInteger prewedding_mDiskPrepared = new AtomicInteger(0);
    private final Map<PhotoData, Integer> prewedding_mErrorMap = new ConcurrentHashMap();
    private OnSourcePrepareListener prewedding_mOnSourcePrepareListener;
    private final List<PhotoData> prewedding_mPhotoDataList = new Vector();
    private final SparseArray<Float> prewedding_mProgressArray = new SparseArray<>();
    private int prewedding_mRequiredDiskPrepareNum;

    public interface OnSourcePrepareListener {
        void onError(PhotoSource photoSource, PhotoData photoData, ErrorReason errorReason);

        void onPrepared(PhotoSource photoSource, int i, List<PhotoData> list);

        void onPreparing(PhotoSource photoSource, float f);
    }

    public PhotoSource(List<SimplePhotoData> list) {
        if (list != null) {
            this.prewedding_mPhotoDataList.addAll(list);
        }
        this.prewedding_mDiskPrepared.set(0);
    }

    public int size() {
        return this.prewedding_mPhotoDataList.size();
    }

    public PhotoData get(int i) {
        if (i < 0 || i >= this.prewedding_mPhotoDataList.size()) {
            return null;
        }
        return this.prewedding_mPhotoDataList.get(i);
    }

    private List<PhotoData> prewedding_getErrorList() {
        ArrayList arrayList = new ArrayList(this.prewedding_mErrorMap.keySet());
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= arrayList.size() || size < 0) {
                return arrayList;
            }
            Integer num = this.prewedding_mErrorMap.get(arrayList.get(size));
            if (num == null || num.intValue() < 2) {
                arrayList.remove(size);
            }
        }

    }

    public void prewedding_prepare(int i) {
        this.prewedding_mRequiredDiskPrepareNum = i;
        this.prewedding_mProgressArray.clear();
        int i2 = 0;
        if (size() == 0) {
            OnSourcePrepareListener onSourcePrepareListener = this.prewedding_mOnSourcePrepareListener;
            if (onSourcePrepareListener != null) {
                onSourcePrepareListener.onPreparing(this, 1.0f);
                this.prewedding_mOnSourcePrepareListener.onPrepared(this, 0, (List<PhotoData>) null);
                return;
            }
            return;
        }
        this.prewedding_mPhotoDataList.addAll(this.prewedding_mErrorMap.keySet());
        this.prewedding_mErrorMap.clear();
        this.prewedding_mDiskPrepared.set(0);
        while (i2 < size() && i2 < i) {
            get(i2).prepareData(2, this);
            i2++;
        }
    }

    public void prewedding_prepare() {
        prewedding_prepare(size());
    }

    public void prewedding_setOnSourcePreparedListener(OnSourcePrepareListener onSourcePrepareListener) {
        this.prewedding_mOnSourcePrepareListener = onSourcePrepareListener;
    }

    private synchronized void notifyPrepareProgress() {
        int i = 0;
        float f = 0.0f;
        while (i < size() && i < this.prewedding_mRequiredDiskPrepareNum) {
            f += (this.prewedding_mProgressArray.get(get(i).hashCode(), Float.valueOf(0.0f)).floatValue()) / ((float) this.prewedding_mRequiredDiskPrepareNum);
            i++;
        }
        if (this.prewedding_mOnSourcePrepareListener != null) {
            this.prewedding_mOnSourcePrepareListener.onPreparing(this, f);
            if (this.prewedding_mDiskPrepared.get() >= this.prewedding_mRequiredDiskPrepareNum) {
                this.prewedding_mOnSourcePrepareListener.onPrepared(this, this.prewedding_mDiskPrepared.get(), prewedding_getErrorList());
                for (int i2 = this.prewedding_mRequiredDiskPrepareNum; i2 < size(); i2++) {
                    get(i2).prepareData(2, (PhotoData.OnDataLoadListener) null);
                }
            }
        }
        _MLog.i(TAG, "onDownloadProgressUpdate:" + f);
    }

    public void onDataLoaded(PhotoData photoData, Bitmap bitmap) {
        notifyPrepareProgress();
    }

    public void onDownloaded(PhotoData photoData) {
        this.prewedding_mDiskPrepared.addAndGet(1);
        this.prewedding_mProgressArray.put(photoData.hashCode(), Float.valueOf(1.0f));
        notifyPrepareProgress();
    }

    public List<PhotoData> getSourceData() {
        return new LinkedList(this.prewedding_mPhotoDataList);
    }

    public void onDownloadProgressUpdate(PhotoData photoData, int i, int i2) {
        if (photoData != null) {
            this.prewedding_mProgressArray.put(photoData.hashCode(), Float.valueOf(((float) i) / ((float) i2)));
            notifyPrepareProgress();
        }
    }

    public void onError(PhotoData photoData, ErrorReason errorReason) {
        int i = 1;
        if (this.prewedding_mErrorMap.containsKey(photoData)) {
            i = 1 + this.prewedding_mErrorMap.get(photoData).intValue();
        }
        Integer valueOf = Integer.valueOf(i);
        this.prewedding_mErrorMap.put(photoData, valueOf);
        if (valueOf.intValue() >= 2) {
            _MLog.e(TAG, photoData + " prepare error:" + valueOf + " 放弃加载。");
            this.prewedding_mPhotoDataList.remove(photoData);
            notifyPrepareProgress();
            return;
        }
        photoData.prepareData(photoData.getTargetState(), this);
        _MLog.e(TAG, photoData + " prepare error:" + valueOf);
    }
}
