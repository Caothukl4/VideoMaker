package com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment;

import android.graphics.Point;


public class FitViewHelper {

    private float mAspectRatio = 1.0f;

    private int mMaxWidth;
    private int mMaxHeight;

    private int mAngle;

    private int mPreviewWidth;
    private int mPreviewHeight;

    private ScaleType mScaleType = ScaleType.FIT_CENTER;

    public enum ScaleType {
        FIT_CENTER,
        FIT_WIDTH,
        FIT_HEIGHT,
        CENTER_CROP
    }


    public void setScaleType(ScaleType scaleType) {
        mScaleType = scaleType;
    }


    public boolean setAspectRatio(float ratio, int maxWidth, int maxHeight) {
        if (ratio <= 0.0 || maxWidth < 0 || maxHeight < 0) throw new IllegalArgumentException();
        if (mAspectRatio != ratio
                || mMaxWidth != maxWidth
                || mMaxHeight != maxHeight) {
            mAspectRatio = ratio;
            mMaxWidth = maxWidth;
            mMaxHeight = maxHeight;

            return calculatePreviewSize(0, 0);
        }
        return false;
    }


    public boolean setRotate90Degrees(int numOfTimes) {
        if (mAngle != 90 * numOfTimes) {
            while (numOfTimes < 0) {
                numOfTimes = 4 + numOfTimes;
            }
            mAngle = 90 * numOfTimes;
            return calculatePreviewSize(0, 0);
        }
        return false;
    }


    public float getAspectRatio() {
        return mAspectRatio;
    }


    public int getRotation90Degrees() {
        return mAngle / 90;
    }


    public int getPreviewWidth() {
        return mPreviewWidth;
    }


    public int getPreviewHeight() {
        return mPreviewHeight;
    }

    private Point fitCenter(int measureWidth, int measureHeight) {
        int previewWidth = 0;
        int previewHeight = 0;
        if (mAngle / 90 % 2 == 1) {
            if (mMaxWidth != 0 && mMaxHeight != 0) {
                previewWidth = mMaxWidth;
                previewHeight = mMaxHeight;
                if (previewHeight > previewWidth * mAspectRatio) {
                    previewHeight = (int) (previewWidth * mAspectRatio + .5);
                } else {
                    previewWidth = (int) (previewHeight / mAspectRatio + .5);
                }
            } else {
                previewWidth = measureWidth;
                previewHeight = measureHeight;
                if (previewHeight > previewWidth * mAspectRatio) {
                    previewHeight = (int) (previewWidth * mAspectRatio + .5);
                } else {
                    previewWidth = (int) (previewHeight / mAspectRatio + .5);
                }
            }
        } else {
            if (mMaxWidth != 0 && mMaxHeight != 0) {
                previewWidth = mMaxWidth;
                previewHeight = mMaxHeight;
                if (previewWidth > previewHeight * mAspectRatio) {
                    previewWidth = (int) (previewHeight * mAspectRatio + .5);
                } else {
                    previewHeight = (int) (previewWidth / mAspectRatio + .5);
                }
            } else {
                previewWidth = measureWidth;
                previewHeight = measureHeight;
                if (previewWidth > previewHeight * mAspectRatio) {
                    previewWidth = (int) (previewHeight * mAspectRatio + .5);
                } else {
                    previewHeight = (int) (previewWidth / mAspectRatio + .5);
                }
            }
        }
        return new Point(previewWidth, previewHeight);
    }

    private Point fitWidth(int measureWidth, int measureHeight) {
        int previewWidth = 0;
        int previewHeight = 0;
        if (mAngle / 90 % 2 == 1) {
            if (mMaxWidth != 0 && mMaxHeight != 0) {
                previewHeight = (int) (mMaxWidth * mAspectRatio + .5);
                previewWidth = mMaxWidth;
            } else if (measureWidth != 0 && measureHeight != 0) {
                previewHeight = (int) (measureWidth * mAspectRatio + .5);
                previewWidth = measureWidth;
            }
        } else {
            if (mMaxWidth != 0 && mMaxHeight != 0) {

                previewWidth = mMaxWidth;
                previewHeight = (int) (mMaxWidth / mAspectRatio + .5);
            } else if (measureWidth != 0 && measureHeight != 0) {

                previewWidth = measureWidth;
                previewHeight = (int) (measureWidth / mAspectRatio + .5);
            }
        }
        return new Point(previewWidth, previewHeight);
    }

    private Point fitHeight(int measureWidth, int measureHeight) {
        int previewWidth = 0;
        int previewHeight = 0;
        if (mAngle / 90 % 2 == 1) {
            if (mMaxWidth != 0 && mMaxHeight != 0) {
                previewWidth = (int) (mMaxHeight / mAspectRatio + .5);
                previewHeight = mMaxHeight;
            } else if (measureWidth != 0 && measureHeight != 0) {
                previewWidth = (int) (measureHeight / mAspectRatio + .5);
                previewHeight = measureHeight;
            }
        } else {
            if (mMaxWidth != 0 && mMaxHeight != 0) {

                previewHeight = mMaxHeight;
                previewWidth = (int) (mMaxHeight * mAspectRatio + .5);
            } else if (measureWidth != 0 && measureHeight != 0) {

                previewHeight = measureHeight;
                previewWidth = (int) (measureHeight * mAspectRatio + .5);
            }
        }
        return new Point(previewWidth, previewHeight);
    }

    private Point centerCrop(int measureWidth, int measureHeight) {
        int previewWidth = 0;
        int previewHeight = 0;
        if (mAngle / 90 % 2 == 1) {
            if (mMaxWidth != 0 && mMaxHeight != 0) {
                if (mAspectRatio > mMaxHeight * 1.0f / mMaxWidth) {
                    previewHeight = (int) (mMaxWidth * mAspectRatio + .5);
                    previewWidth = mMaxWidth;
                } else {
                    previewWidth = (int) (mMaxHeight / mAspectRatio + .5);
                    previewHeight = mMaxHeight;
                }
            } else if (measureWidth != 0 && measureHeight != 0) {
                if (mAspectRatio > measureHeight * 1.0f / measureWidth) {
                    previewHeight = (int) (measureWidth * mAspectRatio + .5);
                    previewWidth = measureWidth;
                } else {
                    previewWidth = (int) (measureHeight / mAspectRatio + .5);
                    previewHeight = measureHeight;
                }
            }
        } else {
            if (mMaxWidth != 0 && mMaxHeight != 0) {
                if (mAspectRatio > mMaxWidth * 1.0f / mMaxHeight) {

                    previewHeight = mMaxHeight;
                    previewWidth = (int) (mMaxHeight * mAspectRatio + .5);
                } else {

                    previewWidth = mMaxWidth;
                    previewHeight = (int) (mMaxWidth / mAspectRatio + .5);
                }
            } else if (measureWidth != 0 && measureHeight != 0) {
                if (mAspectRatio > measureWidth * 1.0f / measureHeight) {

                    previewHeight = measureHeight;
                    previewWidth = (int) (measureHeight * mAspectRatio + .5);
                } else {

                    previewWidth = measureWidth;
                    previewHeight = (int) (measureWidth / mAspectRatio + .5);
                }
            }
        }
        return new Point(previewWidth, previewHeight);
    }


    protected boolean calculatePreviewSize(int measureWidth, int measureHeight) {
        Point size;
        if (mScaleType == ScaleType.FIT_CENTER) {
            size = fitCenter(measureWidth, measureHeight);
        } else if (mScaleType == ScaleType.FIT_WIDTH) {
            size = fitWidth(measureWidth, measureHeight);
        } else if (mScaleType == ScaleType.FIT_HEIGHT) {
            size = fitHeight(measureWidth, measureHeight);
        } else {
            size = centerCrop(measureWidth, measureHeight);
        }

        boolean change = size.x != mPreviewWidth || size.y != mPreviewHeight;
        mPreviewWidth = size.x;
        mPreviewHeight = size.y;
        return change;
    }
}
