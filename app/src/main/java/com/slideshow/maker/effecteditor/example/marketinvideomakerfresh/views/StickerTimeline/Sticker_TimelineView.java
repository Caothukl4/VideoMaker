package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.StickerTimeline;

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
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;


import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.StickerView.view.BubbleTextView;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.StickerView.view.StickerViewNew;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.activity.VideoEditActivity;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config.Media;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.interfaces.GlitchArtVideoPhoto_OnViewTouchedListener;
import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.Sticker.StickerFinal;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class Sticker_TimelineView extends ScrollView implements GestureDetector.OnGestureListener {
    public static int timeFullWidth = 10000;
    Sticker_TimelineViewCallback callback;
    Context context;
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
    List<Media> mediaList = new ArrayList();
    ArrayList<Bitmap> frames = new ArrayList<>();
    int startRectTopThumb = 0;
    float oldX = 0.0f;
    float oldY = 0.0f;
    float newX = 0.0f;
    float newY = 0.0f;
    long timerTime = 0;
    boolean fling_Scrolling = false;
    private int bigTick = 10000;
    int color_num = 0;
    private long currentTime = 0;
    private long durationTime = 0;
    private long maxTime = 0;
    private ViewMode mode = ViewMode.TRIM;
    private int smallTick = 1000;
    private long startTouchTime = 0;
    private int trimIndex = 0;
    private boolean mScrolling = false;
    int count = 0;
    private int thresold = 0;

    @Override
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    static  long access$016(Sticker_TimelineView sticker_TimelineView, float f) {
        long j = (long) (((float) sticker_TimelineView.currentTime) + f);
        sticker_TimelineView.currentTime = j;
        return j;
    }

    static  long access$024(Sticker_TimelineView sticker_TimelineView, float f) {
        long j = (long) (((float) sticker_TimelineView.currentTime) - f);
        sticker_TimelineView.currentTime = j;
        return j;
    }

    public Sticker_TimelineView(Context context) {
        super(context);
        init();
    }

    public Sticker_TimelineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public Sticker_TimelineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    public Sticker_TimelineView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }

    public void setCallback(Sticker_TimelineViewCallback sticker_TimelineViewCallback) {
        this.callback = sticker_TimelineViewCallback;
    }

    public void init() {
        this.dragMode = DragMode.SCROLL;
        setWillNotDraw(false);
    }

    @Override
    public void onDraw(Canvas canvas) {
        this.mCanvas = canvas;
        drawCard(canvas, this.mediaList.get(0));
        drawStickerItem(canvas);
        drawTimeRuler(canvas);
    }

    private void drawStickerItem(Canvas canvas) {
        long j;
        long j2;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        long j3;
        Drawable drawable4;
        Drawable drawable5;
        Drawable drawable6;
        Iterator<View> it2 = StickerFinal.mViewsFinalList.iterator();
        while (it2.hasNext()) {
            View next = it2.next();
            if (next != VideoEditActivity.mCurrentView) {
                Color.parseColor("#FF2626");
                long j4 = this.currentTime - ((long) (timeFullWidth / 2));
                boolean z = next instanceof StickerViewNew;
                if (z) {
                    StickerViewNew stickerViewNew = (StickerViewNew) next;
                    j3 = stickerViewNew.getmStartDuration() - j4;
                    stickerViewNew.getmEndDuration();
                } else {
                    BubbleTextView bubbleTextView = (BubbleTextView) next;
                    j3 = bubbleTextView.getmStartDuration() - j4;
                    bubbleTextView.getmEndDuration();
                }
                int i = (int) (((float) j3) / (((float) timeFullWidth) / ((float) this.viewWidth)));
                if (z) {
                    drawable4 = getResources().getDrawable(R.drawable.container_fastscroll_popup_sticker_unselected, null);
                } else {
                    drawable4 = getResources().getDrawable(R.drawable.vec_container_fastscroll_popup_text_unselected, null);
                }
                int rectMargin = 6;
                int rectTop = (this.startRectTopThumb - drawable4.getMinimumHeight()) - rectMargin;
                int rectBottom = this.startRectTopThumb - rectMargin;
                Rect rect = new Rect(i - (drawable4.getMinimumWidth() / 2), rectTop, (i + drawable4.getMinimumWidth()) - (drawable4.getMinimumWidth() / 2), rectBottom);
                drawable4.setBounds(rect);
                drawable4.mutate();
                if (z) {
                    ((StickerViewNew) next).setClickableRect(rect);
                } else {
                    ((BubbleTextView) next).setClickableRect(rect);
                }
                Log.d("CheckColor", "--end " + this.count);
                drawable4.draw(canvas);
                if (next instanceof BubbleTextView) {
                    try {
                        drawable5 = getResources().getDrawable(R.drawable.ic_text_btn, null);
                    } catch (Exception unused) {
                        drawable5 = new BitmapDrawable(getResources(), ((StickerViewNew) next).getStickerbitmap());
                    }
                    drawable5.setBounds(new Rect(rect.centerX() - 30, rect.centerY() - 45, rect.centerX() + 30, rect.centerY() + 15));
                } else {
                    try {
                        drawable6 = getResources().getDrawable(((StickerViewNew) next).getStickerResourceId(), null);
                    } catch (Exception unused2) {
                        drawable6 = new BitmapDrawable(getResources(), ((StickerViewNew) next).getStickerbitmap());
                    }
                    drawable6.setBounds(new Rect(rect.centerX() - 30, rect.centerY() - 45, rect.centerX() + 30, rect.centerY() + 15));
                }
                Log.d("CheckColor", "-----===========-------");
            }
        }
        if (VideoEditActivity.mCurrentView != null) {
            View view = VideoEditActivity.mCurrentView;
            int parseColor = Color.parseColor("#FF2626");
            long j5 = this.currentTime - ((long) (timeFullWidth / 2));
            boolean z2 = view instanceof StickerViewNew;
            if (z2) {
                StickerViewNew stickerViewNew2 = (StickerViewNew) view;
                j2 = stickerViewNew2.getmStartDuration() - j5;
                j = stickerViewNew2.getmEndDuration();
            } else {
                BubbleTextView bubbleTextView2 = (BubbleTextView) view;
                j2 = bubbleTextView2.getmStartDuration() - j5;
                j = bubbleTextView2.getmEndDuration();
            }
            long j6 = j - j5;
            float f = ((float) timeFullWidth) / ((float) this.viewWidth);
            int i2 = (int) (((float) j2) / f);
            int i3 = (int) (((float) j6) / f);
            if (z2) {
                drawable = getResources().getDrawable(R.drawable.container_fastscroll_popup_sticker, null);
            } else {
                drawable = getResources().getDrawable(R.drawable.container_fastscroll_popup_text, null);
            }
            int rect2Margin = 6;
            int rect2Top = (this.startRectTopThumb - (drawable.getMinimumHeight() / 2)) - rect2Margin;
            int rect2Bottom = this.startRectTopThumb - rect2Margin;
            int rect2Right = (drawable.getMinimumWidth() + i2) - ((drawable.getMinimumWidth() / 2) / 2);
            int rect2Left = i2 - (drawable.getMinimumWidth() / 2);
//            int rect2Right = rect2Left + (rect2Bottom - rect2Top);
            Rect rect2 = new Rect(rect2Left, rect2Top, rect2Right, rect2Bottom);
            drawable.setBounds(rect2);
            drawable.mutate();
            if (z2) {
                ((StickerViewNew) view).setClickableRect(rect2);
            } else {
                ((BubbleTextView) view).setClickableRect(rect2);
            }
            Log.d("CheckColor", "start-- " + this.count);
            drawable.draw(canvas);
            if (view instanceof BubbleTextView) {
                try {
                    drawable3 = getResources().getDrawable(R.drawable.ic_text_btn, null);
                } catch (Exception unused3) {
                    drawable3 = new BitmapDrawable(getResources(), ((StickerViewNew) view).getStickerbitmap());
                }
                drawable3.setBounds(new Rect(rect2.centerX() - 30, rect2.centerY() - 45, rect2.centerX() + 30, rect2.centerY() + 15));
            } else {
                try {
                    drawable2 = getResources().getDrawable(((StickerViewNew) view).getStickerResourceId(), null);
                } catch (Exception unused4) {
                    drawable2 = new BitmapDrawable(getResources(), ((StickerViewNew) view).getStickerbitmap());
                }
                drawable2.setBounds(new Rect(rect2.centerX() - 30, rect2.centerY() - 45, rect2.centerX() + 30, rect2.centerY() + 15));
            }
            if (view == VideoEditActivity.mCurrentView) {
                Drawable drawable7 = getResources().getDrawable(R.drawable.ic_left_trimmer, null);
                Rect rect3 = new Rect(i2, this.startRectTopThumb, i2 + 35, this.viewHeight);
                this.leftRect = rect3;
                drawable7.setBounds(rect3);
                drawRectTrimmwerUI(canvas, new RectF((float) this.leftRect.left, (float) this.leftRect.top, (float) this.leftRect.right, (float) this.leftRect.bottom), parseColor);
                drawable7.draw(canvas);
                int i4 = this.leftRect.right;
                int i5 = this.startRectTopThumb;
                int i6 = i3 - 5;
                drawRect(canvas, new Rect(i4, i5, i6, i5 + 5), parseColor);
                int i7 = this.leftRect.right;
                int i8 = this.viewHeight;
                drawRect(canvas, new Rect(i7, i8 - 5, i6, i8), parseColor);
                Drawable drawable8 = getResources().getDrawable(R.drawable.ic_right_trimmer, null);
                Rect rect4 = new Rect(i3 - 35, this.startRectTopThumb, i3, this.viewHeight);
                this.rightRect = rect4;
                drawable8.setBounds(rect4);
                drawRectTrimmwerUI(canvas, new RectF((float) this.rightRect.left, (float) this.rightRect.top, (float) this.rightRect.right, (float) this.rightRect.bottom), parseColor);
                drawable8.draw(canvas);
            }
            Log.d("CheckColor", "-----===========-------");
        }
    }

    private void drawTimeRuler(Canvas canvas) {
        int i = this.viewWidth;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        paint.setAlpha(255);
        int i2 = i / 2;
        canvas.drawRoundRect(new RectF((float) (i2 - 3), (float) (this.startRectTopThumb + 10), (float) (i2 + 5), (float) (this.viewHeight - 10)), 5.0f, 5.0f, paint);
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
        Rect rect = new Rect(
                (int) (((float) startTimeLine) / f),
                this.startRectTopThumb,
                (int) (((float) startTimeLine3) / f),
                this.viewHeight
        );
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
                int bottomX = (media.getImageList().get(i6).getWidth() / 2) + (rect.top / 2);
                int topX = (media.getImageList().get(i6).getWidth() / 2) - (rect.top / 2);
                int bottomY = topX + 164;
                int topY = bottomX - 164;
                canvas.drawBitmap(media.getImageList().get(i6), new Rect(0, topX, media.getImageList().get(i6).getWidth(), bottomX), new Rect(i4, rect.top, i, rect.bottom), (Paint) null);
            }
            i6++;
            i7 = i4;
        }
        invalidate();
    }

    private void drawRect(Canvas canvas, Rect rect, int i) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i);
        paint.setAlpha(255);
        paint.setShader(new LinearGradient((float) rect.left, 0.0f, (float) rect.right, 0.0f, Color.parseColor("#027EFE"), Color.parseColor("#A063F4"), Shader.TileMode.REPEAT));
        canvas.drawRoundRect(new RectF((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom), 15.0f, 15.0f, paint);
    }

    private void drawRectTrimmwer(Canvas canvas, RectF rectF, int i) {
        int[] iArr = {i, i, i, i, i};
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(255);
        paint.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, iArr, (float[]) null, Shader.TileMode.REPEAT));
        canvas.drawRoundRect(rectF, 15.0f, 15.0f, paint);
    }

    private void drawRectTrimmwerUI(Canvas canvas, RectF rectF, int i) {
        int color = Color.parseColor("#7D3CFF");
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i);
        paint.setAlpha(255);
        paint.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, color, color, Shader.TileMode.REPEAT));
        canvas.drawRoundRect(rectF, 0.0f, 50.0f, paint);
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
                        Sticker_TimelineView.this.fling_Scrolling = true;
                        if (Sticker_TimelineView.this.newX > Sticker_TimelineView.this.oldX) {
                            Sticker_TimelineView.access$024(Sticker_TimelineView.this, fArr[0] * 300.0f);
                        } else {
                            Sticker_TimelineView.access$016(Sticker_TimelineView.this, fArr[0] * 300.0f);
                        }
                        float[] fArr2 = fArr;
                        if (((double) fArr2[0]) > 0.01d) {
                            fArr2[0] = (float) (((double) fArr2[0]) - 0.03d);
                        } else {
                            cancel();
                            Sticker_TimelineView.this.fling_Scrolling = false;
                            VideoEditActivity.stickerTimelineScrolling = false;
                        }
                        if (Sticker_TimelineView.this.currentTime < Sticker_TimelineView.this.mediaList.get(0).getStartTrim()) {
                            Sticker_TimelineView sticker_TimelineView = Sticker_TimelineView.this;
                            sticker_TimelineView.currentTime = sticker_TimelineView.mediaList.get(0).getStartTrim();
                            Sticker_TimelineView.this.scrollFling.cancel();
                        }
                        if (Sticker_TimelineView.this.currentTime > Sticker_TimelineView.this.mediaList.get(0).getEndTrim()) {
                            Sticker_TimelineView sticker_TimelineView2 = Sticker_TimelineView.this;
                            sticker_TimelineView2.currentTime = sticker_TimelineView2.mediaList.get(0).getEndTrim();
                            Sticker_TimelineView.this.scrollFling.cancel();
                        }
                        Sticker_TimelineView.this.callback.onSeekEnd(Sticker_TimelineView.this.currentTime);
                    }

                    @Override
                    public void onFinish() {
                        VideoEditActivity.stickerTimelineScrolling = false;
                        Sticker_TimelineView.this.fling_Scrolling = false;
                        Log.d("CheckFling-->", "" + Sticker_TimelineView.this.fling_Scrolling);
                    }
                };
                VideoEditActivity.stickerTimelineScrolling = true;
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
                this.trimTemp = this.mediaList.get(this.trimIndex).getStartTrim();
            } else if (this.rectTrimEnd.contains(i, i2)) {
                this.dragMode = DragMode.TRIMEND;
                this.trimTemp = this.mediaList.get(this.trimIndex).getEndTrim();
            }
        }
        int i3 = (int) f;
        int i4 = (int) f2;
        if (this.leftRect.contains(i3, i4)) {
            this.dragMode = DragMode.STARTTIME;
            if (VideoEditActivity.mCurrentView instanceof StickerViewNew) {
                this.trimTemp = ((StickerViewNew) VideoEditActivity.mCurrentView).getmStartDuration();
            } else {
                this.trimTemp = ((BubbleTextView) VideoEditActivity.mCurrentView).getmStartDuration();
            }
        } else if (this.rightRect.contains(i3, i4)) {
            this.dragMode = DragMode.ENDTIME;
            if (VideoEditActivity.mCurrentView instanceof StickerViewNew) {
                this.trimTemp = ((StickerViewNew) VideoEditActivity.mCurrentView).getmEndDuration();
            } else {
                this.trimTemp = ((BubbleTextView) VideoEditActivity.mCurrentView).getmEndDuration();
            }
        }
        Iterator<View> it2 = StickerFinal.mViewsFinalList.iterator();
        while (it2.hasNext()) {
            View next = it2.next();
            if (next instanceof StickerViewNew) {
                StickerViewNew stickerViewNew = (StickerViewNew) next;
                if (stickerViewNew.getClickableRect().contains(i3, i4)) {
                    VideoEditActivity.mCurrentView = stickerViewNew;
                    this.dragMode = DragMode.DRAG_ITEM;
                    this.trimTemp = stickerViewNew.getmEndDuration();
                }
            } else {
                BubbleTextView bubbleTextView = (BubbleTextView) next;
                if (bubbleTextView.getClickableRect().contains(i3, i4)) {
                    VideoEditActivity.mCurrentView = bubbleTextView;
                    this.dragMode = DragMode.DRAG_ITEM;
                    this.trimTemp = bubbleTextView.getmEndDuration();
                }
            }
        }
        long j = this.currentTime;
        this.startTouchTime = j;
        this.callback.onSeekStart(j);
    }

    public void onTouchMove(float f, float f2) {
        long j;
        long j2;
        if (this.dragMode == DragMode.SCROLL) {
            long j3 = this.startTouchTime - ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            this.currentTime = j3;
            if (j3 < this.mediaList.get(0).getStartTrim()) {
                this.currentTime = this.mediaList.get(0).getStartTrim();
            }
            if (j3 > this.mediaList.get(0).getEndTrim()) {
                this.currentTime = this.mediaList.get(0).getEndTrim();
            }
        } else if (this.dragMode == DragMode.TRIMSTART) {
            long j4 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j4 < 0) {
                j4 = 0;
            }
            Iterator<View> it2 = StickerFinal.mViewsFinalList.iterator();
            while (it2.hasNext()) {
                View next = it2.next();
                if (next instanceof StickerViewNew) {
                    StickerViewNew stickerViewNew = (StickerViewNew) next;
                    if (stickerViewNew.getmStartDuration() <= j4) {
                        stickerViewNew.setmStartDuration(j4);
                        stickerViewNew.setmEndDuration((stickerViewNew.getmEndDuration() - stickerViewNew.getmStartDuration()) + j4);
                    }
                } else {
                    BubbleTextView bubbleTextView = (BubbleTextView) next;
                    if (bubbleTextView.getmStartDuration() <= j4) {
                        bubbleTextView.setmStartDuration(j4);
                        bubbleTextView.setmEndDuration((bubbleTextView.getmEndDuration() - bubbleTextView.getmStartDuration()) + j4);
                    }
                }
            }
            if (j4 + 3000 <= this.mediaList.get(this.trimIndex).getEndTrim()) {
                this.mediaList.get(this.trimIndex).setStartTrim(j4);
            } else {
                this.mediaList.get(this.trimIndex).setStartTrim(this.mediaList.get(this.trimIndex).getEndTrim() - 3000);
            }
        } else if (this.dragMode == DragMode.TRIMEND) {
            long j5 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j5 > this.mediaList.get(this.trimIndex).getFileDurationMs()) {
                j5 = this.mediaList.get(this.trimIndex).getFileDurationMs();
            }
            if (this.mediaList.get(this.trimIndex).getStartTrim() + 3000 <= j5) {
                this.mediaList.get(this.trimIndex).setEndTrim(j5);
            } else {
                this.mediaList.get(this.trimIndex).setEndTrim(this.mediaList.get(this.trimIndex).getStartTrim() + 3000);
            }
        } else if (this.dragMode == DragMode.STARTTIME) {
            long j6 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j6 < ((long) ((int) this.mediaList.get(0).getStartTrim()))) {
                j6 = (long) ((int) this.mediaList.get(0).getStartTrim());
            }
            if (VideoEditActivity.mCurrentView instanceof StickerViewNew) {
                if (j6 < ((StickerViewNew) VideoEditActivity.mCurrentView).getmEndDuration() - 600) {
                    ((StickerViewNew) VideoEditActivity.mCurrentView).setmStartDuration((long) ((int) j6));
                } else {
                    ((StickerViewNew) VideoEditActivity.mCurrentView).setmStartDuration(((StickerViewNew) VideoEditActivity.mCurrentView).getmEndDuration() - 600);
                }
            } else if (j6 < ((BubbleTextView) VideoEditActivity.mCurrentView).getmEndDuration() - 600) {
                ((BubbleTextView) VideoEditActivity.mCurrentView).setmStartDuration((long) ((int) j6));
            } else {
                ((BubbleTextView) VideoEditActivity.mCurrentView).setmStartDuration(((BubbleTextView) VideoEditActivity.mCurrentView).getmEndDuration() - 600);
            }
        } else if (this.dragMode == DragMode.ENDTIME) {
            long j7 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j7 > this.mediaList.get(this.trimIndex).getEndTrim()) {
                j7 = this.mediaList.get(this.trimIndex).getEndTrim();
            }
            if (VideoEditActivity.mCurrentView instanceof StickerViewNew) {
                if (j7 > ((StickerViewNew) VideoEditActivity.mCurrentView).getmStartDuration() + 600) {
                    ((StickerViewNew) VideoEditActivity.mCurrentView).setmEndDuration(j7);
                } else {
                    ((StickerViewNew) VideoEditActivity.mCurrentView).setmEndDuration(((StickerViewNew) VideoEditActivity.mCurrentView).getmStartDuration() + 600);
                }
            } else if (j7 > ((BubbleTextView) VideoEditActivity.mCurrentView).getmStartDuration() + 600) {
                ((BubbleTextView) VideoEditActivity.mCurrentView).setmEndDuration(j7);
            } else {
                ((BubbleTextView) VideoEditActivity.mCurrentView).setmEndDuration(((BubbleTextView) VideoEditActivity.mCurrentView).getmStartDuration() + 600);
            }
        } else if (this.dragMode == DragMode.DRAG_ITEM) {
            if (VideoEditActivity.mCurrentView instanceof StickerViewNew) {
                j2 = ((StickerViewNew) VideoEditActivity.mCurrentView).getmEndDuration();
                j = ((StickerViewNew) VideoEditActivity.mCurrentView).getmStartDuration();
            } else {
                j2 = ((BubbleTextView) VideoEditActivity.mCurrentView).getmEndDuration();
                j = ((BubbleTextView) VideoEditActivity.mCurrentView).getmStartDuration();
            }
            long j8 = j2 - j;
            long j9 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j9 > this.mediaList.get(0).getEndTrim()) {
                j9 = this.mediaList.get(0).getEndTrim();
            }
            int i = (int) (j9 - j8);
            if (((long) i) < this.mediaList.get(0).getStartTrim()) {
                i = (int) this.mediaList.get(0).getStartTrim();
            }
            long j10 = (long) i;
            int i2 = (int) (j8 + j10);
            if (VideoEditActivity.mCurrentView instanceof StickerViewNew) {
                ((StickerViewNew) VideoEditActivity.mCurrentView).setmEndDuration((long) i2);
                ((StickerViewNew) VideoEditActivity.mCurrentView).setmStartDuration(j10);
            } else {
                ((BubbleTextView) VideoEditActivity.mCurrentView).setmEndDuration((long) i2);
                ((BubbleTextView) VideoEditActivity.mCurrentView).setmStartDuration(j10);
            }
        } else if (this.dragMode == DragMode.DRAG_ITEM_MUSIC) {
            int endTime = (int) (VideoEditActivity.selectedmusicFinal.getEndTime() - VideoEditActivity.selectedmusicFinal.getStartTime());
            long j11 = this.trimTemp + ((long) ((((float) timeFullWidth) / ((float) this.viewWidth)) * (f - this.startTouch.x)));
            if (j11 > this.mediaList.get(this.trimIndex).getFileDurationMs()) {
                j11 = this.mediaList.get(this.trimIndex).getFileDurationMs();
            }
            long j12 = (long) endTime;
            int i3 = (int) (j11 - j12);
            if (i3 < 0) {
                j11 = j12;
                i3 = 0;
            }
            VideoEditActivity.selectedmusicFinal.setEndTime((float) ((int) j11));
            VideoEditActivity.selectedmusicFinal.setStartTime((float) i3);
        }
        this.callback.setTiming(this.mediaList.get(0).getStartTrim(), this.mediaList.get(0).getEndTrim());
    }

    public void onTouchEnd(float f, float f2) {
        this.callback.onSeekEnd(this.currentTime);
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) { // int w, int h, int oldW, int oldH
        super.onSizeChanged(i, i2, i3, i4);
        this.viewWidth = i;
        this.viewHeight = i2;
        this.startRectTopThumb = i2 - ((i2 * 75) / 100); // i2 - ((i2 * 40) / 100);
    }

    public void setCurrentTime(long j) {
        this.currentTime = j;
    }

    public void setDurationTime(long j) {
        this.durationTime = j;
    }

    public void setmediaList(List<Media> list) {
        this.mediaList = list;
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

    @Override
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Log.d("CheckTouch_Test", "VelocityX " + f);
        return false;
    }

    private void endFlingMotion() {
        this.mScrolling = false;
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
