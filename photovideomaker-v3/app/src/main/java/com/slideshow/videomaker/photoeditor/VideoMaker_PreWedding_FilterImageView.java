package com.slideshow.videomaker.photoeditor;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatImageView;

class VideoMaker_PreWedding_FilterImageView extends AppCompatImageView {
    private OnImageChangedListener prewedding_mOnImageChangedListener;

    interface OnImageChangedListener {
        void onBitmapLoaded(Bitmap bitmap);
    }

    public VideoMaker_PreWedding_FilterImageView(Context context) {
        super(context);
    }

    public VideoMaker_PreWedding_FilterImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VideoMaker_PreWedding_FilterImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setOnImageChangedListener(OnImageChangedListener onImageChangedListener) {
        this.prewedding_mOnImageChangedListener = onImageChangedListener;
    }

    public void setImageBitmap(Bitmap bitmap) {
        VideoMaker_PreWedding_FilterImageView.super.setImageBitmap(bitmap);
        OnImageChangedListener onImageChangedListener = this.prewedding_mOnImageChangedListener;
        if (onImageChangedListener != null) {
            onImageChangedListener.onBitmapLoaded(getBitmap());
        }
    }

    public void setImageIcon(Icon icon) {
        VideoMaker_PreWedding_FilterImageView.super.setImageIcon(icon);
        OnImageChangedListener onImageChangedListener = this.prewedding_mOnImageChangedListener;
        if (onImageChangedListener != null) {
            onImageChangedListener.onBitmapLoaded(getBitmap());
        }
    }

    public void setImageMatrix(Matrix matrix) {
        VideoMaker_PreWedding_FilterImageView.super.setImageMatrix(matrix);
        OnImageChangedListener onImageChangedListener = this.prewedding_mOnImageChangedListener;
        if (onImageChangedListener != null) {
            onImageChangedListener.onBitmapLoaded(getBitmap());
        }
    }

    public void setImageState(int[] iArr, boolean z) {
        VideoMaker_PreWedding_FilterImageView.super.setImageState(iArr, z);
        OnImageChangedListener onImageChangedListener = this.prewedding_mOnImageChangedListener;
        if (onImageChangedListener != null) {
            onImageChangedListener.onBitmapLoaded(getBitmap());
        }
    }

    public void setImageTintList(ColorStateList colorStateList) {
        VideoMaker_PreWedding_FilterImageView.super.setImageTintList(colorStateList);
        OnImageChangedListener onImageChangedListener = this.prewedding_mOnImageChangedListener;
        if (onImageChangedListener != null) {
            onImageChangedListener.onBitmapLoaded(getBitmap());
        }
    }

    public void setImageTintMode(PorterDuff.Mode mode) {
        VideoMaker_PreWedding_FilterImageView.super.setImageTintMode(mode);
        OnImageChangedListener onImageChangedListener = this.prewedding_mOnImageChangedListener;
        if (onImageChangedListener != null) {
            onImageChangedListener.onBitmapLoaded(getBitmap());
        }
    }

    public void setImageDrawable(Drawable drawable) {
        VideoMaker_PreWedding_FilterImageView.super.setImageDrawable(drawable);
        OnImageChangedListener onImageChangedListener = this.prewedding_mOnImageChangedListener;
        if (onImageChangedListener != null) {
            onImageChangedListener.onBitmapLoaded(getBitmap());
        }
    }

    public void setImageResource(int i) {
        VideoMaker_PreWedding_FilterImageView.super.setImageResource(i);
        OnImageChangedListener onImageChangedListener = this.prewedding_mOnImageChangedListener;
        if (onImageChangedListener != null) {
            onImageChangedListener.onBitmapLoaded(getBitmap());
        }
    }

    public void setImageURI(Uri uri) {
        VideoMaker_PreWedding_FilterImageView.super.setImageURI(uri);
        OnImageChangedListener onImageChangedListener = this.prewedding_mOnImageChangedListener;
        if (onImageChangedListener != null) {
            onImageChangedListener.onBitmapLoaded(getBitmap());
        }
    }

    public void setImageLevel(int i) {
        VideoMaker_PreWedding_FilterImageView.super.setImageLevel(i);
        OnImageChangedListener onImageChangedListener = this.prewedding_mOnImageChangedListener;
        if (onImageChangedListener != null) {
            onImageChangedListener.onBitmapLoaded(getBitmap());
        }
    }


    public Bitmap getBitmap() {
        try {
            if (getDrawable() != null) {
                return ((BitmapDrawable) getDrawable()).getBitmap();
            }
            return null;
        } catch (ClassCastException e) {
            return null;
        }
    }
}
