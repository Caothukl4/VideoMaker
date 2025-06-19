package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.MusicTimeline;

import android.content.Context;
import android.content.res.Resources;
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
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity.VideoEditActivity;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config.Media;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.interfaces.GlitchArtVideoPhoto_OnViewTouchedListener;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Music.MusicList;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Music.MusicTime;
import com.triple.photo.video.maker.R;
import com.triple.photo.video.maker.databinding.ActivityVideoEditBinding;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class Music_TimelineView extends SurfaceView {
    public static int timeFullWidth = 10000;
    private ActivityVideoEditBinding bindingEditor;
    Music_TimelineViewCallback callback;
    private DragMode dragMode;
    long endTrim;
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
    int TOP_BOTTOM_MARGIN = 30;
    float oldX = 0.0f;
    float oldY = 0.0f;
    float newX = 0.0f;
    float newY = 0.0f;
    long timerTime = 0;
    boolean fling_Scrolling = false;
    private int bigTick = 10000;
    private long currentTime = 0;
    private long durationTime = 0;
    private long maxTime = 0;
    private ViewMode mode = ViewMode.TRIM;
    private int smallTick = 1000;
    private long startTouchTime = 0;
    private int trimIndex = 0;

    static  long access$016(Music_TimelineView music_TimelineView, float f) {
        long j = (long) (((float) music_TimelineView.currentTime) + f);
        music_TimelineView.currentTime = j;
        return j;
    }

    static  long access$024(Music_TimelineView music_TimelineView, float f) {
        long j = (long) (((float) music_TimelineView.currentTime) - f);
        music_TimelineView.currentTime = j;
        return j;
    }

    public Music_TimelineView(Context context) {
        super(context);
        init();
    }

    public Music_TimelineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public Music_TimelineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    public Music_TimelineView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }

    public void setCallback(Music_TimelineViewCallback music_TimelineViewCallback) {
        this.callback = music_TimelineViewCallback;
    }

    public void init() {
        this.dragMode = DragMode.SCROLL;
        setWillNotDraw(false);
    }

    public void setBindingEditor(ActivityVideoEditBinding activityEditorBinding) {
        this.bindingEditor = activityEditorBinding;
    }

    @Override
    public void onDraw(Canvas canvas) {
        this.mCanvas = canvas;
        drawCard(canvas, this.glitchCamEditorMediaList.get(0)); // Skip
        drawTimeRuler(canvas); // Skip
        drawAudioItem(canvas);
    }

    private void drawAudioItem(Canvas canvas) {
        Iterator<MusicTime> it2 = MusicList.musicFinal.iterator();
        while (it2.hasNext()) { // First show
            MusicTime next = it2.next();
            int parseColor = _defaultMusicRectColor(Color.parseColor("#FF2626"));
            float f = (float) (this.currentTime - ((long) (timeFullWidth / 2)));
            float f2 = ((float) timeFullWidth) / ((float) this.viewWidth);
            int startTime = (int) (((float) ((long) (next.getStartTime() - f))) / f2);
            int endTime = (int) (((float) ((long) (next.getEndTime() - f))) / f2);
            if (VideoEditActivity.selectedmusicFinal == null || VideoEditActivity.selectedmusicFinal != next) {
                Drawable drawable = getResources().getDrawable(_defaultTrimRectDrawable(), null);
                Rect rect = new Rect(
                        _defaultTrimRectLeft(startTime - (drawable.getMinimumWidth() / 2), startTime),
                        _defaultTrimRectTop((this.startRectTopThumb - drawable.getMinimumHeight()) - 30),
//                        _defaultTrimRectRight(
//                                (drawable.getMinimumWidth() + startTime) - (drawable.getMinimumWidth() / 2),
//                                _defaultTrimRectLeft(startTime - (drawable.getMinimumWidth() / 2), startTime) + drawable.getMinimumHeight()
//                        ),
                        this.viewWidth,
                        _defaultTrimRectBottom(this.startRectTopThumb - 30));
                drawable.setBounds(rect);
                next.setRect(rect);
                drawable.mutate();
//                drawable.setAlpha(_defaultTrimRectDrawableAlpha());
                next.setColor(parseColor);
                drawable.draw(canvas);
                int i = this.startRectTopThumb;
                drawRect(canvas, new Rect(
                        startTime,
                        _defaultMusicRectTop(i),
                        _defaultMusicRectRight(endTime, endTime),
                        _defaultMusicRectBottom(i)), parseColor, _defaultTrimRectDrawableAlpha());
            }
        }
        if (VideoEditActivity.selectedmusicFinal != null) { // First thumb after seek (After seek show)
            int parseColor2 = _defaultMusicRectColor(Color.parseColor("#FF2626"));
            float f3 = (float) (this.currentTime - ((long) (timeFullWidth / 2)));
            long startTime2 = (long) (VideoEditActivity.selectedmusicFinal.getStartTime() - f3);
            long endTime2 = (long) (VideoEditActivity.selectedmusicFinal.getEndTime() - f3);
            float f4 = ((float) timeFullWidth) / ((float) this.viewWidth);
            int i2 = (int) (((float) startTime2) / f4);
            int i3 = (int) (((float) endTime2) / f4);
            Drawable drawable2 = getResources().getDrawable(_defaultTrimRectDrawable(), null);
            Rect rect2 = new Rect(
                    _defaultTrimRectLeft(i2 - (drawable2.getMinimumWidth() / 2), i2),
                    _defaultTrimRectTop((this.startRectTopThumb - drawable2.getMinimumHeight()) - 30),
//                    _defaultTrimRectRight(
//                            (drawable2.getMinimumWidth() + i2) - (drawable2.getMinimumWidth() / 2),
//                            _defaultTrimRectLeft(i2 - (drawable2.getMinimumWidth() / 2), i2) + drawable2.getMinimumWidth()
//                    ),
                    this.viewWidth,
                    _defaultTrimRectBottom(this.startRectTopThumb - 30));
            drawable2.setBounds(rect2);
            VideoEditActivity.selectedmusicFinal.setRect(rect2);
            if (((long) i3) > this.glitchCamEditorMediaList.get(0).getEndTrim()) {
                i3 = (int) this.glitchCamEditorMediaList.get(0).getEndTrim();
            }
            drawable2.mutate();
            drawable2.draw(canvas);
            int i4 = this.startRectTopThumb;
            drawRect(canvas, new Rect(
                    i2,
                    _defaultMusicRectTop(i4),
                    _defaultMusicRectRight(i3, (int) endTime2),
                    _defaultMusicRectBottom(i4)), parseColor2, _defaultTrimRectDrawableAlpha());
        }
    }

    private int _convertDpToPx(int dp) {
        Resources r = getResources();
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, r.getDisplayMetrics()));
    }

    int _defaultTrimRectBottom(int value) {
        return _defaultMusicRectBottom(value);
    }

    int _defaultTrimRectDrawable() {
        return R.drawable.vec_img_audio_form;
    }

    int _defaultTrimRectDrawableAlpha() {
        return 155;
    }

    int _defaultTrimRectLeft(int value, int value2) {
        return value2;
//        return value;
    }

    int _defaultTrimRectRight(int value, int value2) {
        return value2;
//        return value;
    }

    int _defaultTrimRectTop(int value) {
        return _defaultMusicRectTop(value);
    }

    int _defaultMusicRectBottom(int value) {
        return _convertDpToPx(35);
//        return value - 5; // 200 - 5 = 195
    }

    int _defaultMusicRectColor(int color) {
        return ContextCompat.getColor(getContext(), R.color.vec_accentColor);
//        return color;
    }

    int _defaultMusicRectRight(int value, int value2) {
        return value2;
//        return value;
    }

    int _defaultMusicRectTop(int value) {
        return 0;
//        return value - 15; // 200 - 15 = 185
    }

    private void drawTimeRuler(Canvas canvas) {
        int i = this.viewWidth;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        paint.setAlpha(255);
        int i2 = i / 2;
//        canvas.drawRoundRect(new RectF((float) (i2 - 3), (float) (this.startRectTopThumb + 10), (float) (i2 + 5), (float) (this.viewHeight - 10)), 5.0f, 5.0f, paint);
    }

    private void drawCard(Canvas canvas, Media media) {
        int i;
        long j = this.currentTime - ((long) (timeFullWidth / 2));
        long startTimeLine = (media.getStartTimeLine() + media.getStartTrim()) - j;
        long startTimeLine2 = media.getStartTimeLine() - j;
        long startTimeLine3 = (media.getStartTimeLine() + media.getEndTrim()) - j;
        long fileDurationMs = media.getFileDurationMs() + startTimeLine2;
        float f = ((float) timeFullWidth) / ((float) this.viewWidth);
        int i2 = (int) (((float) startTimeLine2) / f);
        int i3 = (int) (((float) fileDurationMs) / f);
        Rect rect = new Rect((int) (((float) startTimeLine) / f), this.startRectTopThumb, (int) (((float) startTimeLine3) / f), this.viewHeight);
        new Rect(i2, this.startRectTopThumb, i3, this.viewHeight);
        new Rect(i2, 0, i3, 50 + ((int) (((double) 100) * 0.5d)));
        int i4 = rect.left;
        int i5 = rect.right;
        Log.d("CheckSizeOfMedialist", "" + media.getImageList().size());
        int i6 = 0;
        int i7 = 0;
        while (i6 < media.getImageList().size()) {
            i4 = i6 == 0 ? rect.left : i4 + 200;
            if (i4 > rect.right) {
                i = 0;
            } else {
                i = i4 + 200;
                if (i > rect.right) {
                    i = (rect.right - i7) + i7;
                }
            }
            if (i != 0) {
//                canvas.drawBitmap(media.getImageList().get(i6), new Rect(0, (media.getImageList().get(i6).getWidth() / 2) - (rect.top / 2), media.getImageList().get(i6).getWidth(), (media.getImageList().get(i6).getWidth() / 2) + (rect.top / 2)), new Rect(i4, rect.top, i, rect.bottom), (Paint) null);
            }
            i6++;
            i7 = i4;
        }
        invalidate();
    }

    private void drawRect(Canvas canvas, Rect rect, int i) {
        int gColor1 = i; // Color.parseColor("#027EFE");
        int gColor2 = i; // Color.parseColor("#A063F4");
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i);
        paint.setAlpha(255);
        paint.setShader(new LinearGradient((float) rect.left, 0.0f, (float) rect.right, 0.0f, gColor1, gColor2, Shader.TileMode.REPEAT));
        canvas.drawRoundRect(new RectF((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom), 15.0f, 15.0f, paint);
    }

    private void drawRect(Canvas canvas, Rect rect, int i, int i2) {
        int gColor1 = i; // Color.parseColor("#027EFE");
        int gColor2 = i; // Color.parseColor("#A063F4");
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i);
        paint.setAlpha(i2);
        paint.setShader(new LinearGradient((float) rect.left, 0.0f, (float) rect.right, 0.0f, gColor1, gColor2, Shader.TileMode.REPEAT));
        canvas.drawRoundRect(new RectF((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom), 15.0f, 15.0f, paint);
    }

    private void drawRectTrimmwer(Canvas canvas, RectF rectF, int i) {
        int[] iArr = {Color.parseColor("#02EFFB"), Color.parseColor("#02EFFB"), Color.parseColor("#02EFFB"), Color.parseColor("#02EFFB"), Color.parseColor("#02EFFB")};
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(255);
        paint.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, iArr, (float[]) null, Shader.TileMode.REPEAT));
        canvas.drawRoundRect(rectF, 15.0f, 15.0f, paint);
    }

    private void drawRectTrimmwerUI(Canvas canvas, RectF rectF, int i) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i);
        paint.setAlpha(255);
        canvas.drawRoundRect(rectF, 15.0f, 15.0f, paint);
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
                        Music_TimelineView.this.fling_Scrolling = true;
                        Log.d("CheckFling-->1122", "" + Music_TimelineView.this.fling_Scrolling);
                        if (Music_TimelineView.this.newX > Music_TimelineView.this.oldX) {
                            Music_TimelineView.access$024(Music_TimelineView.this, fArr[0] * 300.0f);
                        } else {
                            Music_TimelineView.access$016(Music_TimelineView.this, fArr[0] * 300.0f);
                        }
                        float[] fArr2 = fArr;
                        if (((double) fArr2[0]) > 0.01d) {
                            fArr2[0] = (float) (((double) fArr2[0]) - 0.03d);
                        } else {
                            VideoEditActivity.effectTimelineScrolling = false;
                            cancel();
                            Music_TimelineView.this.fling_Scrolling = false;
                        }
                        if (Music_TimelineView.this.currentTime < Music_TimelineView.this.glitchCamEditorMediaList.get(0).getStartTrim()) {
                            Music_TimelineView music_TimelineView = Music_TimelineView.this;
                            music_TimelineView.currentTime = music_TimelineView.glitchCamEditorMediaList.get(0).getStartTrim();
                            Music_TimelineView.this.scrollFling.cancel();
                        }
                        if (Music_TimelineView.this.currentTime > Music_TimelineView.this.glitchCamEditorMediaList.get(0).getEndTrim()) {
                            Music_TimelineView music_TimelineView2 = Music_TimelineView.this;
                            music_TimelineView2.currentTime = music_TimelineView2.glitchCamEditorMediaList.get(0).getEndTrim();
                            Music_TimelineView.this.scrollFling.cancel();
                        }
                        Music_TimelineView.this.callback.onSeekEnd(Music_TimelineView.this.currentTime);
                    }

                    @Override
                    public void onFinish() {
                        VideoEditActivity.effectTimelineScrolling = false;
                        Music_TimelineView.this.fling_Scrolling = false;
                        Log.d("CheckFling-->", "" + Music_TimelineView.this.fling_Scrolling);
                    }
                };
                VideoEditActivity.effectTimelineScrolling = true;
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
                this.bindingEditor.musicVolumeSeek.setProgress(next.getVolume());
                TextView textView = this.bindingEditor.musicVolumeTextview;
                textView.setText(next.getVolume() + " %");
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
            this.glitchCamEditorMediaList.get(this.trimIndex).setStartTrim(j3);
        } else if (this.dragMode == DragMode.TRIMEND) {
            long j4 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j4 > this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs()) {
                j4 = this.glitchCamEditorMediaList.get(this.trimIndex).getFileDurationMs();
            }
            this.glitchCamEditorMediaList.get(this.trimIndex).setEndTrim(j4);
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
            int i = (int) ((this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)))) - ((long) endTime));
            if (((long) i) < this.glitchCamEditorMediaList.get(0).getStartTrim()) {
                i = (int) this.glitchCamEditorMediaList.get(0).getStartTrim();
            }
            int i2 = endTime + i;
            if (((long) i) > this.glitchCamEditorMediaList.get(0).getEndTrim()) {
                i = (int) this.glitchCamEditorMediaList.get(0).getEndTrim();
            }
            VideoEditActivity.selectedmusicFinal.setEndTime((float) i2);
            VideoEditActivity.selectedmusicFinal.setStartTime((float) i);
        }
        Log.d("CheckTouch", "setOnViewTouchedListener");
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
        this.startRectTopThumb = i2 - ((i2 * 40) / 100);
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

    public ViewMode getMode() {
        return this.mode;
    }

    public void setMode(ViewMode viewMode) {
        this.mode = viewMode;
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
