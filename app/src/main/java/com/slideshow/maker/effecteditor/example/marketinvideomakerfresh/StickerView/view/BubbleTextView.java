package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.StickerView.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.MotionEventCompat;


import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.StickerView.model.BubblePropertyModel;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.StickerView.utils.DensityUtils;
import com.triple.photo.video.maker.R;

import org.apache.commons.io.IOUtils;

import java.util.Arrays;


public class BubbleTextView extends AppCompatImageView {
    private static final float BITMAP_SCALE = 0.7f;
    private static final String TAG = "BubbleTextView";
    private float MAX_SCALE;
    private float MIN_SCALE;
    private String StickerPath;
    private float baseline;
    private final long bubbleId;
    private Canvas canvasText;
    Rect clickableRect;
    private final String defaultStr;
    private Bitmap deleteBitmap;
    private int deleteBitmapHeight;
    private int deleteBitmapWidth;
    private DisplayMetrics dm;
    private final long doubleClickTimeLimit;
    private Rect dst_delete;
    private Rect dst_flipV;
    private Rect dst_resize;
    private Rect dst_top;
    private Bitmap flipVBitmap;
    private int flipVBitmapHeight;
    private int flipVBitmapWidth;
    private Paint.FontMetrics fm;
    private int fontColor;
    int fontPos;
    private double halfDiagonalLength;
    private boolean isDown;
    private boolean isInBitmap;
    private boolean isInEdit;
    private boolean isInResize;
    private boolean isInSide;
    boolean isInit;
    private boolean isMove;
    private boolean isPointerDown;
    private boolean isTop;
    private boolean isUp;
    private int itmColor;
    private float lastLength;
    private float lastRotateDegree;
    private float lastX;
    private float lastY;
    private Paint localPaint;
    private Bitmap mBitmap;
    private final float mDefaultMargin;
    private final float mDefultSize;
    private long mEndDuration;
    private TextPaint mFontPaint;
    private float mFontSize;
    private float mMargin;
    private final float mMaxFontSize;
    private final float mMinFontSize;
    private int mScreenHeight;
    private int mScreenwidth;
    private long mStartDuration;
    private String mStr;
    private Matrix matrix;
    int maxWidth;
    private PointF mid;
    private final float moveLimitDis;
    private float oldDis;
    private OperationListener operationListener;
    private Bitmap originBitmap;
    private float oringinWidth;
    private final float pointerLimitDis;
    private final float pointerZoomCoeff;
    private long preClicktime;
    private Bitmap resizeBitmap;
    private int resizeBitmapHeight;
    private int resizeBitmapWidth;
    private int topBitmapHeight;
    private int topBitmapWidth;
    private Typeface typeface;


    public interface OperationListener {
        void onDeleteClick();

        void onDoubleClick(BubbleTextView bubbleTextView);

        void onEdit(BubbleTextView bubbleTextView);

        void onTop(BubbleTextView bubbleTextView);
    }

    public BubbleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.pointerLimitDis = 20.0f;
        this.pointerZoomCoeff = 0.09f;
        this.moveLimitDis = 0.5f;
        this.fontPos = -1;
        this.mDefultSize = 14.0f;
        this.mMaxFontSize = 25.0f;
        this.mMinFontSize = 14.0f;
        this.mDefaultMargin = 20.0f;
        this.doubleClickTimeLimit = 200;
        this.maxWidth = 0;
        this.isInit = true;
        this.mid = new PointF();
        this.isPointerDown = false;
        this.isInResize = false;
        this.matrix = new Matrix();
        this.StickerPath = "";
        this.isInEdit = true;
        this.MIN_SCALE = 0.5f;
        this.MAX_SCALE = 1.5f;
        this.oringinWidth = 0.0f;
        this.mStartDuration = 0;
        this.mEndDuration = 4000;
        this.mStr = "";
        this.mFontSize = 14.0f;
        this.mMargin = 20.0f;
        this.isDown = false;
        this.isMove = false;
        this.isUp = false;
        this.isTop = true;
        this.itmColor = -1;
        this.defaultStr = getContext().getString(R.string.double_click_input_text);
        this.fontColor = -16777216;
        this.bubbleId = 0;
        init();
    }

    public BubbleTextView(Context context) {
        super(context);
        this.pointerLimitDis = 20.0f;
        this.pointerZoomCoeff = 0.09f;
        this.moveLimitDis = 0.5f;
        this.fontPos = -1;
        this.mDefultSize = 14.0f;
        this.mMaxFontSize = 25.0f;
        this.mMinFontSize = 14.0f;
        this.mDefaultMargin = 20.0f;
        this.doubleClickTimeLimit = 200;
        this.maxWidth = 0;
        this.isInit = true;
        this.mid = new PointF();
        this.isPointerDown = false;
        this.isInResize = false;
        this.matrix = new Matrix();
        this.StickerPath = "";
        this.isInEdit = true;
        this.MIN_SCALE = 0.5f;
        this.MAX_SCALE = 1.5f;
        this.oringinWidth = 0.0f;
        this.mStartDuration = 0;
        this.mEndDuration = 4000;
        this.mStr = "";
        this.mFontSize = 14.0f;
        this.mMargin = 20.0f;
        this.isDown = false;
        this.isMove = false;
        this.isUp = false;
        this.isTop = true;
        this.itmColor = -1;
        this.defaultStr = getContext().getString(R.string.double_click_input_text);
        this.fontColor = -16777216;
        this.typeface = Typeface.DEFAULT;
        this.bubbleId = 0;
        init();
    }

    public BubbleTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.pointerLimitDis = 20.0f;
        this.pointerZoomCoeff = 0.09f;
        this.moveLimitDis = 0.5f;
        this.fontPos = -1;
        this.mDefultSize = 14.0f;
        this.mMaxFontSize = 25.0f;
        this.mMinFontSize = 14.0f;
        this.mDefaultMargin = 20.0f;
        this.doubleClickTimeLimit = 200;
        this.maxWidth = 0;
        this.isInit = true;
        this.mid = new PointF();
        this.isPointerDown = false;
        this.isInResize = false;
        this.matrix = new Matrix();
        this.StickerPath = "";
        this.isInEdit = true;
        this.MIN_SCALE = 0.5f;
        this.MAX_SCALE = 1.5f;
        this.oringinWidth = 0.0f;
        this.mStartDuration = 0;
        this.mEndDuration = 4000;
        this.mStr = "";
        this.mFontSize = 14.0f;
        this.mMargin = 20.0f;
        this.isDown = false;
        this.isMove = false;
        this.isUp = false;
        this.isTop = true;
        this.itmColor = -1;
        this.defaultStr = getContext().getString(R.string.double_click_input_text);
        this.fontColor = -16777216;
        this.typeface = Typeface.DEFAULT;
        this.bubbleId = 0;
        init();
    }

    public BubbleTextView(Context context, int i, long j) {
        super(context);
        this.pointerLimitDis = 20.0f;
        this.pointerZoomCoeff = 0.09f;
        this.moveLimitDis = 0.5f;
        this.fontPos = -1;
        this.mDefultSize = 14.0f;
        this.mMaxFontSize = 25.0f;
        this.mMinFontSize = 14.0f;
        this.mDefaultMargin = 20.0f;
        this.doubleClickTimeLimit = 200;
        this.maxWidth = 0;
        this.isInit = true;
        this.mid = new PointF();
        this.isPointerDown = false;
        this.isInResize = false;
        this.matrix = new Matrix();
        this.StickerPath = "";
        this.isInEdit = true;
        this.MIN_SCALE = 0.5f;
        this.MAX_SCALE = 1.5f;
        this.oringinWidth = 0.0f;
        this.mStartDuration = 0;
        this.mEndDuration = 4000;
        this.mStr = "";
        this.mFontSize = 14.0f;
        this.mMargin = 20.0f;
        this.isDown = false;
        this.isMove = false;
        this.isUp = false;
        this.isTop = true;
        this.itmColor = -1;
        this.defaultStr = getContext().getString(R.string.double_click_input_text);
        this.fontColor = i;
        this.bubbleId = j;
        init();
    }

    public static String wrapText(String str, int i, Paint paint) {
        String[] split = str.split(" ");
        Log.d("CheckArraysFor_old", "" + Arrays.asList(split));
        String str2 = "";
        String str3 = str2;
        for (String str4 : split) {
            Log.d("CheckArraysFor_old", "Size--- " + (paint.measureText(str3) + paint.measureText(str4)) + " textviewWidth--- " + i);
            if (paint.measureText(str3) + paint.measureText(str4) < ((float) i)) {
                str3 = str3 + " " + str4;
                Log.d("CheckArraysFor_old", "single line");
            } else {
                str2 = str2 + str3 + IOUtils.LINE_SEPARATOR_UNIX;
                Log.d("CheckArraysFor_old", "newlineadded");
                str3 = str4;
            }
        }
        return str2.replaceFirst(" ", "") + str3;
    }

    public static float getWidthOfText(String str) {
        Paint paint = new Paint();
        paint.setTextSize(64.0f);
        return paint.measureText(str, 0, str.length());
    }

    public String getStickerPath() {
        return this.StickerPath;
    }

    public void setStickerPath(String str) {
        this.StickerPath = str;
    }

    public void setFontColor(int i) {
        this.fontColor = i;
        this.mFontPaint.setColor(i);
        invalidate();
    }

    public void setFontStyle(Typeface typeface) {
        this.typeface = typeface;
        this.mFontPaint.setTypeface(typeface);
        invalidate();
    }

    private void init() {
        this.dm = getResources().getDisplayMetrics();
        this.dst_delete = new Rect();
        this.dst_resize = new Rect();
        this.dst_flipV = new Rect();
        this.dst_top = new Rect();
        Paint paint = new Paint();
        this.localPaint = paint;
        paint.setColor(getResources().getColor(R.color.white));
        this.localPaint.setAntiAlias(true);
        this.localPaint.setDither(true);
        this.localPaint.setStyle(Paint.Style.STROKE);
        this.localPaint.setStrokeWidth(2.0f);
        this.mScreenwidth = this.dm.widthPixels;
        this.mScreenHeight = this.dm.heightPixels;
        this.mFontSize = 14.0f;
        TextPaint textPaint = new TextPaint();
        this.mFontPaint = textPaint;
        textPaint.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, this.mFontSize, this.dm));
        this.mFontPaint.setColor(this.fontColor);
        this.mFontPaint.setTypeface(this.typeface);
        this.mFontPaint.setTextAlign(Paint.Align.CENTER);
        this.mFontPaint.setAntiAlias(true);
        Paint.FontMetrics fontMetrics = this.mFontPaint.getFontMetrics();
        this.fm = fontMetrics;
        this.baseline = fontMetrics.descent - this.fm.ascent;
        this.isInit = true;
        this.mStr = this.defaultStr;
    }

    public Rect getClickableRect() {
        return this.clickableRect;
    }

    public void setClickableRect(Rect rect) {
        this.clickableRect = rect;
    }

    public long getmStartDuration() {
        return this.mStartDuration;
    }

    public void setmStartDuration(long j) {
        this.mStartDuration = j;
    }

    public long getmEndDuration() {
        return this.mEndDuration;
    }

    public void setmEndDuration(long j) {
        this.mEndDuration = j;
    }

    public int getColor() {
        return this.itmColor;
    }

    public void setColor(int i) {
        this.itmColor = i;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        int i;
        String[] strArr;
        if (this.mBitmap != null) {
            float[] fArr = new float[9];
            this.matrix.getValues(fArr);
            int i2 = 2;
            float f = fArr[2] + (fArr[0] * 0.0f) + (fArr[1] * 0.0f);
            float f2 = (fArr[3] * 0.0f) + (fArr[4] * 0.0f) + fArr[5];
            float width = (fArr[0] * ((float) this.mBitmap.getWidth())) + (fArr[1] * 0.0f) + fArr[2];
            float width2 = (fArr[3] * ((float) this.mBitmap.getWidth())) + (fArr[4] * 0.0f) + fArr[5];
            float height = (fArr[0] * 0.0f) + (fArr[1] * ((float) this.mBitmap.getHeight())) + fArr[2];
            float height2 = (fArr[3] * 0.0f) + (fArr[4] * ((float) this.mBitmap.getHeight())) + fArr[5];
            float width3 = (fArr[0] * ((float) this.mBitmap.getWidth())) + (fArr[1] * ((float) this.mBitmap.getHeight())) + fArr[2];
            float width4 = (fArr[3] * ((float) this.mBitmap.getWidth())) + (fArr[4] * ((float) this.mBitmap.getHeight())) + fArr[5];
            canvas.save();
            Bitmap copy = this.originBitmap.copy(Bitmap.Config.ARGB_8888, true);
            this.mBitmap = copy;
            this.canvasText.setBitmap(copy);
            this.canvasText.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            float applyDimension = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 15.0f, this.dm);
            float f3 = fArr[0];
            float f4 = fArr[3];
            Math.sqrt((double) ((f3 * f3) + (f4 * f4)));
            this.mFontSize = 14.0f;
            float f5 = applyDimension * 3.0f;
            this.maxWidth = (int) (((float) this.mBitmap.getWidth()) - f5);
            this.mFontPaint.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, this.mFontSize, this.dm));
            String[] split = wrapText(this.mStr, (int) (((float) this.mBitmap.getWidth()) - f5), this.mFontPaint).split(IOUtils.LINE_SEPARATOR_UNIX);
            Log.d("CheckArraysFor", "" + Arrays.asList(split));
            float height3 = ((((float) (this.mBitmap.getHeight() / 2)) - (((((float) split.length) * (this.baseline + this.fm.leading)) + this.baseline) / 2.0f)) - 10.0f) + this.baseline;
            int length = split.length;
            int i3 = 0;
            while (i3 < length) {
                String str = split[i3];
                if (TextUtils.isEmpty(str)) {
                    strArr = split;
                    i = length;
                } else {
                    strArr = split;
                    i = length;
                    this.canvasText.drawText(str, (float) (this.mBitmap.getWidth() / i2), height3 + 20.0f, this.mFontPaint);
                    height3 += this.baseline + this.fm.leading;
                }
                i3++;
                split = strArr;
                length = i;
                i2 = 2;
            }
            canvas.drawBitmap(this.mBitmap, this.matrix, null);
            this.dst_delete.left = (int) (width - ((float) (this.deleteBitmapWidth / 2)));
            this.dst_delete.right = (int) (((float) (this.deleteBitmapWidth / 2)) + width);
            this.dst_delete.top = (int) (width2 - ((float) (this.deleteBitmapHeight / 2)));
            this.dst_delete.bottom = (int) (((float) (this.deleteBitmapHeight / 2)) + width2);
            this.dst_resize.left = (int) (width3 - ((float) (this.resizeBitmapWidth / 2)));
            this.dst_resize.right = (int) (width3 + ((float) (this.resizeBitmapWidth / 2)));
            this.dst_resize.top = (int) (width4 - ((float) (this.resizeBitmapHeight / 2)));
            this.dst_resize.bottom = (int) (((float) (this.resizeBitmapHeight / 2)) + width4);
            this.dst_top.left = (int) (f - ((float) (this.topBitmapWidth / 2)));
            this.dst_top.right = (int) (((float) (this.topBitmapWidth / 2)) + f);
            this.dst_top.top = (int) (f2 - ((float) (this.topBitmapHeight / 2)));
            this.dst_top.bottom = (int) (((float) (this.topBitmapHeight / 2)) + f2);
            if (this.isInEdit) {
                canvas.drawLine(f, f2, width, width2, this.localPaint);
                canvas.drawLine(width, width2, width3, width4, this.localPaint);
                canvas.drawLine(height, height2, width3, width4, this.localPaint);
                canvas.drawLine(height, height2, f, f2, this.localPaint);
                canvas.drawBitmap(this.deleteBitmap, (Rect) null, this.dst_delete, (Paint) null);
                canvas.drawBitmap(this.resizeBitmap, (Rect) null, this.dst_resize, (Paint) null);
            }
            canvas.restore();
        }
    }

    public void setText(String str) {
        this.mStr = str;
        invalidate();
    }

    @Override
    public void setImageResource(int i) {
        this.matrix.reset();
        setBitmap(Bitmap.createBitmap(500, 150, Bitmap.Config.ARGB_8888));
    }

    public void setImageResource(int i, BubblePropertyModel bubblePropertyModel) {
        this.matrix.reset();
        setBitmap(Bitmap.createBitmap(500, 150, Bitmap.Config.ARGB_8888));
    }



    public void setBitmap(Bitmap bitmap, BubblePropertyModel bubblePropertyModel) {
        this.mFontSize = 14.0f;
        this.originBitmap = bitmap;
        this.mBitmap = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        this.canvasText = new Canvas(this.mBitmap);
        setDiagonalLength();
        initBitmaps();
        int width = this.mBitmap.getWidth();
        int height = this.mBitmap.getHeight();
        float f = (float) width;
        this.oringinWidth = f;
        this.mStr = bubblePropertyModel.getText();
        float scaling = (bubblePropertyModel.getScaling() * ((float) this.mScreenwidth)) / ((float) this.mBitmap.getWidth());
        float f2 = this.MAX_SCALE;
        if (scaling <= f2) {
            f2 = this.MIN_SCALE;
        }
        scaling = f2;
        float f3 = (float) (width >> 1);
        float f4 = (float) (height >> 1);
        this.matrix.postRotate(-((float) Math.toDegrees((double) bubblePropertyModel.getDegree())), f3, f4);
        this.matrix.postScale(scaling, scaling, f3, f4);
        float f5 = bubblePropertyModel.getxLocation() * ((float) this.mScreenwidth);
        float applyDimension = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 22.0f, this.dm);
        this.matrix.postTranslate((f5 - ((f * scaling) / 2.0f)) - applyDimension, ((bubblePropertyModel.getyLocation() * ((float) this.mScreenwidth)) - ((((float) height) * scaling) / 2.0f)) - applyDimension);
        invalidate();
    }

    public void setBitmap(Bitmap bitmap) {
        this.mFontSize = 14.0f;
        this.originBitmap = bitmap;
        this.mBitmap = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        this.canvasText = new Canvas(this.mBitmap);
        setDiagonalLength();
        initBitmaps();
        int width = this.mBitmap.getWidth();
        int height = this.mBitmap.getHeight();
        this.oringinWidth = (float) width;
        DensityUtils.dip2px(getContext(), 50.0f);
        Matrix matrix = this.matrix;
        int i = this.mScreenwidth;
        matrix.postTranslate((float) ((i / 2) - (width / 2)), (float) ((i / 2) - (height / 2)));
        invalidate();
    }

    private void setDiagonalLength() {
        this.halfDiagonalLength = Math.hypot((double) this.mBitmap.getWidth(), (double) this.mBitmap.getHeight()) / 2.0d;
    }

    private void initBitmaps() {
        float f = (float) (this.mScreenwidth / 8);
        if (((float) this.mBitmap.getWidth()) < f) {
            this.MIN_SCALE = 1.0f;
        } else {
            this.MIN_SCALE = (f * 1.0f) / ((float) this.mBitmap.getWidth());
        }
        int width = this.mBitmap.getWidth();
        int i = this.mScreenwidth;
        if (width > i) {
            this.MAX_SCALE = 1.0f;
        } else {
            this.MAX_SCALE = (((float) i) * 1.0f) / ((float) this.mBitmap.getWidth());
        }
        this.deleteBitmap = BitmapFactory.decodeResource(getResources(), R.mipmap.icon_delete);
        this.flipVBitmap = BitmapFactory.decodeResource(getResources(), R.mipmap.icon_flip);
        this.resizeBitmap = BitmapFactory.decodeResource(getResources(), R.mipmap.icon_resize);
        this.deleteBitmapWidth = (int) (((float) this.deleteBitmap.getWidth()) * 0.7f);
        this.deleteBitmapHeight = (int) (((float) this.deleteBitmap.getHeight()) * 0.7f);
        this.resizeBitmapWidth = (int) (((float) this.resizeBitmap.getWidth()) * 0.7f);
        this.resizeBitmapHeight = (int) (((float) this.resizeBitmap.getHeight()) * 0.7f);
        this.flipVBitmapWidth = (int) (((float) this.flipVBitmap.getWidth()) * 0.7f);
        this.flipVBitmapHeight = (int) (((float) this.flipVBitmap.getHeight()) * 0.7f);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = MotionEventCompat.getActionMasked(motionEvent);
        boolean handled = true;
        isInBitmap = false;
        switch (action) {
            case MotionEvent.ACTION_DOWN:
                if (isInButton(motionEvent, dst_delete)) {
                    if (operationListener != null) {
                        operationListener.onDeleteClick();
                    }
                    isDown = false;
                } else if (isInResize(motionEvent)) {
                    isInResize = true;
                    lastRotateDegree = rotationToStartPoint(motionEvent);
                    midPointToStartPoint(motionEvent);
                    lastLength = diagonalLength(motionEvent);
                    isDown = false;
                } else if (isInButton(motionEvent, dst_flipV)) {
                    PointF localPointF = new PointF();
                    midDiagonalPoint(localPointF);
                    matrix.postScale(-1.0F, 1.0F, localPointF.x, localPointF.y);
                    isDown = false;
                    invalidate();
                } else if (isInButton(motionEvent, dst_top)) {

                    bringToFront();
                    if (operationListener != null) {
                        operationListener.onTop(this);
                    }
                    isDown = false;
                } else if (isInBitmap(motionEvent)) {
                    isInSide = true;
                    lastX = motionEvent.getX(0);
                    lastY = motionEvent.getY(0);
                    isDown = true;
                    isMove = false;
                    isPointerDown = false;
                    isUp = false;
                    isInBitmap = true;

                    long currentTime = System.currentTimeMillis();
                    Log.d(TAG, (currentTime - preClicktime) + "");
                    if (currentTime - preClicktime > doubleClickTimeLimit) {
                        preClicktime = currentTime;
                    } else {
                        if (isInEdit && operationListener != null) {
                            operationListener.onDoubleClick(this);
                        }
                    }

                } else {
                    handled = false;
                }
                break;
            case MotionEvent.ACTION_POINTER_DOWN:
                if (spacing(motionEvent) > pointerLimitDis) {
                    oldDis = spacing(motionEvent);
                    isPointerDown = true;
                    midPointToStartPoint(motionEvent);
                } else {
                    isPointerDown = false;
                }
                isInSide = false;
                isInResize = false;
                break;
            case MotionEvent.ACTION_MOVE:
                if (isPointerDown) {
                    float scale;
                    float disNew = spacing(motionEvent);
                    if (disNew == 0 || disNew < pointerLimitDis) {
                        scale = 1;
                    } else {
                        scale = disNew / oldDis;

                        scale = (scale - 1) * pointerZoomCoeff + 1;
                    }
                    float scaleTemp = (scale * Math.abs(dst_flipV.left - dst_resize.left)) / oringinWidth;
                    if (((scaleTemp <= MIN_SCALE)) && scale < 1 ||
                            (scaleTemp >= MAX_SCALE) && scale > 1) {
                        scale = 1;
                    } else {
                        lastLength = diagonalLength(motionEvent);
                    }
                    matrix.postScale(scale, scale, mid.x, mid.y);
                    invalidate();
                } else if (isInResize) {
                    matrix.postRotate((rotationToStartPoint(motionEvent) - lastRotateDegree) * 2, mid.x, mid.y);
                    lastRotateDegree = rotationToStartPoint(motionEvent);

                    float scale = diagonalLength(motionEvent) / lastLength;

                    if (((diagonalLength(motionEvent) / halfDiagonalLength <= MIN_SCALE)) && scale < 1 ||
                            (diagonalLength(motionEvent) / halfDiagonalLength >= MAX_SCALE) && scale > 1) {
                        scale = 1;
                        if (!isInResize(motionEvent)) {
                            isInResize = false;
                        }
                    } else {
                        lastLength = diagonalLength(motionEvent);
                    }
                    matrix.postScale(scale, scale, mid.x, mid.y);

                    invalidate();
                } else if (isInSide) {
                    float x = motionEvent.getX(0);
                    float y = motionEvent.getY(0);

                    if (!isMove && Math.abs(x - lastX) < moveLimitDis
                            && Math.abs(y - lastY) < moveLimitDis) {
                        isMove = false;
                    } else {
                        isMove = true;
                    }
                    matrix.postTranslate(x - lastX, y - lastY);
                    lastX = x;
                    lastY = y;
                    invalidate();
                }
                break;
            case MotionEvent.ACTION_CANCEL:
            case MotionEvent.ACTION_UP:
                isInResize = false;
                isInSide = false;
                isPointerDown = false;
                isUp = true;
                break;

        }
        if (handled && operationListener != null) {
            operationListener.onEdit(this);
        }
        return handled;
    }




    public BubblePropertyModel calculate(BubblePropertyModel bubblePropertyModel) {
        float[] fArr = new float[9];
        this.matrix.getValues(fArr);
        float f = fArr[2];
        float f2 = fArr[5];
        Log.d(TAG, "tx : " + f + " ty : " + f2);
        float f3 = fArr[0];
        float f4 = fArr[3];
        float sqrt = (float) Math.sqrt((double) ((f3 * f3) + (f4 * f4)));
        Log.d(TAG, "rScale : " + sqrt);
        float round = (float) Math.round(Math.atan2((double) fArr[1], (double) fArr[0]) * 57.29577951308232d);
        Log.d(TAG, "rAngle : " + round);
        float centerX = (float) ((this.dst_top.centerX() + this.dst_resize.centerX()) / 2);
        float centerY = (float) ((this.dst_top.centerY() + this.dst_resize.centerY()) / 2);
        Log.d(TAG, "midX : " + centerX + " midY : " + centerY);
        bubblePropertyModel.setDegree((float) Math.toRadians((double) round));
        bubblePropertyModel.setBubbleId(this.bubbleId);
        bubblePropertyModel.setScaling((((float) this.mBitmap.getWidth()) * sqrt) / ((float) this.mScreenwidth));
        Log.d(TAG, " x " + (centerX / ((float) this.mScreenwidth)) + " y " + (centerY / ((float) this.mScreenwidth)));
        bubblePropertyModel.setxLocation(centerX / ((float) this.mScreenwidth));
        bubblePropertyModel.setyLocation(centerY / ((float) this.mScreenwidth));
        bubblePropertyModel.setText(this.mStr);
        return bubblePropertyModel;
    }

    private boolean isInBitmap(MotionEvent motionEvent) {

        float[] arrayOfFloat1 = new float[9];
        this.matrix.getValues(arrayOfFloat1);
        float f1 = 0.0F * arrayOfFloat1[0] + 0.0F * arrayOfFloat1[1] + arrayOfFloat1[2];
        float f2 = 0.0F * arrayOfFloat1[3] + 0.0F * arrayOfFloat1[4] + arrayOfFloat1[5];
        float f3 = arrayOfFloat1[0] * this.mBitmap.getWidth() + 0.0F * arrayOfFloat1[1] + arrayOfFloat1[2];
        float f4 = arrayOfFloat1[3] * this.mBitmap.getWidth() + 0.0F * arrayOfFloat1[4] + arrayOfFloat1[5];
        float f5 = 0.0F * arrayOfFloat1[0] + arrayOfFloat1[1] * this.mBitmap.getHeight() + arrayOfFloat1[2];
        float f6 = 0.0F * arrayOfFloat1[3] + arrayOfFloat1[4] * this.mBitmap.getHeight() + arrayOfFloat1[5];
        float f7 = arrayOfFloat1[0] * this.mBitmap.getWidth() + arrayOfFloat1[1] * this.mBitmap.getHeight() + arrayOfFloat1[2];
        float f8 = arrayOfFloat1[3] * this.mBitmap.getWidth() + arrayOfFloat1[4] * this.mBitmap.getHeight() + arrayOfFloat1[5];
        float[] arrayOfFloat2 = new float[4];
        float[] arrayOfFloat3 = new float[4];
        arrayOfFloat2[0] = f1;
        arrayOfFloat2[1] = f3;
        arrayOfFloat2[2] = f7;
        arrayOfFloat2[3] = f5;
        arrayOfFloat3[0] = f2;
        arrayOfFloat3[1] = f4;
        arrayOfFloat3[2] = f8;
        arrayOfFloat3[3] = f6;
        return pointInRect(arrayOfFloat2, arrayOfFloat3, motionEvent.getX(0), motionEvent.getY(0));










    }

    private boolean  pointInRect(float[] xRange, float[] yRange, float x, float y) {

        double a1 = Math.hypot(xRange[0] - xRange[1], yRange[0] - yRange[1]);
        double a2 = Math.hypot(xRange[1] - xRange[2], yRange[1] - yRange[2]);
        double a3 = Math.hypot(xRange[3] - xRange[2], yRange[3] - yRange[2]);
        double a4 = Math.hypot(xRange[0] - xRange[3], yRange[0] - yRange[3]);

        double b1 = Math.hypot(x - xRange[0], y - yRange[0]);
        double b2 = Math.hypot(x - xRange[1], y - yRange[1]);
        double b3 = Math.hypot(x - xRange[2], y - yRange[2]);
        double b4 = Math.hypot(x - xRange[3], y - yRange[3]);
        double u1 = (a1 + b1 + b2) / 2;
        double u2 = (a2 + b2 + b3) / 2;
        double u3 = (a3 + b3 + b4) / 2;
        double u4 = (a4 + b4 + b1) / 2;

        double s = a1 * a2;
        double ss = Math.sqrt(u1 * (u1 - a1) * (u1 - b1) * (u1 - b2))
                + Math.sqrt(u2 * (u2 - a2) * (u2 - b2) * (u2 - b3))
                + Math.sqrt(u3 * (u3 - a3) * (u3 - b3) * (u3 - b4))
                + Math.sqrt(u4 * (u4 - a4) * (u4 - b4) * (u4 - b1));
        return Math.abs(s - ss) < 0.5;













    }

    private boolean isInButton(MotionEvent motionEvent, Rect rect) {
        int left = rect.left;
        int right = rect.right;
        int top = rect.top;
        int bottom = rect.bottom;
        return motionEvent.getX(0) >= left && motionEvent.getX(0) <= right && motionEvent.getY(0) >= top && motionEvent.getY(0) <= bottom;
    }

    private boolean isInResize(MotionEvent motionEvent) {
        int left = -20 + this.dst_resize.left;
        int top = -20 + this.dst_resize.top;
        int right = 20 + this.dst_resize.right;
        int bottom = 20 + this.dst_resize.bottom;
        return motionEvent.getX(0) >= left && motionEvent.getX(0) <= right && motionEvent.getY(0) >= top && motionEvent.getY(0) <= bottom;

    }

    private void midPointToStartPoint(MotionEvent motionEvent) {
        float[] arrayOfFloat = new float[9];
        matrix.getValues(arrayOfFloat);
        float f1 = 0.0f * arrayOfFloat[0] + 0.0f * arrayOfFloat[1] + arrayOfFloat[2];
        float f2 = 0.0f * arrayOfFloat[3] + 0.0f * arrayOfFloat[4] + arrayOfFloat[5];
        float f3 = f1 + motionEvent.getX(0);
        float f4 = f2 + motionEvent.getY(0);
        mid.set(f3 / 2, f4 / 2);
    }

    private void midDiagonalPoint(PointF pointF) {
        float[] arrayOfFloat = new float[9];
        this.matrix.getValues(arrayOfFloat);
        float f1 = 0.0F * arrayOfFloat[0] + 0.0F * arrayOfFloat[1] + arrayOfFloat[2];
        float f2 = 0.0F * arrayOfFloat[3] + 0.0F * arrayOfFloat[4] + arrayOfFloat[5];
        float f3 = arrayOfFloat[0] * this.mBitmap.getWidth() + arrayOfFloat[1] * this.mBitmap.getHeight() + arrayOfFloat[2];
        float f4 = arrayOfFloat[3] * this.mBitmap.getWidth() + arrayOfFloat[4] * this.mBitmap.getHeight() + arrayOfFloat[5];
        float f5 = f1 + f3;
        float f6 = f2 + f4;
        pointF.set(f5 / 2.0F, f6 / 2.0F);
    }

    private float rotationToStartPoint(MotionEvent motionEvent) {
        float[] arrayOfFloat = new float[9];
        matrix.getValues(arrayOfFloat);
        float x = 0.0f * arrayOfFloat[0] + 0.0f * arrayOfFloat[1] + arrayOfFloat[2];
        float y = 0.0f * arrayOfFloat[3] + 0.0f * arrayOfFloat[4] + arrayOfFloat[5];
        double arc = Math.atan2(motionEvent.getY(0) - y, motionEvent.getX(0) - x);
        return (float) Math.toDegrees(arc);
    }

    private float diagonalLength(MotionEvent motionEvent) {
        float diagonalLength = (float) Math.hypot(motionEvent.getX(0) - mid.x, motionEvent.getY(0) - mid.y);
        return diagonalLength;
    }

    private float spacing(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 2) {
            float x = motionEvent.getX(0) - motionEvent.getX(1);
            float y = motionEvent.getY(0) - motionEvent.getY(1);
            return (float) Math.sqrt(x * x + y * y);
        } else {
            return 0;
        }
    }

    public void setOperationListener(OperationListener operationListener) {
        this.operationListener = operationListener;
    }

    public void setInEdit(boolean z) {
        this.isInEdit = z;
        invalidate();
    }

    private String[] autoSplit(String str, Paint paint, float f) {
        int length = str.length();
        float measureText = paint.measureText(str);
        int i = 0;
        if (measureText <= f) {
            return new String[]{str};
        }
        String[] strArr = new String[(int) Math.ceil((double) (measureText / f))];
        int i2 = 0;
        int i3 = 1;
        while (true) {
            if (i >= length) {
                break;
            }
            if (paint.measureText(str, i, i3) > f) {
                strArr[i2] = (String) str.subSequence(i, i3);
                i = i3;
                i2++;
            }
            if (i3 == length) {
                strArr[i2] = (String) str.subSequence(i, i3);
                break;
            }
            i3++;
        }
        return strArr;
    }

    public String getmStr() {
        return this.mStr;
    }

    public int getSelectedFontPos() {
        return this.fontPos;
    }

    public void setSelectedFontPos(int i) {
        this.fontPos = i;
    }
}
