package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.StickerTimeline;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;

import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;


public class WorksheetView extends View {
    protected static final int INVALID_POINTER_ID = -1;
    protected static final int OVERSCROLL_DISTANCE = 10;
    private int fMinimumVelocity;
    private OverScroller fScroller;
    private int fWorksheetWidth = 2000;
    private int fWorksheetHeight = 2000;
    private VelocityTracker fVelocityTracker = null;
    private int fTranslatePointerId = -1;
    private PointF fTranslateLastTouch = new PointF();
    private boolean fInteracting = false;

    public WorksheetView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context, attributeSet);
    }

    public WorksheetView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context, attributeSet);
    }

    protected void initView(Context context, AttributeSet attributeSet) {
        this.fScroller = new OverScroller(getContext());
        setOverScrollMode(0);
        this.fMinimumVelocity = ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.fVelocityTracker == null) {
            this.fVelocityTracker = VelocityTracker.obtain();
        }
        this.fVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        int i = 0;
        if (action == 0) {
            if (!this.fScroller.isFinished()) {
                this.fScroller.abortAnimation();
            }
            this.fTranslateLastTouch.set(motionEvent.getX(), motionEvent.getY());
            this.fTranslatePointerId = motionEvent.getPointerId(0);
            startInteracting();
        } else if (action == 1) {
            VelocityTracker velocityTracker = this.fVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000);
            int xVelocity = (int) velocityTracker.getXVelocity();
            int yVelocity = (int) velocityTracker.getYVelocity();
            if (Math.abs(xVelocity) + Math.abs(yVelocity) > this.fMinimumVelocity) {
                fling(-xVelocity, -yVelocity);
            } else {
                if (this.fScroller.springBack(getScrollX(), getScrollY(), 0, this.fWorksheetWidth - getWidth(), 0, this.fWorksheetHeight - getHeight())) {
                    invalidate();
                }
                stopInteracting();
            }
            VelocityTracker velocityTracker2 = this.fVelocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.fVelocityTracker = null;
            }
            this.fTranslatePointerId = -1;
        } else if (action == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.fTranslatePointerId);
            if (findPointerIndex >= 0) {
                float x = motionEvent.getX(findPointerIndex);
                float y = motionEvent.getY(findPointerIndex);
                overScrollBy((int) (this.fTranslateLastTouch.x - x), (int) (this.fTranslateLastTouch.y - y), getScrollX(), getScrollY(), this.fWorksheetWidth - getWidth(), this.fWorksheetHeight - getHeight(), 10, 10, true);
                this.fTranslateLastTouch.set(x, y);
                invalidate();
            }
        } else if (action == 3) {
            if (this.fScroller.springBack(getScrollX(), getScrollY(), 0, this.fWorksheetWidth - getWidth(), 0, this.fWorksheetHeight - getHeight())) {
                invalidate();
            }
            this.fTranslatePointerId = -1;
        } else if (action == 6) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            if (motionEvent.getPointerId(action2) == this.fTranslatePointerId) {
                if (action2 == 0) {
                    i = 1;
                }
                this.fTranslateLastTouch.set(motionEvent.getX(i), motionEvent.getY(i));
                this.fTranslatePointerId = motionEvent.getPointerId(i);
            }
        }
        return true;
    }

    private void fling(int i, int i2) {
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        startInteracting();
        this.fScroller.fling(scrollX, scrollY, i, i2, 0, this.fWorksheetWidth - getWidth(), 0, this.fWorksheetHeight - getHeight());
        invalidate();
    }

    private void startInteracting() {
        this.fInteracting = true;
    }

    private void stopInteracting() {
        this.fInteracting = false;
    }

    @Override
    public void computeScroll() {
        OverScroller overScroller = this.fScroller;
        if (overScroller != null && overScroller.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.fScroller.getCurrX();
            int currY = this.fScroller.getCurrY();
            if (!(scrollX == currX && scrollY == currY)) {
                overScrollBy(currX - scrollX, currY - scrollY, scrollX, scrollY, this.fWorksheetWidth - getWidth(), this.fWorksheetHeight - getHeight(), 10, 10, false);
            }
            if (this.fScroller.isFinished()) {
                stopInteracting();
            }
            postInvalidate();
        }
    }

    @Override
    protected void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (!this.fScroller.isFinished()) {
            super.scrollTo(i, i2);
            if (z || z2) {
                this.fScroller.springBack(getScrollX(), getScrollY(), 0, this.fWorksheetWidth - getWidth(), 0, this.fWorksheetHeight - getHeight());
            }
        } else {
            super.scrollTo(i, i2);
        }
        awakenScrollBars();
    }

    @Override
    protected int computeHorizontalScrollExtent() {
        return getWidth();
    }

    @Override
    protected int computeHorizontalScrollRange() {
        return this.fWorksheetWidth;
    }

    @Override
    protected int computeHorizontalScrollOffset() {
        return getScrollX();
    }

    @Override
    protected int computeVerticalScrollExtent() {
        return getHeight();
    }

    @Override
    protected int computeVerticalScrollRange() {
        return this.fWorksheetHeight;
    }

    @Override
    protected int computeVerticalScrollOffset() {
        return getScrollY();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        canvas.drawColor(-16777216);
        Paint paint = new Paint();
        paint.setColor(-1);
        canvas.drawRect(0.0f, 0.0f, (float) this.fWorksheetWidth, (float) this.fWorksheetHeight, paint);
        paint.setColor(SupportMenu.CATEGORY_MASK);
        for (int i = 0; i < 1500; i += 10) {
            canvas.drawLine((float) i, 0.0f, (float) (i + 100), 500.0f, paint);
        }
        int i2 = this.fWorksheetWidth;
        canvas.drawRect((float) (i2 - 50), 0.0f, (float) i2, (float) this.fWorksheetHeight, paint);
        int i3 = this.fWorksheetHeight;
        canvas.drawRect(0.0f, (float) (i3 - 50), (float) this.fWorksheetWidth, (float) i3, paint);
    }
}
