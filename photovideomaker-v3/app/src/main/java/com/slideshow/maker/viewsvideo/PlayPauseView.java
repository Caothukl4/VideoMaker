package com.slideshow.maker.viewsvideo;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;

import com.triple.photo.video.maker.R;

public class PlayPauseView extends View {
    private boolean prewedding_isPlaying;
    private int prewedding_mAnimDuration = 200;
    private int prewedding_mBgColor = -1;
    private int prewedding_mBtnColor = -16777216;
    private int prewedding_mDirection = Direction.POSITIVE.value;
    private float prewedding_mGapWidth;
    private int prewedding_mHeight;
    private Path prewedding_mLeftPath;
    private float prewedding_mPadding;
    private Paint prewedding_mPaint;
    public PlayPauseListener prewedding_mPlayPauseListener;
    public float prewedding_mProgress;
    private float prewedding_mRadius;
    private Rect prewedding_mRect;
    private float prewedding_mRectHeight;
    private float prewedding_mRectLT;
    private float prewedding_mRectWidth;
    private Path prewedding_mRightPath;
    private int prewedding_mWidth;

    public interface PlayPauseListener {
        void pause();

        void play();
    }

    public PlayPauseView(Context context) {
        super(context);
    }

    public PlayPauseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public PlayPauseView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    @SuppressLint("ResourceType")
    private void init(Context context, AttributeSet attributeSet) {
        int[] PlayPauseView = {R.attr.anim_direction, R.attr.anim_duration, R.attr.bg_color, R.attr.btn_color, R.attr.gap_width, R.attr.space_padding};
        Paint paint = new Paint();
        this.prewedding_mPaint = paint;
        paint.setAntiAlias(true);
        this.prewedding_mLeftPath = new Path();
        this.prewedding_mRightPath = new Path();
        this.prewedding_mRect = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PlayPauseView);
        this.prewedding_mBgColor = obtainStyledAttributes.getColor(2, -1);
        this.prewedding_mBtnColor = obtainStyledAttributes.getColor(3, -16777216);
        this.prewedding_mGapWidth = (float) obtainStyledAttributes.getDimensionPixelSize(4, dp2px(context, 0.0f));
        this.prewedding_mPadding = (float) obtainStyledAttributes.getDimensionPixelSize(5, dp2px(context, 0.0f));
        this.prewedding_mDirection = obtainStyledAttributes.getInt(0, Direction.POSITIVE.value);
        this.prewedding_mAnimDuration = obtainStyledAttributes.getInt(1, 200);
        obtainStyledAttributes.recycle();
        setLayerType(1, (Paint) null);
    }


    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.prewedding_mWidth = MeasureSpec.getSize(i);
        this.prewedding_mHeight = MeasureSpec.getSize(i2);
        int mode = MeasureSpec.getMode(i);
        int mode2 = MeasureSpec.getMode(i2);
        if (mode == MeasureSpec.EXACTLY) {
            this.prewedding_mWidth = Math.min(this.prewedding_mWidth, this.prewedding_mHeight);
        } else {
            this.prewedding_mWidth = dp2px(getContext(), 50.0f);
        }
        if (mode2 == MeasureSpec.EXACTLY) {
            this.prewedding_mHeight = Math.min(this.prewedding_mWidth, this.prewedding_mHeight);
        } else {
            this.prewedding_mHeight = dp2px(getContext(), 50.0f);
        }
        int min = Math.min(this.prewedding_mWidth, this.prewedding_mHeight);
        this.prewedding_mHeight = min;
        this.prewedding_mWidth = min;
        setMeasuredDimension(min, min);
    }


    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.prewedding_mHeight = i;
        this.prewedding_mWidth = i;
        prewedding_initValue();
    }

    private void prewedding_initValue() {
        this.prewedding_mRadius = (float) (this.prewedding_mWidth / 2);
        float f = 0.0f;
        this.prewedding_mPadding = getSpacePadding() == 0.0f ? this.prewedding_mRadius / 3.0f : getSpacePadding();
        if (((double) getSpacePadding()) > ((double) this.prewedding_mRadius) / Math.sqrt(2.0d) || this.prewedding_mPadding < 0.0f) {
            this.prewedding_mPadding = this.prewedding_mRadius / 3.0f;
        }
        float sqrt = (float) ((((double) this.prewedding_mRadius) / Math.sqrt(2.0d)) - ((double) this.prewedding_mPadding));
        float f2 = this.prewedding_mRadius;
        float f3 = f2 - sqrt;
        this.prewedding_mRectLT = f3;
        this.prewedding_mRect.top = (int) f3;
        int i = (int) (f2 + sqrt);
        this.prewedding_mRect.bottom = i;
        this.prewedding_mRect.left = (int) this.prewedding_mRectLT;
        this.prewedding_mRect.right = i;
        float f4 = sqrt * 2.0f;
        this.prewedding_mRectWidth = f4;
        this.prewedding_mRectHeight = f4;
        this.prewedding_mGapWidth = getGapWidth() != 0.0f ? getGapWidth() : this.prewedding_mRectWidth / 3.0f;
        if (!this.prewedding_isPlaying) {
            f = 1.0f;
        }
        this.prewedding_mProgress = f;
        this.prewedding_mAnimDuration = getAnimDuration() < 0 ? 200 : getAnimDuration();
    }


    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.prewedding_mLeftPath.rewind();
        this.prewedding_mRightPath.rewind();
        this.prewedding_mPaint.setColor(this.prewedding_mBgColor);
        canvas.drawCircle((float) (this.prewedding_mWidth / 2), (float) (this.prewedding_mHeight / 2), this.prewedding_mRadius, this.prewedding_mPaint);
        float f = this.prewedding_mGapWidth;
        float f2 = this.prewedding_mProgress;
        float f3 = f * (1.0f - f2);
        float f4 = (this.prewedding_mRectWidth / 2.0f) - (f3 / 2.0f);
        float f5 = f4 * f2;
        float f6 = f4 + f3;
        float f7 = (f4 * 2.0f) + f3;
        float f8 = f7 - (f2 * f4);
        this.prewedding_mPaint.setColor(this.prewedding_mBtnColor);
        this.prewedding_mPaint.setStyle(Paint.Style.FILL);
        if (this.prewedding_mDirection == Direction.NEGATIVE.value) {
            Path path = this.prewedding_mLeftPath;
            float f9 = this.prewedding_mRectLT;
            path.moveTo(f9, f9);
            Path path2 = this.prewedding_mLeftPath;
            float f10 = this.prewedding_mRectLT;
            path2.lineTo(f5 + f10, this.prewedding_mRectHeight + f10);
            Path path3 = this.prewedding_mLeftPath;
            float f11 = this.prewedding_mRectLT;
            path3.lineTo(f4 + f11, this.prewedding_mRectHeight + f11);
            Path path4 = this.prewedding_mLeftPath;
            float f12 = this.prewedding_mRectLT;
            path4.lineTo(f4 + f12, f12);
            this.prewedding_mLeftPath.close();
            Path path5 = this.prewedding_mRightPath;
            float f13 = this.prewedding_mRectLT;
            path5.moveTo(f6 + f13, f13);
            Path path6 = this.prewedding_mRightPath;
            float f14 = this.prewedding_mRectLT;
            path6.lineTo(f6 + f14, this.prewedding_mRectHeight + f14);
            Path path7 = this.prewedding_mRightPath;
            float f15 = this.prewedding_mRectLT;
            path7.lineTo(f8 + f15, this.prewedding_mRectHeight + f15);
            Path path8 = this.prewedding_mRightPath;
            float f16 = this.prewedding_mRectLT;
            path8.lineTo(f7 + f16, f16);
            this.prewedding_mRightPath.close();
        } else {
            Path path9 = this.prewedding_mLeftPath;
            float f17 = this.prewedding_mRectLT;
            path9.moveTo(f5 + f17, f17);
            Path path10 = this.prewedding_mLeftPath;
            float f18 = this.prewedding_mRectLT;
            path10.lineTo(f18, this.prewedding_mRectHeight + f18);
            Path path11 = this.prewedding_mLeftPath;
            float f19 = this.prewedding_mRectLT;
            path11.lineTo(f4 + f19, this.prewedding_mRectHeight + f19);
            Path path12 = this.prewedding_mLeftPath;
            float f20 = this.prewedding_mRectLT;
            path12.lineTo(f4 + f20, f20);
            this.prewedding_mLeftPath.close();
            Path path13 = this.prewedding_mRightPath;
            float f21 = this.prewedding_mRectLT;
            path13.moveTo(f6 + f21, f21);
            Path path14 = this.prewedding_mRightPath;
            float f22 = this.prewedding_mRectLT;
            path14.lineTo(f6 + f22, this.prewedding_mRectHeight + f22);
            Path path15 = this.prewedding_mRightPath;
            float f23 = this.prewedding_mRectLT;
            path15.lineTo(f6 + f23 + f4, this.prewedding_mRectHeight + f23);
            Path path16 = this.prewedding_mRightPath;
            float f24 = this.prewedding_mRectLT;
            path16.lineTo(f8 + f24, f24);
            this.prewedding_mRightPath.close();
        }
        canvas.save();
        canvas.translate((this.prewedding_mRectHeight / 8.0f) * this.prewedding_mProgress, 0.0f);
        float f25 = this.prewedding_isPlaying ? 1.0f - this.prewedding_mProgress : this.prewedding_mProgress;
        float f26 = (float) (this.prewedding_mDirection == Direction.NEGATIVE.value ? -90 : 90);
        if (this.prewedding_isPlaying) {
            f25 += 1.0f;
        }
        canvas.rotate(f26 * f25, ((float) this.prewedding_mWidth) / 2.0f, ((float) this.prewedding_mHeight) / 2.0f);
        canvas.drawPath(this.prewedding_mLeftPath, this.prewedding_mPaint);
        canvas.drawPath(this.prewedding_mRightPath, this.prewedding_mPaint);
        canvas.restore();
    }

    public ValueAnimator prewedding_getPlayPauseAnim() {
        float[] fArr = new float[2];
        float f = 1.0f;
        fArr[0] = this.prewedding_isPlaying ? 1.0f : 0.0f;
        if (this.prewedding_isPlaying) {
            f = 0.0f;
        }
        fArr[1] = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setDuration((long) this.prewedding_mAnimDuration);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PlayPauseView.this.prewedding_mProgress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                PlayPauseView.this.invalidate();
            }
        });
        return ofFloat;
    }

    public void play() {
        if (prewedding_getPlayPauseAnim() != null) {
            prewedding_getPlayPauseAnim().cancel();
        }
        setprewedding_isPlaying(true);
        prewedding_getPlayPauseAnim().start();
    }

    public void pause() {
        if (prewedding_getPlayPauseAnim() != null) {
            prewedding_getPlayPauseAnim().cancel();
        }
        setprewedding_isPlaying(false);
        prewedding_getPlayPauseAnim().start();
    }

    public void prewedding_setPlayPauseListener(PlayPauseListener playPauseListener) {
        this.prewedding_mPlayPauseListener = playPauseListener;
        setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (PlayPauseView.this.isprewedding_isPlaying()) {
                    PlayPauseView.this.pause();
                    if (PlayPauseView.this.prewedding_mPlayPauseListener != null) {
                        PlayPauseView.this.prewedding_mPlayPauseListener.pause();
                        return;
                    }
                    return;
                }
                PlayPauseView.this.play();
                if (PlayPauseView.this.prewedding_mPlayPauseListener != null) {
                    PlayPauseView.this.prewedding_mPlayPauseListener.play();
                }
            }
        });
    }

    public int dp2px(Context context, float f) {
        return (int) ((context.getResources().getDisplayMetrics().density * f) + 0.5f);
    }

    public boolean isprewedding_isPlaying() {
        return this.prewedding_isPlaying;
    }

    public void setprewedding_isPlaying(boolean z) {
        this.prewedding_isPlaying = z;
    }

    public void setGapWidth(float f) {
        this.prewedding_mGapWidth = f;
    }

    public float getGapWidth() {
        return this.prewedding_mGapWidth;
    }

    public int getBgColor() {
        return this.prewedding_mBgColor;
    }

    public int getBtnColor() {
        return this.prewedding_mBtnColor;
    }

    public int getDirection() {
        return this.prewedding_mDirection;
    }

    public void setBgColor(int i) {
        this.prewedding_mBgColor = i;
    }

    public void setBtnColor(int i) {
        this.prewedding_mBtnColor = i;
    }

    public void setDirection(Direction direction) {
        this.prewedding_mDirection = direction.value;
    }

    public float getSpacePadding() {
        return this.prewedding_mPadding;
    }

    public void setSpacePadding(float f) {
        this.prewedding_mPadding = f;
    }

    public int getAnimDuration() {
        return this.prewedding_mAnimDuration;
    }

    public void setAnimDuration(int i) {
        this.prewedding_mAnimDuration = i;
    }

    public enum Direction {
        POSITIVE(1),
        NEGATIVE(2);
        
        int value;

        Direction(int i) {
            this.value = i;
        }
    }
}
