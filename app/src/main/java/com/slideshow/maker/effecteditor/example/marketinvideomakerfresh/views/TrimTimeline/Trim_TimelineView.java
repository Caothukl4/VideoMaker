package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.TrimTimeline;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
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
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Music.MusicList;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Music.MusicTime;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class Trim_TimelineView extends SurfaceView {
    public static int timeFullWidth = 10000;
    Trim_TimelineViewCallback callback;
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

    static  long access$016(Trim_TimelineView trim_TimelineView, float f) {
        long j = (long) (((float) trim_TimelineView.currentTime) + f);
        trim_TimelineView.currentTime = j;
        return j;
    }

    static  long access$024(Trim_TimelineView trim_TimelineView, float f) {
        long j = (long) (((float) trim_TimelineView.currentTime) - f);
        trim_TimelineView.currentTime = j;
        return j;
    }

    public static float convertDpToPixel(float f, Context context) {
        return f * (((float) context.getResources().getDisplayMetrics().densityDpi) / 160.0f);
    }

    public Trim_TimelineView(Context context) {
        super(context);
        init(context);
    }

    public Trim_TimelineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public Trim_TimelineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    public Trim_TimelineView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context);
    }

    public void setCallback(Trim_TimelineViewCallback trim_TimelineViewCallback) {
        this.callback = trim_TimelineViewCallback;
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
        drawTimeRuler(canvas);
        if (this.mode == ViewMode.TRIM && this.trimIndex == 0) {
            drawTrimmer(canvas, this.glitchCamEditorMediaList.get(0));
        }
        invalidate();
    }

    private void drawTimeRuler(Canvas canvas) {
        int i = this.viewWidth;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        paint.setAlpha(255);
        int i2 = i / 2;
        int i3 = this.startRectTopThumb;
        int i4 = this.TOP_BOTTOM_MARGIN;
        canvas.drawRoundRect(new RectF((float) (i2 - 3), (float) (i3 + i4 + 10), (float) (i2 + 5), (float) ((this.viewHeight - i4) - 10)), 5.0f, 5.0f, paint);
    }

    private void drawEffect(Canvas canvas) {
        long j = this.currentTime - ((long) (timeFullWidth / 2));
        for (FilterUsed filterUsed : this.glitchCamEditorFilterUsedList) {
            drawEffectOne(canvas, j, filterUsed);
        }
        drawEffectOne(canvas, j, this.glitchCamEditorFilterUsedTemp);
    }

    private void drawEffectOne(Canvas canvas, long j, FilterUsed filterUsed) {
        long timeStart = filterUsed.getTimeStart() - j;
        long timeEnd = filterUsed.getTimeEnd() - j;
        float f = ((float) timeFullWidth) / ((float) this.viewWidth);
        drawRect(canvas, new RectF((float) ((int) (((float) timeStart) / f)), (float) this.startRectTopThumb, (float) ((int) (((float) timeEnd) / f)), (float) ((int) ((float) this.viewHeight))), Color.parseColor(FilterTypesName.getColorCodes()[filterUsed.getFilterType()]));
    }

    private void drawCard(Canvas canvas, Media media) {
        int i;
        long j = this.currentTime - ((long) (timeFullWidth / 2));
        long startTimeLine = media.getStartTimeLine() - j;
        long startTimeLine2 = media.getStartTimeLine() - j;
        long startTimeLine3 = (media.getStartTimeLine() + media.getStartTrim()) - j;
        long startTimeLine4 = (media.getStartTimeLine() + media.getEndTrim()) - j;
        long fileDurationMs = media.getFileDurationMs() + startTimeLine2;
        float f = ((float) timeFullWidth) / ((float) this.viewWidth);
        int i2 = (int) (((float) startTimeLine) / f);
        int i3 = (int) (((float) startTimeLine4) / f);
        int i4 = (int) (((float) startTimeLine3) / f);
        int i5 = (int) (((float) fileDurationMs) / f);
        int i6 = this.startRectTopThumb;
        int i7 = this.TOP_BOTTOM_MARGIN;
        Rect rect = new Rect(i2, i6 + i7, i5, this.viewHeight - i7);
        media.getIcon();
        int i8 = rect.left;
        int i9 = rect.right;
        int i10 = 0;
        int i11 = 0;
        while (i10 < media.getImageList().size()) {
            i8 = i10 == 0 ? rect.left : i8 + 200;
            if (i8 > rect.right) {
                i = 0;
            } else {
                i = i8 + 200;
                if (i > rect.right) {
                    i = (rect.right - i11) + i11;
                }
            }
            media.getImageList().get(i10);
            Bitmap bitmap = media.getImageList().get(i10);
            if (i != 0) {
                canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), 100), new Rect(i8, rect.top - this.thresold, i, rect.bottom), (Paint) null);
            }
            i10++;
            i11 = i8;
        }
        float f2 = (float) i4;
        int i12 = this.startRectTopThumb;
        int i13 = this.TOP_BOTTOM_MARGIN;
        drawRect(canvas, new RectF(f2, (float) (i12 + i13), (float) i2, (float) (this.viewHeight - i13)), Color.argb(150, 0, 0, 0));
        int i14 = this.startRectTopThumb;
        int i15 = this.TOP_BOTTOM_MARGIN;
        drawRect(canvas, new RectF((float) i3, (float) (i14 + i15), (float) i5, (float) (this.viewHeight - i15)), Color.argb(150, 0, 0, 0));
        invalidate();
    }

    private void drawTrimmer(Canvas canvas, Media media) {
        long j = this.currentTime;
        int i = timeFullWidth;
        long j2 = j - ((long) (i / 2));
        float f = ((float) i) / ((float) this.viewWidth);
        int startTimeLine = (int) (((float) ((media.getStartTimeLine() + media.getStartTrim()) - j2)) / f);
        double d = (double) this.viewHeight;
        int i2 = (int) (d * 0.2d);
        int i3 = startTimeLine - i2;
        int i4 = i2 + startTimeLine;
        int i5 = (startTimeLine - ((int) (d * 0.02d))) - 20;
        int i6 = this.startRectTopThumb;
        int i7 = this.TOP_BOTTOM_MARGIN;
        int i8 = startTimeLine + 20;
        RectF rectF = new RectF((float) i5, (float) (i6 + i7), (float) i8, (float) (this.viewHeight - i7));
        int i9 = this.startRectTopThumb;
        int i10 = this.TOP_BOTTOM_MARGIN;
        Rect rect = new Rect(i5, i9 + i10, i8, this.viewHeight - i10);
        int i11 = this.startRectTopThumb;
        this.rectTrimStart = new Rect(i3, i11, i4, i11 + 100);
        drawRectTrimmwerUI(canvas, rectF, Color.parseColor("#FDA51F"));
        Drawable drawable = getResources().getDrawable(R.drawable.left_trimmer, null);
        drawable.setBounds(rect);
        drawable.draw(canvas);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAlpha(255);
        int startTimeLine2 = (int) (((float) ((media.getStartTimeLine() + media.getEndTrim()) - j2)) / f);
        int i12 = (int) (((double) this.viewHeight) * 0.2d);
        int i13 = startTimeLine2 - i12;
        int i14 = i12 + startTimeLine2;
        int i15 = startTimeLine2 - 20;
        int i16 = this.startRectTopThumb;
        int i17 = this.TOP_BOTTOM_MARGIN;
        int i18 = i14 - 5;
        RectF rectF2 = new RectF((float) i15, (float) (i16 + i17), (float) i18, (float) (this.viewHeight - i17));
        int i19 = this.startRectTopThumb;
        int i20 = this.TOP_BOTTOM_MARGIN;
        Rect rect2 = new Rect(i15, i19 + i20, i18, this.viewHeight - i20);
        int i21 = this.startRectTopThumb;
        this.rectTrimEnd = new Rect(i13, i21, i14, i21 + 100);
        drawRectTrimmwerUI(canvas, rectF2, Color.parseColor("#FDA51F"));
        Drawable drawable2 = getResources().getDrawable(R.drawable.right_trimmer, null);
        drawable2.setBounds(rect2);
        drawable2.draw(canvas);
        float startTimeLine3 = (float) ((int) (((float) ((media.getStartTimeLine() + media.getStartTrim()) - j2)) / f));
        int i22 = this.startRectTopThumb;
        int i23 = this.TOP_BOTTOM_MARGIN;
        float f2 = (float) (i14 - 35);
        RectF rectF3 = new RectF(startTimeLine3, (float) (i22 + i23), f2, (float) (i22 + i23 + 3));
        int i24 = this.viewHeight;
        int i25 = this.TOP_BOTTOM_MARGIN;
        RectF rectF4 = new RectF(startTimeLine3, (float) ((i24 - i25) - 3), f2, (float) (i24 - i25));
        drawRectTrimmwer(canvas, rectF3, Color.rgb(255, 0, 0));
        drawRectTrimmwer(canvas, rectF4, Color.rgb(255, 0, 0));
    }

    private Bitmap combineImageIntoOneFlexWidth(ArrayList<Bitmap> arrayList) {
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (i3 < arrayList.size() - 1) {
                int i4 = i3 + 1;
                i2 = (arrayList.get(i3).getHeight() > arrayList.get(i4).getHeight() ? arrayList.get(i3) : arrayList.get(i4)).getHeight();
            }
            i += arrayList.get(i3).getWidth();
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i5 = 0;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            Log.e("CanvasBitmapLoading", "Combine: " + i6 + "/" + arrayList.size() + 1);
            if (i6 == 0) {
                i5 = 0;
            } else {
                i5 += arrayList.get(i6).getWidth();
            }
            canvas.drawBitmap(arrayList.get(i6), (float) i5, 0.0f, (Paint) null);
        }
        return createBitmap;
    }

    private void drawRect(Canvas canvas, RectF rectF, int i) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i);
        paint.setAlpha(155);
        canvas.drawRect(rectF, paint);
    }

    private void drawRectTrimmwer(Canvas canvas, RectF rectF, int i) {
        Color.parseColor("#FDA51F");
        Color.parseColor("#FDA51F");
        Color.parseColor("#FDA51F");
        Color.parseColor("#FDA51F");
        Color.parseColor("#FDA51F");
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(255);
        paint.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, Color.parseColor("#A063F4"), Color.parseColor("#027EFE"), Shader.TileMode.REPEAT));
        canvas.drawRoundRect(rectF, 15.0f, 15.0f, paint);
    }

    private void drawRectTrimmwerUI(Canvas canvas, RectF rectF, int i) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i);
        paint.setAlpha(255);
        paint.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, Color.parseColor("#027EFE"), Color.parseColor("#A063F4"), Shader.TileMode.REPEAT));
        canvas.drawRoundRect(rectF, 15.0f, 15.0f, paint);
    }

    private void drawRectTrimmwerUI(Canvas canvas, RectF rectF, Bitmap bitmap) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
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
            Log.e("CheckFling-->timerTime", "" + this.timerTime);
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
                        Trim_TimelineView.this.fling_Scrolling = true;
                        if (Trim_TimelineView.this.newX > Trim_TimelineView.this.oldX) {
                            Trim_TimelineView.access$024(Trim_TimelineView.this, fArr[0] * 300.0f);
                        } else {
                            Trim_TimelineView.access$016(Trim_TimelineView.this, fArr[0] * 300.0f);
                        }
                        float[] fArr2 = fArr;
                        if (((double) fArr2[0]) > 0.01d) {
                            fArr2[0] = (float) (((double) fArr2[0]) - 0.03d);
                        } else {
                            cancel();
                            Trim_TimelineView.this.fling_Scrolling = false;
                            VideoEditActivity.trimmerTimelineScrolling = false;
                        }
                        if (Trim_TimelineView.this.currentTime < Trim_TimelineView.this.glitchCamEditorMediaList.get(0).getStartTrim()) {
                            Trim_TimelineView trim_TimelineView = Trim_TimelineView.this;
                            trim_TimelineView.currentTime = trim_TimelineView.glitchCamEditorMediaList.get(0).getStartTrim();
                            Trim_TimelineView.this.scrollFling.cancel();
                        }
                        if (Trim_TimelineView.this.currentTime > Trim_TimelineView.this.glitchCamEditorMediaList.get(0).getEndTrim()) {
                            Trim_TimelineView trim_TimelineView2 = Trim_TimelineView.this;
                            trim_TimelineView2.currentTime = trim_TimelineView2.glitchCamEditorMediaList.get(0).getEndTrim();
                            Trim_TimelineView.this.scrollFling.cancel();
                        }
                        Trim_TimelineView.this.callback.onSeekEnd(Trim_TimelineView.this.currentTime);
                    }

                    @Override
                    public void onFinish() {
                        VideoEditActivity.trimmerTimelineScrolling = false;
                        Trim_TimelineView.this.fling_Scrolling = false;
                        Log.e("CheckFling-->", "" + Trim_TimelineView.this.fling_Scrolling);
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
        Iterator<MusicTime> it2 = MusicList.musicFinal.iterator();
        while (it2.hasNext()) {
            MusicTime next = it2.next();
            if (next.getRect().contains((int) f, (int) f2)) {
                this.dragMode = DragMode.DRAG_ITEM_MUSIC;
                this.trimTemp = (long) next.getEndTime();
                VideoEditActivity.selectedmusicFinal = next;
            }
        }
        long j = this.currentTime;
        this.startTouchTime = j;
        this.callback.onSeekStart(j);
    }

    public void onTouchMove(float f, float f2) {
        long j;
        if (this.dragMode == DragMode.SCROLL) {
            long j2 = this.startTouchTime - ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            this.currentTime = j2;
            if (j2 < this.glitchCamEditorMediaList.get(0).getStartTrim()) {
                this.currentTime = this.glitchCamEditorMediaList.get(0).getStartTrim();
            }
            if (j2 > this.glitchCamEditorMediaList.get(0).getEndTrim()) {
                this.currentTime = this.glitchCamEditorMediaList.get(0).getEndTrim();
            }
        } else if (this.dragMode == DragMode.TRIMSTART) {
            long j3 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j3 < 0) {
                j3 = 0;
            }
            if (j3 + 3000 <= this.glitchCamEditorMediaList.get(this.trimIndex).getEndTrim()) {
                this.glitchCamEditorMediaList.get(this.trimIndex).setStartTrim(j3);
            } else {
                this.glitchCamEditorMediaList.get(this.trimIndex).setStartTrim(this.glitchCamEditorMediaList.get(this.trimIndex).getEndTrim() - 3000);
            }
        } else if (this.dragMode == DragMode.TRIMEND) {
            long j4 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j4 > this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs()) {
                j4 = this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs();
            }
            if (this.glitchCamEditorMediaList.get(this.trimIndex).getStartTrim() + 3000 <= j4) {
                this.glitchCamEditorMediaList.get(this.trimIndex).setEndTrim(j4);
            } else {
                this.glitchCamEditorMediaList.get(this.trimIndex).setEndTrim(this.glitchCamEditorMediaList.get(this.trimIndex).getStartTrim() + 3000);
            }
        } else if (this.dragMode == DragMode.STARTTIME) {
            long j5 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j5 >= ((long) ((int) this.glitchCamEditorMediaList.get(0).getStartTrim()))) {
                j = j5;
            } else {
                j = (long) ((int) this.glitchCamEditorMediaList.get(0).getStartTrim());
            }
            Log.d("CheckLogTrimTime-->j", "" + j);
            Log.d("CheckLogTrimTime-->j2", "" + j5);
        } else if (this.dragMode == DragMode.ENDTIME) {
            long j6 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j6 > this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs()) {
                j6 = this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs();
            }
            Log.d("CheckLogTrimTime-->j3", "" + j6);
        } else if (this.dragMode != DragMode.DRAG_ITEM && this.dragMode == DragMode.DRAG_ITEM_MUSIC) {
            int endTime = (int) (VideoEditActivity.selectedmusicFinal.getEndTime() - VideoEditActivity.selectedmusicFinal.getStartTime());
            long j7 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j7 > this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs()) {
                j7 = this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs();
            }
            long j8 = (long) endTime;
            int i = (int) (j7 - j8);
            if (i < 0) {
                j7 = j8;
                i = 0;
            }
            VideoEditActivity.selectedmusicFinal.setEndTime((float) ((int) j7));
            VideoEditActivity.selectedmusicFinal.setStartTime((float) i);
        }
        Log.d("CheckTouch", "setOnViewTouchedListener");
        this.callback.setTiming(this.glitchCamEditorMediaList.get(0).getStartTrim(), this.glitchCamEditorMediaList.get(0).getEndTrim());
        this.callback.onTrim();
    }

    public void onTouchEnd(float f, float f2) {
        this.callback.onSeekEnd(this.currentTime);
        this.callback.onTrim();
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.viewWidth = i;
        this.viewHeight = i2;
        this.thresold = 0;
        this.startRectTopThumb = 0;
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
