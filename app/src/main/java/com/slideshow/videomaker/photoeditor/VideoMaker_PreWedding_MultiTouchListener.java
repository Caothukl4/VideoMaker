package com.slideshow.videomaker.photoeditor;

import android.content.Context;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.slideshow.videomaker.view.VideoMaker_PreWedding_StrokeTextView;
import com.triple.photo.video.maker.R;

class VideoMaker_PreWedding_MultiTouchListener implements View.OnTouchListener {
    private static final int prewedding_INVALID_POINTER_ID = -1;
    private View prewedding_alignView;
    private View prewedding_deleteView;

    public boolean prewedding_isRotateEnabled = true;

    public boolean prewedding_isScaleEnabled = true;

    public boolean prewedding_isTranslateEnabled = true;
    private final int[] prewedding_location = new int[2];
    private int prewedding_mActivePointerId = prewedding_INVALID_POINTER_ID;

    public Context prewedding_mContext;
    private final GestureDetector prewedding_mGestureListener;

    public boolean prewedding_mIsTextPinchZoomable;

    public OnGestureControl prewedding_mOnGestureControl;
    private final VideoMaker_PreWedding_OnPhotoEditorListener prewedding_mOnPhotoEditorListener;
    private float prewedding_mPrevRawX;
    private float prewedding_mPrevRawY;
    private float prewedding_mPrevX;
    private float prewedding_mPrevY;
    private final VideoMaker_PreWedding_ScaleGestureDetector prewedding_mScaleGestureDetector;

    public float prewedding_maximumScale = 10.0f;

    public float prewedding_minimumScale = 0.1f;
    private OnMultiTouchListener prewedding_onMultiTouchListener;
    private final Rect prewedding_outRect;
    private final RelativeLayout prewedding_parentView;
    private final ImageView prewedding_photoEditImageView;
    private View prewedding_zoomView;

    interface OnGestureControl {
        void onClick();

        void onDoubleClick();

        void onLongClick();

        void onSingleTap();
    }

    interface OnMultiTouchListener {
        void onEditTextClickListener(String str, int i);

        void onRemoveViewListener(View view);
    }

    private static float adjustAngle(float f) {
        return f > 180.0f ? f - 360.0f : f < -180.0f ? f + 360.0f : f;
    }

    VideoMaker_PreWedding_MultiTouchListener(Context context, RelativeLayout relativeLayout, ImageView imageView, boolean z, VideoMaker_PreWedding_OnPhotoEditorListener onPhotoEditorListener) {
        this.prewedding_mContext = context;
        this.prewedding_mIsTextPinchZoomable = z;
        this.prewedding_mScaleGestureDetector = new VideoMaker_PreWedding_ScaleGestureDetector(new ScaleGestureListener());
        this.prewedding_mGestureListener = new GestureDetector(new GestureListener());
        this.prewedding_parentView = relativeLayout;
        this.prewedding_photoEditImageView = imageView;
        this.prewedding_mOnPhotoEditorListener = onPhotoEditorListener;
        if (this.prewedding_deleteView != null) {
            this.prewedding_outRect = new Rect(this.prewedding_deleteView.getLeft(), this.prewedding_deleteView.getTop(), this.prewedding_deleteView.getRight(), this.prewedding_deleteView.getBottom());
        } else {
            this.prewedding_outRect = new Rect(0, 0, 0, 0);
        }
    }


    public static void prewedding_move(Context context, View view, TransformInfo transformInfo, VideoMaker_PreWedding_StrokeTextView strokeTextView, int i) {
        prewedding_computeRenderOffset(view, transformInfo.prewedding_pivotX, transformInfo.prewedding_pivotY);
        prewedding_adjustTranslation(view, transformInfo.prewedding_deltaX, transformInfo.prewedding_deltaY);
        float max = Math.max(transformInfo.prewedding_minimumScale, Math.min(transformInfo.prewedding_maximumScale, view.getScaleX() * transformInfo.prewedding_deltaScale));
        if (strokeTextView != null) {
            strokeTextView.setTextSize((float) ((int) ((((float) i) * max) / (((float) context.getResources().getDisplayMetrics().densityDpi) / 160.0f))));
        } else {
            view.setScaleX(max);
            view.setScaleY(max);
            View findViewById = view.findViewById(R.id.frmBorder);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
            int dimension = (int) (context.getResources().getDimension(R.dimen.frame_margin) / max);
            layoutParams.setMargins(dimension, dimension, dimension, dimension);
            findViewById.setLayoutParams(layoutParams);
            View findViewById2 = view.findViewById(R.id.imgPhotoEditorClose);
            findViewById2.setPivotX(0.0f);
            findViewById2.setPivotY(0.0f);
            float f = 1.0f / max;
            findViewById2.setScaleX(f);
            findViewById2.setScaleY(f);
            View findViewById3 = view.findViewById(R.id.imgPhotoEditorAlign);
            findViewById3.setPivotX(0.0f);
            findViewById3.setPivotY((float) findViewById3.getHeight());
            findViewById3.setScaleX(f);
            findViewById3.setScaleY(f);
            View findViewById4 = view.findViewById(R.id.imgPhotoEditorZoom);
            findViewById4.setPivotX((float) findViewById4.getWidth());
            findViewById4.setPivotY((float) findViewById4.getHeight());
            findViewById4.setScaleX(f);
            findViewById4.setScaleY(f);
        }
        view.setRotation(adjustAngle(view.getRotation() + transformInfo.prewedding_deltaAngle));
    }

    private static void prewedding_adjustTranslation(View view, float f, float f2) {
        float[] fArr = {f, f2};
        view.getMatrix().mapVectors(fArr);
        view.setTranslationX(view.getTranslationX() + fArr[0]);
        view.setTranslationY(view.getTranslationY() + fArr[1]);
    }

    private static void prewedding_computeRenderOffset(View view, float f, float f2) {
        if (view.getPivotX() != f || view.getPivotY() != f2) {
            float[] fArr = {0.0f, 0.0f};
            view.getMatrix().mapPoints(fArr);
            view.setPivotX(f);
            view.setPivotY(f2);
            float[] fArr2 = {0.0f, 0.0f};
            view.getMatrix().mapPoints(fArr2);
            float f3 = fArr2[0] - fArr[0];
            float f4 = fArr2[1] - fArr[1];
            view.setTranslationX(view.getTranslationX() - f3);
            view.setTranslationY(view.getTranslationY() - f4);
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        this.prewedding_mScaleGestureDetector.onTouchEvent(view, motionEvent);
        this.prewedding_mGestureListener.onTouchEvent(motionEvent);//here
        if (!this.prewedding_isTranslateEnabled) {
            return true;
        }
        int action = motionEvent.getAction();
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int actionMasked = motionEvent.getActionMasked() & action;
        int i = 0;
        if (actionMasked == 0) {
            this.prewedding_mPrevX = motionEvent.getX();
            this.prewedding_mPrevY = motionEvent.getY();
            this.prewedding_mPrevRawX = motionEvent.getRawX();
            this.prewedding_mPrevRawY = motionEvent.getRawY();
            this.prewedding_mActivePointerId = motionEvent.getPointerId(0);
            View view2 = this.prewedding_deleteView;
            if (view2 != null) {
                view2.setVisibility(View.VISIBLE);
            }
            view.bringToFront();
            prewedding_firePhotoEditorSDKListener(view, true);
        } else if (actionMasked == 1) {
            this.prewedding_mActivePointerId = prewedding_INVALID_POINTER_ID;
            View view3 = this.prewedding_deleteView;
            if (view3 != null && prewedding_isViewInBounds(view3, rawX, rawY)) {
                OnMultiTouchListener onMultiTouchListener2 = this.prewedding_onMultiTouchListener;
                if (onMultiTouchListener2 != null) {
                    onMultiTouchListener2.onRemoveViewListener(view);
                }
            } else if (!prewedding_isViewInBounds(this.prewedding_photoEditImageView, rawX, rawY)) {
                view.animate().translationY(0.0f).translationY(0.0f);
            }
            prewedding_firePhotoEditorSDKListener(view, false);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.prewedding_mActivePointerId);
            if (findPointerIndex != prewedding_INVALID_POINTER_ID) {
                float x = motionEvent.getX(findPointerIndex);
                float y = motionEvent.getY(findPointerIndex);
                if (!this.prewedding_mScaleGestureDetector.prewedding_isInProgress()) {
                    prewedding_adjustTranslation(view, x - this.prewedding_mPrevX, y - this.prewedding_mPrevY);
                }
            }
        } else if (actionMasked == 3) {
            this.prewedding_mActivePointerId = prewedding_INVALID_POINTER_ID;
        } else if (actionMasked == 6) {
            int i2 = (65280 & action) >> 8;
            if (motionEvent.getPointerId(i2) == this.prewedding_mActivePointerId) {
                if (i2 == 0) {
                    i = 1;
                }
                this.prewedding_mPrevX = motionEvent.getX(i);
                this.prewedding_mPrevY = motionEvent.getY(i);
                this.prewedding_mActivePointerId = motionEvent.getPointerId(i);
            }
        }
        return true;
    }

    private void prewedding_firePhotoEditorSDKListener(View view, boolean z) {
        Object tag = view.getTag();
        VideoMaker_PreWedding_OnPhotoEditorListener onPhotoEditorListener = this.prewedding_mOnPhotoEditorListener;
        if (onPhotoEditorListener != null && tag != null && (tag instanceof VideoMaker_PreWedding_ViewType)) {
            if (z) {
                onPhotoEditorListener.onStartViewChangeListener((VideoMaker_PreWedding_ViewType) view.getTag());
            } else {
                onPhotoEditorListener.onStopViewChangeListener((VideoMaker_PreWedding_ViewType) view.getTag());
            }
        }
    }

    private boolean prewedding_isViewInBounds(View view, int i, int i2) {
        view.getDrawingRect(this.prewedding_outRect);
        view.getLocationOnScreen(this.prewedding_location);
        Rect rect = this.prewedding_outRect;
        int[] iArr = this.prewedding_location;
        rect.offset(iArr[0], iArr[1]);
        return this.prewedding_outRect.contains(i, i2);
    }


    public void setprewedding_onMultiTouchListener(OnMultiTouchListener onMultiTouchListener2) {
        this.prewedding_onMultiTouchListener = onMultiTouchListener2;
    }

    private class ScaleGestureListener extends VideoMaker_PreWedding_ScaleGestureDetector.SimpleOnScaleGestureListener {
        private float mPivotX;
        private float mPivotY;
        private final VideoMaker_PreWedding_Vector2D mPrevSpanVector;
        private VideoMaker_PreWedding_StrokeTextView strokeTextView;
        private int textSize;

        private ScaleGestureListener() {
            this.mPrevSpanVector = new VideoMaker_PreWedding_Vector2D();
            this.textSize = VideoMaker_PreWedding_MultiTouchListener.prewedding_INVALID_POINTER_ID;
        }

        public boolean onScaleBegin(View view, VideoMaker_PreWedding_ScaleGestureDetector scaleGestureDetector) {
            View findViewById = view.findViewById(R.id.tvPhotoEditorText);
            if (findViewById != null && (findViewById instanceof VideoMaker_PreWedding_StrokeTextView)) {
                VideoMaker_PreWedding_StrokeTextView strokeTextView2 = (VideoMaker_PreWedding_StrokeTextView) findViewById;
                this.strokeTextView = strokeTextView2;
                this.textSize = (int) strokeTextView2.getTextSize();
            }
            this.mPivotX = scaleGestureDetector.prewedding_getFocusX();
            this.mPivotY = scaleGestureDetector.prewedding_getFocusY();
            this.mPrevSpanVector.set(scaleGestureDetector.getCurrentSpanVector());
            return VideoMaker_PreWedding_MultiTouchListener.this.prewedding_mIsTextPinchZoomable;
        }

        public boolean onScale(View view, VideoMaker_PreWedding_ScaleGestureDetector scaleGestureDetector) {
            TransformInfo transformInfo = new TransformInfo();
            transformInfo.prewedding_deltaScale = VideoMaker_PreWedding_MultiTouchListener.this.prewedding_isScaleEnabled ? scaleGestureDetector.getScaleFactor() : 1.0f;
            float f = 0.0f;
            transformInfo.prewedding_deltaAngle = VideoMaker_PreWedding_MultiTouchListener.this.prewedding_isRotateEnabled ? VideoMaker_PreWedding_Vector2D.getAngle(this.mPrevSpanVector, scaleGestureDetector.getCurrentSpanVector()) : 0.0f;
            transformInfo.prewedding_deltaX = VideoMaker_PreWedding_MultiTouchListener.this.prewedding_isTranslateEnabled ? scaleGestureDetector.prewedding_getFocusX() - this.mPivotX : 0.0f;
            if (VideoMaker_PreWedding_MultiTouchListener.this.prewedding_isTranslateEnabled) {
                f = scaleGestureDetector.prewedding_getFocusY() - this.mPivotY;
            }
            transformInfo.prewedding_deltaY = f;
            transformInfo.prewedding_pivotX = this.mPivotX;
            transformInfo.prewedding_pivotY = this.mPivotY;
            transformInfo.prewedding_minimumScale = VideoMaker_PreWedding_MultiTouchListener.this.prewedding_minimumScale;
            transformInfo.prewedding_maximumScale = VideoMaker_PreWedding_MultiTouchListener.this.prewedding_maximumScale;
            VideoMaker_PreWedding_MultiTouchListener.prewedding_move(VideoMaker_PreWedding_MultiTouchListener.this.prewedding_mContext, view, transformInfo, this.strokeTextView, this.textSize);
            return !VideoMaker_PreWedding_MultiTouchListener.this.prewedding_mIsTextPinchZoomable;
        }

        public void onScaleEnd(View view, VideoMaker_PreWedding_ScaleGestureDetector scaleGestureDetector) {
            super.onScaleEnd(view, scaleGestureDetector);
            this.textSize = VideoMaker_PreWedding_MultiTouchListener.prewedding_INVALID_POINTER_ID;
            this.strokeTextView = null;
        }
    }

    private class TransformInfo {
        float prewedding_deltaAngle;
        float prewedding_deltaScale;
        float prewedding_deltaX;
        float prewedding_deltaY;
        float prewedding_maximumScale;
        float prewedding_minimumScale;
        float prewedding_pivotX;
        float prewedding_pivotY;

        private TransformInfo() {
        }
    }


    public void setOnGestureControl(OnGestureControl onGestureControl) {
        this.prewedding_mOnGestureControl = onGestureControl;
    }

    private final class GestureListener extends GestureDetector.SimpleOnGestureListener {
        private GestureListener() {
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (VideoMaker_PreWedding_MultiTouchListener.this.prewedding_mOnGestureControl == null) {
                return true;
            }
            VideoMaker_PreWedding_MultiTouchListener.this.prewedding_mOnGestureControl.onClick();
            return true;
        }

        public void onLongPress(MotionEvent motionEvent) {
            super.onLongPress(motionEvent);
            if (VideoMaker_PreWedding_MultiTouchListener.this.prewedding_mOnGestureControl != null) {
                VideoMaker_PreWedding_MultiTouchListener.this.prewedding_mOnGestureControl.onLongClick();
            }
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (VideoMaker_PreWedding_MultiTouchListener.this.prewedding_mOnGestureControl == null) {
                return true;
            }
            VideoMaker_PreWedding_MultiTouchListener.this.prewedding_mOnGestureControl.onDoubleClick();
            return true;
        }

        public boolean onDown(MotionEvent motionEvent) {
            if (VideoMaker_PreWedding_MultiTouchListener.this.prewedding_mOnGestureControl != null) {
                VideoMaker_PreWedding_MultiTouchListener.this.prewedding_mOnGestureControl.onSingleTap();
            }
            return super.onDown(motionEvent);
        }
    }
}
