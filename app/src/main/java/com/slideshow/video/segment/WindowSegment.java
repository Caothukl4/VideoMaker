package com.slideshow.video.segment;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.RectF;

import com.slideshow.video.filter.BetweenLinesFilter;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.opengl.GLPaint;
import com.slideshow.video.util.AppResources;

/**
 * Created by huangwei on 2015/6/19.
 */
public class WindowSegment extends SingleBitmapSegment {

    private static final int MODE_POINT_APPEAR = 0;
    private static final int MODE_MOVE_APPEAR = 1;

    private static final float LINE_WIDTH_DP = 5;

    private float LINE_ANIM_RATE = 0.3f;

    private static final float LINE_SPLIT_RATE = 0.4f;

    private static final float LINE_SPLIT_WAIT_RATE = 0.3f;

    private PointF prewedding_mStartPoint;

    private PointF prewedding_mEndPoint;

    private PointF prewedding_mTempPoint;

    private PointF prewedding_mCenterPoint;

    private GLPaint prewedding_mPaint;

    private float prewedding_mMaxSplitBDis;

    private float prewedding_mMaxDis;

    private float prewedding_mK, prewedding_mB, prewedding_mB1, prewedding_mB2;

    private float prewedding_mLineWidth;

    private final BetweenLinesFilter prewedding_filter = new BetweenLinesFilter();

    private boolean prewedding_mKExisted;

    private final int prewedding_mAppearMode;

    private float prewedding_mBMoveDis;

    private MovieSegment prewedding_mPreMovieSegment;

    private boolean prewedding_mFilterInited;


    public WindowSegment(float sx, float sy, float ex, float ey, float cx, float cy) {
        prewedding_mAppearMode = MODE_POINT_APPEAR;
        prewedding_prewedding_mDuration = 3000;
        prewedding_mCenterPoint = new PointF(cx, cy);
        prewedding_mMaxDis = (float) Math.max(Math.sqrt(Math.pow(sx - cx, 2) + Math.pow(sy - cy, 2)), Math.sqrt(Math.pow(ex - cx, 2) + Math.pow(ey - cy, 2)));
        prewedding_init(sx, sy, ex, ey);
    }

    public WindowSegment(float sx, float sy, float ex, float ey, float bMoveDis) {
        prewedding_mAppearMode = MODE_MOVE_APPEAR;
        prewedding_prewedding_mDuration = 3000;
        prewedding_mBMoveDis = bMoveDis;
        prewedding_init(sx, sy, ex, ey);
    }

    private void prewedding_init(float sx, float sy, float ex, float ey) {
        prewedding_mStartPoint = new PointF(sx, sy);
        prewedding_mEndPoint = new PointF(ex, ey);
        prewedding_mTempPoint = new PointF();
        prewedding_mKExisted = sx != ex;
        prewedding_mPaint = new GLPaint();
        prewedding_mPaint.setColor(Color.WHITE);
        prewedding_mLineWidth = (int) (AppResources.getInstance().prewedding_getAppDensity() * LINE_WIDTH_DP + 0.5f);
        prewedding_mPaint.setLineWidth(prewedding_mLineWidth);

        prewedding_initLineEquation();
        prewedding_initMaxSplitDis();

        prewedding_filter.setOpaque(false);
    }

    private void prewedding_initLineEquation() {
        if (prewedding_mStartPoint.x == prewedding_mEndPoint.x) {
            prewedding_mK = 0;
            prewedding_mB = prewedding_mStartPoint.x;
        } else if (prewedding_mStartPoint.y == prewedding_mEndPoint.y) {
            prewedding_mK = 0;
            prewedding_mB = prewedding_mStartPoint.y;
        } else {
            prewedding_mK = (prewedding_mEndPoint.y - prewedding_mStartPoint.y) / (prewedding_mEndPoint.x - prewedding_mStartPoint.x);
            prewedding_mB = (prewedding_mEndPoint.y * prewedding_mEndPoint.x - prewedding_mStartPoint.y * prewedding_mEndPoint.x) / (prewedding_mStartPoint.x - prewedding_mEndPoint.x) + prewedding_mEndPoint.y;
        }
    }

    @Override
    public void onPrepare() {
        super.onPrepare();
        if (prewedding_mPreMovieSegment == null) {
            prewedding_mPreMovieSegment = prewedding_mPhotoMovie.getSegmentPicker().prewedding_getPreSegment(this);
        }
        if(prewedding_mPreMovieSegment !=null){
            prewedding_mPreMovieSegment.enableRelease(false);
        }
    }

    @Override
    public void prewedding_onSegmentEnd() {
        super.prewedding_onSegmentEnd();
        if (prewedding_mPreMovieSegment != null) {
            prewedding_mPreMovieSegment.enableRelease(true);
            prewedding_mPreMovieSegment.release();
        }
    }

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentRate) {
        drawPreForBackground(canvas);
        if (!prewedding_mDataPrepared) {
            return;
        }
        if (prewedding_mBitmapInfo != null) {
            prewedding_mBitmapInfo.prewedding_makeTextureAvailable(canvas);
        }
        if (segmentRate <= LINE_ANIM_RATE) {
            float prewedding_rate = segmentRate / LINE_ANIM_RATE;
            drawLineAppear(canvas, prewedding_rate);
        } else if (segmentRate <= LINE_ANIM_RATE + LINE_SPLIT_RATE + LINE_SPLIT_WAIT_RATE) {
            float prewedding_rate;
            if (segmentRate < LINE_ANIM_RATE + LINE_SPLIT_RATE * 0.5f) {
                prewedding_rate = (segmentRate - LINE_ANIM_RATE) / LINE_SPLIT_RATE;
            } else if (segmentRate <= LINE_ANIM_RATE + LINE_SPLIT_RATE * 0.5f + LINE_SPLIT_WAIT_RATE) {
                prewedding_rate = 0.5f;
            } else {
                prewedding_rate = (segmentRate - LINE_SPLIT_WAIT_RATE - LINE_ANIM_RATE) / LINE_SPLIT_RATE;
            }
            float mMinEdge = Math.min(prewedding_mViewportRect.width(), prewedding_mViewportRect.height());
            float dis = (prewedding_mMaxSplitBDis + prewedding_mLineWidth * 4 / mMinEdge) * prewedding_rate;
            float lineB = prewedding_mAppearMode == MODE_POINT_APPEAR ? prewedding_mB : (prewedding_mB + prewedding_mBMoveDis * 1);
            prewedding_mB1 = lineB + dis;
            prewedding_mB2 = lineB - dis;
            drawBitmap(canvas);
            drawLineSplit(canvas, prewedding_rate);
        } else {
            drawBitmap(canvas);
        }
    }

    private void drawPreForBackground(GLESCanvas canvas) {
        if (prewedding_mPreMovieSegment == null) {
            prewedding_mPreMovieSegment = prewedding_mPhotoMovie.getSegmentPicker().prewedding_getPreSegment(this);
        }
        if (prewedding_mPreMovieSegment != null) {
            prewedding_mPreMovieSegment.drawFrame(canvas, 1);
        }
    }

    private void drawBitmap(GLESCanvas canvas) {
        if (prewedding_mBitmapInfo != null && prewedding_mBitmapInfo.prewedding_makeTextureAvailable(canvas)) {
            if(!prewedding_mFilterInited && !prewedding_mViewportRect.isEmpty()){
                prewedding_filter.init();
                prewedding_filter.setViewport((int) prewedding_mViewportRect.left,(int) prewedding_mViewportRect.top,(int) prewedding_mViewportRect.right,(int) prewedding_mViewportRect.bottom);
                prewedding_mFilterInited = true;
            }
            if(prewedding_mFilterInited) {
                canvas.unbindArrayBuffer();
                prewedding_filter.setLines(prewedding_mK, prewedding_mB1, prewedding_mK, prewedding_mB2, prewedding_mKExisted);
                prewedding_filter.drawFrame(0, prewedding_mBitmapInfo.prewedding_bitmapTexture.getId(), prewedding_mBitmapInfo.prewedding_srcRect, new RectF(prewedding_mBitmapInfo.prewedding_srcShowRect), prewedding_mViewportRect);
                canvas.rebindArrayBuffer();
            }
        }
    }

    @Override
    public void setViewport(int l, int t, int r, int b) {
        super.setViewport(l, t, r, b);
        prewedding_mFilterInited = false;
    }

    private void drawLineAppear(GLESCanvas canvas, float rate) {
        if (prewedding_mAppearMode == MODE_MOVE_APPEAR) {
            drawLineMoveAppear(canvas, rate);
        } else if (prewedding_mAppearMode == MODE_POINT_APPEAR) {
            drawLinePointAppear(canvas, rate);
        }
    }

    private void drawLineMoveAppear(GLESCanvas canvas, float rate) {
        float b = prewedding_mB + prewedding_mBMoveDis * rate;
        float x1, y1, x2, y2;

        if (prewedding_mStartPoint.x == prewedding_mEndPoint.x) {
            x1 = prewedding_mStartPoint.x + prewedding_mBMoveDis * rate;
            x2 = prewedding_mEndPoint.x + prewedding_mBMoveDis * rate;
            y1 = prewedding_mStartPoint.y;
            y2 = prewedding_mEndPoint.y;
        } else if (prewedding_mStartPoint.y == prewedding_mEndPoint.y) {
            x1 = prewedding_mStartPoint.x;
            x2 = prewedding_mEndPoint.x;
            y1 = prewedding_mStartPoint.y + prewedding_mBMoveDis * rate;
            y2 = prewedding_mEndPoint.y + prewedding_mBMoveDis * rate;
        } else {
            x1 = prewedding_mStartPoint.x;
            y1 = prewedding_mK * x1 + b;
            x2 = prewedding_mEndPoint.x;
            y2 = prewedding_mK * x2 + b;
        }
        canvas.drawLine(
                (1 + (x1 - 1) / 2f) * prewedding_mViewportRect.width(),
                -(y1 - 1) / 2f * prewedding_mViewportRect.height(),
                (1 + (x2 - 1) / 2f) * prewedding_mViewportRect.width(),
                -(y2 - 1) / 2f * prewedding_mViewportRect.height(),
                prewedding_mPaint);
    }

    private void drawLinePointAppear(GLESCanvas canvas, float rate) {
        float x1, y1, x2, y2;
        float dis = prewedding_mMaxDis * rate;
        if (prewedding_mStartPoint.x == prewedding_mEndPoint.x) {
            x1 = prewedding_mCenterPoint.x;
            x2 = prewedding_mCenterPoint.x;
            y1 = prewedding_mCenterPoint.y + dis;
            y2 = prewedding_mCenterPoint.y - dis;
        } else if (prewedding_mStartPoint.y == prewedding_mEndPoint.y) {
            x1 = prewedding_mCenterPoint.x + dis;
            x2 = prewedding_mCenterPoint.x - dis;
            y1 = prewedding_mCenterPoint.y;
            y2 = prewedding_mCenterPoint.y;
        } else {
            float xDis = (float) (dis * Math.cos(Math.atan(prewedding_mK)));
            x1 = prewedding_mCenterPoint.x + xDis;
            y1 = prewedding_mK * x1 + prewedding_mB;
            x2 = prewedding_mCenterPoint.x - xDis;
            y2 = prewedding_mK * x2 + prewedding_mB;
        }
        canvas.drawLine(
                (1 + (x1 - 1) / 2f) * prewedding_mViewportRect.width(),
                -(y1 - 1) / 2f * prewedding_mViewportRect.height(),
                (1 + (x2 - 1) / 2f) * prewedding_mViewportRect.width(),
                -(y2 - 1) / 2f * prewedding_mViewportRect.height(),
                prewedding_mPaint);
    }

    private void drawLineSplit(GLESCanvas canvas, float rate) {
        doDrawSplitedLine(canvas, prewedding_mB1);
        doDrawSplitedLine(canvas, prewedding_mB2);
    }

    private void doDrawSplitedLine(GLESCanvas canvas, float b) {
        float x1, x2, y1, y2;
        if (prewedding_mStartPoint.x == prewedding_mEndPoint.x) {
            x1 = b;
            x2 = b;
            y1 = prewedding_mStartPoint.y;
            y2 = prewedding_mEndPoint.y;
        } else if (prewedding_mStartPoint.y == prewedding_mEndPoint.y) {
            x1 = prewedding_mStartPoint.x;
            x2 = prewedding_mEndPoint.x;
            y1 = b;
            y2 = b;
        } else {
            x1 = -3;
            x2 = 3;
            y1 = x1 * prewedding_mK + b;
            y2 = x2 * prewedding_mK + b;
        }
        canvas.drawLine(
                (1 + (x1 - 1) / 2f) * prewedding_mViewportRect.width(),
                -(y1 - 1) / 2f * prewedding_mViewportRect.height(),
                (1 + (x2 - 1) / 2f) * prewedding_mViewportRect.width(),
                -(y2 - 1) / 2f * prewedding_mViewportRect.height(),
                prewedding_mPaint);
    }

    private void prewedding_initMaxSplitDis() {
        if (prewedding_mStartPoint.x == prewedding_mEndPoint.x) {
            float cx;
            if (prewedding_mAppearMode == MODE_POINT_APPEAR) {
                cx = prewedding_mStartPoint.x;
            } else {
                cx = prewedding_mStartPoint.x + prewedding_mBMoveDis;
            }
            prewedding_mMaxSplitBDis = Math.max(Math.abs(cx - (-1)), Math.abs(1 - cx));
            return;
        } else if (prewedding_mStartPoint.y == prewedding_mEndPoint.y) {
            float cy;
            if (prewedding_mAppearMode == MODE_POINT_APPEAR) {
                cy = prewedding_mStartPoint.y;
            } else {
                cy = prewedding_mStartPoint.y + prewedding_mBMoveDis;
            }
            prewedding_mMaxSplitBDis = Math.max(Math.abs(cy - (-1)), Math.abs(1 - cy));
            return;
        }

        float A, B, C;
        if (prewedding_mAppearMode == MODE_POINT_APPEAR) {
            A = prewedding_mEndPoint.y - prewedding_mStartPoint.y;
            B = prewedding_mStartPoint.x - prewedding_mEndPoint.x;
            C = prewedding_mEndPoint.x * prewedding_mStartPoint.y - prewedding_mStartPoint.x * prewedding_mEndPoint.y;
        } else {
            A = prewedding_mK;
            B = -1;
            C = prewedding_mB + prewedding_mBMoveDis;
        }

        float sqrtA2AndB2 = (float) Math.sqrt(A * A + B * B);
        float ltDis = Math.abs(A * -1 + B * 1 + C) / sqrtA2AndB2;
        float rtDis = Math.abs(A * 1 + B * 1 + C) / sqrtA2AndB2;
        float rbDis = Math.abs(A * 1 + B * -1 + C) / sqrtA2AndB2;
        float lbDis = Math.abs(A * -1 + B * -1 + C) / sqrtA2AndB2;

        float max = Math.max(ltDis, rtDis);
        max = Math.max(max, rbDis);
        max = Math.max(max, lbDis);

        float parallelLineB;
        float k = prewedding_mKExisted ? prewedding_mK : 1;
        if (max == ltDis) {
            parallelLineB = 1 - k * (-1);
        } else if (max == rtDis) {
            parallelLineB = 1 - k * (1);
        } else if (max == rbDis) {
            parallelLineB = -1 - k * (1);
        } else {
            parallelLineB = -1 - k * (-1);
        }
        prewedding_mMaxSplitBDis = Math.abs(parallelLineB - (prewedding_mB + prewedding_mBMoveDis));
    }

    public MovieSegment removeFirstAnim() {
        LINE_ANIM_RATE = 0;
        return this;
    }
}