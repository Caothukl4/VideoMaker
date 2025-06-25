package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.EffectTimeline;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceView;


import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity.VideoEditActivity;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config.FilterUsed;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config.Media;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter.FilterTypesName;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.interfaces.GlitchArtVideoPhoto_OnViewTouchedListener;

import java.util.ArrayList;
import java.util.List;


public class Effect_TimelineView extends SurfaceView {
    public static int timeFullWidth = 10000;
    Effect_TimelineViewCallback callback;
    Context context;
    private DragMode dragMode;
    long endTrim;
    private FilterUsed glitchCamEditorFilterUsedTemp;
    private GlitchArtVideoPhoto_OnViewTouchedListener glitchCamEditorOnViewTouchedListener;
    private Canvas mCanvas;
    private Rect rectTrimEnd;
    private Rect rectTrimStart;
    CountDownTimer scrollFling;
    private PointF startTouch;
    long startTrim;
    private Object timelineThread;
    private long trimTemp;
    private List<RectF> trimmers;
    private int viewHeight;
    private int viewWidth;
    public int maxScrollX = 0;
    public int scrollX = 0;
    public Rect leftRect = new Rect();
    public Rect rightRect = new Rect();
    List<Media> glitchCamEditorMediaList = new ArrayList();
    ArrayList<Bitmap> frames = new ArrayList<>();
    int startRectTopThumb = 0;
    float oldX = 0.0f;
    float oldY = 0.0f;
    float newX = 0.0f;
    float newY = 0.0f;
    int TOP_BOTTOM_MARGIN = 0;
    long timerTime = 0;
    boolean fling_Scrolling = false;
    private int bigTick = 10000;
    private long currentTime = 0;
    private long durationTime = 0;
    private List<FilterUsed> glitchCamEditorFilterUsedList = new ArrayList();
    private long maxTime = 0;
    private ViewMode mode = ViewMode.TRIM;
    private int smallTick = 1000;
    private long startTouchTime = 0;
    private int trimIndex = 0;
    private int thresold = 0;

    static  long access$016(Effect_TimelineView effect_TimelineView, float f) {
        long j = (long) (((float) effect_TimelineView.currentTime) + f);
        effect_TimelineView.currentTime = j;
        return j;
    }

    static  long access$024(Effect_TimelineView effect_TimelineView, float f) {
        long j = (long) (((float) effect_TimelineView.currentTime) - f);
        effect_TimelineView.currentTime = j;
        return j;
    }

    public Effect_TimelineView(Context context) {
        super(context);
        init(context);
    }

    public Effect_TimelineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public Effect_TimelineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    public static float convertDpToPixel(float f, Context context) {
        return f * (((float) context.getResources().getDisplayMetrics().densityDpi) / 160.0f);
    }

    public void setCallback(Effect_TimelineViewCallback effect_TimelineViewCallback) {
        this.callback = effect_TimelineViewCallback;
    }

    public void init(Context context) {
        this.context = context;
        this.dragMode = DragMode.SCROLL;
        this.TOP_BOTTOM_MARGIN = (int) convertDpToPixel(5.0f, context);
        setWillNotDraw(false);
    }

    @Override
    public void onDraw(Canvas canvas) {
        this.mCanvas = canvas;
        drawCard(canvas, this.glitchCamEditorMediaList.get(0));
        drawEffect(canvas);
        drawTimeRuler(canvas);
    }

    private void drawTimeRuler(Canvas canvas) {
        int i = this.viewWidth;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor("#FFFFFF"));
        paint.setAlpha(255);
        int i2 = i / 2;
        int i3 = this.startRectTopThumb;
        int i4 = this.TOP_BOTTOM_MARGIN;
        canvas.drawRoundRect(new RectF((float) (i2 - 3), (float) ((i3 + i4) - this.thresold), (float) (i2 + 5), (float) (this.viewHeight - i4)), 15.0f, 15.0f, paint);
    }

    private void drawEffect(Canvas canvas) {
        long j = this.currentTime - ((long) (timeFullWidth / 2));
        for (FilterUsed filterUsed : this.glitchCamEditorFilterUsedList) {
            drawEffectOne(canvas, j, filterUsed);
        }
        drawEffectOne(canvas, j, this.glitchCamEditorFilterUsedTemp);
    }

    private void drawEffectOne(Canvas canvas, long j, FilterUsed filterUsed) {
        if (filterUsed != null) {
            long timeStart = filterUsed.getTimeStart() - j;
            long timeEnd = filterUsed.getTimeEnd() - j;
            float f = ((float) timeFullWidth) / ((float) this.viewWidth);
            drawRect(canvas, new RectF((float) ((int) (((float) timeStart) / f)), 0.0f, (float) ((int) (((float) timeEnd) / f)), (float) ((int) ((float) 10))), Color.parseColor(FilterTypesName.getColorCodes()[filterUsed.getFilterType()]));
        }
    }

    private void drawCard(Canvas canvas, Media media) {
        int i;
        long j = this.currentTime - ((long) (timeFullWidth / 2));
        long startTimeLine = (media.getStartTimeLine() + media.getStartTrim()) - j;
        long startTimeLine2 = (media.getStartTimeLine() + media.getEndTrim()) - j;
        float f = ((float) timeFullWidth) / ((float) this.viewWidth);
        int i2 = this.startRectTopThumb;
        int i3 = this.TOP_BOTTOM_MARGIN;
        Rect rect = new Rect((int) (((float) startTimeLine) / f), i2 + i3, (int) (((float) startTimeLine2) / f), this.viewHeight - i3);
        int i4 = rect.left;
        int i5 = 200 - this.thresold;
        int i6 = 0;
        int i7 = 0;
        while (i6 < media.getImageList().size()) {
            i4 = i6 == 0 ? rect.left : i4 + i5;
            if (i4 > rect.right) {
                i = 0;
            } else {
                i = i4 + i5;
                if (i > rect.right) {
                    i = (rect.right - i7) + i7;
                }
            }
            Bitmap bitmap = media.getImageList().get(i6);
            if (i != 0) {
                canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(i4, rect.top - this.thresold, i, rect.bottom), (Paint) null);
            }
            i6++;
            i7 = i4;
        }
        invalidate();
    }

    private void drawRect(Canvas canvas, RectF rectF, int i) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i);
        paint.setAlpha(255);
        canvas.drawRoundRect(rectF, 20.0f, 20.0f, paint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.timerTime = System.currentTimeMillis();
            this.oldX = motionEvent.getX();
            this.oldY = motionEvent.getY();
            CountDownTimer countDownTimer = this.scrollFling;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.fling_Scrolling = false;
                this.callback.onSeekEnd(this.currentTime);
            }
            onTouchStart(x, y);
        } else if (action == 1) {
            this.newX = motionEvent.getX();
            this.newY = motionEvent.getY();
            this.timerTime = System.currentTimeMillis() - this.timerTime;
            Log.d("CheckFling-->timerTime", "" + this.timerTime);
            float f = this.newX;
            float f2 = this.oldX;
            float f3 = (f - f2) * (f - f2);
            float f4 = this.newY;
            float f5 = this.oldY;
            float sqrt = (float) Math.sqrt((double) (f3 + ((f4 - f5) * (f4 - f5))));
            long j = this.timerTime;
            final float[] fArr = {sqrt / ((float) j)};
            if (!this.fling_Scrolling && j < 200) {
                this.scrollFling = new CountDownTimer(5000, 1) {
                    @Override
                    public void onTick(long j2) {
                        Effect_TimelineView.this.fling_Scrolling = true;
                        if (Effect_TimelineView.this.newX > Effect_TimelineView.this.oldX) {
                            Effect_TimelineView.access$024(Effect_TimelineView.this, fArr[0] * 300.0f);
                        } else {
                            Effect_TimelineView.access$016(Effect_TimelineView.this, fArr[0] * 300.0f);
                        }
                        float[] fArr2 = fArr;
                        if (((double) fArr2[0]) > 0.01d) {
                            fArr2[0] = (float) (((double) fArr2[0]) - 0.03d);
                        } else {
                            cancel();
                            Effect_TimelineView.this.fling_Scrolling = false;
                            VideoEditActivity.trimmerTimelineScrolling = false;
                        }
                        if (Effect_TimelineView.this.currentTime < Effect_TimelineView.this.glitchCamEditorMediaList.get(0).getStartTrim()) {
                            Effect_TimelineView effect_TimelineView = Effect_TimelineView.this;
                            effect_TimelineView.currentTime = effect_TimelineView.glitchCamEditorMediaList.get(0).getStartTrim();
                            Effect_TimelineView.this.scrollFling.cancel();
                        }
                        if (Effect_TimelineView.this.currentTime > Effect_TimelineView.this.glitchCamEditorMediaList.get(0).getEndTrim()) {
                            Effect_TimelineView effect_TimelineView2 = Effect_TimelineView.this;
                            effect_TimelineView2.currentTime = effect_TimelineView2.glitchCamEditorMediaList.get(0).getEndTrim();
                            Effect_TimelineView.this.scrollFling.cancel();
                        }
                        Effect_TimelineView.this.callback.onSeekEnd(Effect_TimelineView.this.currentTime);
                    }

                    @Override
                    public void onFinish() {
                        VideoEditActivity.trimmerTimelineScrolling = false;
                        Effect_TimelineView.this.fling_Scrolling = false;
                        Log.d("CheckFling-->", "" + Effect_TimelineView.this.fling_Scrolling);
                    }
                };
                VideoEditActivity.trimmerTimelineScrolling = true;
                this.scrollFling.start();
            }
            Log.e("TextSpeed", "speed--->" + fArr[0]);
            Log.e("TextSpeed", "distance--->" + sqrt);
            onTouchEnd(x, y);
        } else if (action == 2) {
            onTouchMove(x, y);
        }
        return true;
    }

    public void onTouchStart(float f, float f2) {
        this.startTouch = new PointF(f, f2);
        this.dragMode = DragMode.SCROLL;
        if (this.mode == ViewMode.TRIM) {
            int i = (int) f;
            int i2 = (int) f2;
            if (this.rectTrimStart.contains(i, i2)) {
                this.dragMode = DragMode.TRIMSTART;
                this.trimTemp = this.glitchCamEditorMediaList.get(this.trimIndex).getStartTrim();
            } else if (this.rectTrimEnd.contains(i, i2)) {
                this.dragMode = DragMode.TRIMEND;
                this.trimTemp = this.glitchCamEditorMediaList.get(this.trimIndex).getEndTrim();
            }
        }
        long j = this.currentTime;
        this.startTouchTime = j;
        this.callback.onSeekStart(j);
    }

    public void onTouchMove(float f, float f2) {
        if (this.dragMode == DragMode.SCROLL) {
            long j = this.startTouchTime - ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            this.currentTime = j;
            if (j < this.glitchCamEditorMediaList.get(0).getStartTrim()) {
                this.currentTime = this.glitchCamEditorMediaList.get(0).getStartTrim();
            }
            if (j > this.glitchCamEditorMediaList.get(0).getEndTrim()) {
                this.currentTime = this.glitchCamEditorMediaList.get(0).getEndTrim();
            }
        } else if (this.dragMode == DragMode.TRIMSTART) {
            long j2 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j2 < 0) {
                j2 = 0;
            }
            if (j2 + 3000 <= this.glitchCamEditorMediaList.get(this.trimIndex).getEndTrim()) {
                this.glitchCamEditorMediaList.get(this.trimIndex).setStartTrim(j2);
            } else {
                this.glitchCamEditorMediaList.get(this.trimIndex).setStartTrim(this.glitchCamEditorMediaList.get(this.trimIndex).getEndTrim() - 3000);
            }
        } else if (this.dragMode == DragMode.TRIMEND) {
            long j3 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j3 > this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs()) {
                j3 = this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs();
            }
            if (this.glitchCamEditorMediaList.get(this.trimIndex).getStartTrim() + 3000 <= j3) {
                this.glitchCamEditorMediaList.get(this.trimIndex).setEndTrim(j3);
            } else {
                this.glitchCamEditorMediaList.get(this.trimIndex).setEndTrim(this.glitchCamEditorMediaList.get(this.trimIndex).getStartTrim() + 3000);
            }
        } else if (this.dragMode == DragMode.STARTTIME) {
            if (this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x))) < ((long) ((int) this.glitchCamEditorMediaList.get(0).getStartTrim()))) {
                this.glitchCamEditorMediaList.get(0).getStartTrim();
            }
        } else if (this.dragMode == DragMode.ENDTIME && this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x))) > this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs()) {
            this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs();
        }
        this.callback.setTiming(this.glitchCamEditorMediaList.get(0).getStartTrim(), this.glitchCamEditorMediaList.get(0).getEndTrim());
    }

    public void onTouchEnd(float f, float f2) {
        this.callback.onSeekEnd(this.currentTime);
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.viewWidth = i;
        this.viewHeight = i2;
        int i5 = i2 - 120;
        this.thresold = i5;
        this.startRectTopThumb = i5;
    }

    public void setCurrentTime(long j) {
        this.currentTime = j;
    }

    public void setDurationTime(long j) {
        this.durationTime = j;
    }

    public void setmediaList(List<Media> list) {
        this.glitchCamEditorMediaList = list;
    }

    @Override
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setGlitchCamEditorFilterUsedList(List<FilterUsed> list) {
        this.glitchCamEditorFilterUsedList = list;
    }

    public ViewMode getMode() {
        return this.mode;
    }

    public void setMode(ViewMode viewMode) {
        this.mode = viewMode;
    }

    public void setGlitchCamEditorFilterUsedTemp(FilterUsed filterUsed) {
        this.glitchCamEditorFilterUsedTemp = filterUsed;
    }

    public void setGlitchCamEditorOnViewTouchedListener(GlitchArtVideoPhoto_OnViewTouchedListener glitchArtVideoPhoto_OnViewTouchedListener) {
        Log.d("CheckTouch", "setOnViewTouchedListener");
        this.glitchCamEditorOnViewTouchedListener = glitchArtVideoPhoto_OnViewTouchedListener;
    }


    public enum DragMode {
        TRIMSTART(0),
        TRIMEND(0),
        SCROLL(1),
        STARTTIME(2),
        ENDTIME(2),
        DRAG_ITEM(3),
        DRAG_ITEM_MUSIC(4);
        
        private final int mode;

        DragMode(int i) {
            this.mode = i;
        }
    }


    public enum ViewMode {
        EFFECT(0),
        FILTER(1),
        TRIM(2),
        MUSIC(3);
        
        private final int mode;

        ViewMode(int i) {
            this.mode = i;
        }
    }
}
