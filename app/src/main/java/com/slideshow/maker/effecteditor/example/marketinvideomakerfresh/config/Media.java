package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.AsyncTask;


import com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.views.MusicTimeline.Music_TimelineView;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
public class Media {
    public static ArrayList<Bitmap> frames = new ArrayList<>();
    private final Context context;
    private Music_TimelineView default_timelineView;
    private long endTrim;
    private long fileDurationMs;
    private Uri filePath;
    private Bitmap icon;

    List<Bitmap> imageList;
    private long startTimeLine;
    private long startTrim;
    private String uuid;
    private final float density = 1.0f;
    public boolean createBitmapInBG = true;
    int iconIndex = 0;
    LoadFramesThumb loadFramesThumb = new LoadFramesThumb();

    public Media(Context context, String str) {
        this.context = context;
        this.uuid = str;
    }

    private static Bitmap createSquaredBitmap(Bitmap bitmap) {
        int max = Math.max(bitmap.getWidth(), bitmap.getHeight());
        Bitmap createBitmap = Bitmap.createBitmap(150, (int) (((double) max) * 0.25d), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmap, (float) ((max - bitmap.getWidth()) / 2), (float) ((max - bitmap.getHeight()) / 2), (Paint) null);
        return createBitmap;
    }

    public static Bitmap ScaleBitmap(Bitmap bitmap, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        Matrix matrix = new Matrix();
        matrix.setScale(((float) i) / ((float) bitmap.getWidth()), ((float) i2) / ((float) bitmap.getHeight()));
        canvas.drawBitmap(bitmap, matrix, new Paint());
        return createBitmap;
    }

    public Music_TimelineView getDefault_timelineView() {
        return this.default_timelineView;
    }

    public Media setDefault_timelineView(Music_TimelineView music_TimelineView) {
        this.default_timelineView = music_TimelineView;
        return this;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public Media init() {
        generateThumbMedia();
        return this;
    }

    public long getStartTimeLine() {
        return this.startTimeLine;
    }

    public Media setStartTimeLine(long j) {
        this.startTimeLine = j;
        return this;
    }

    public Bitmap getIcon() {
        return this.icon;
    }

    public Media setIcon(Bitmap bitmap) {
        this.icon = bitmap;
        return this;
    }

    public long getStartTrim() {
        return this.startTrim;
    }

    public Media setStartTrim(long j) {
        this.startTrim = j;
        return this;
    }

    public Uri getFilePath() {
        return this.filePath;
    }

    public Media setFilePath(Uri uri) {
        this.filePath = uri;
        return this;
    }

    int dp(float f) {
        if (f == 0.0f) {
            return 0;
        }
        return (int) Math.ceil((double) (f * 1.0f));
    }

    public void generateThumbMedia() {
        try {
            this.imageList = new ArrayList();
            this.loadFramesThumb.execute(this.context);
        } catch (Exception unused) {
        }
    }

    public Bitmap getIconBitmap(Bitmap bitmap) {
        Bitmap bitmap2;
        try {
            float width = (float) bitmap.getWidth();
            float height = (float) bitmap.getHeight();
            new Matrix().postScale(((float) ((int) ((width / height) * 200.0f))) / width, 200.0f / height);
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                bitmap2 = Bitmap.createBitmap(bitmap, (bitmap.getWidth() / 2) - (bitmap.getHeight() / 2), 0, bitmap.getHeight(), bitmap.getHeight());
            } else {
                bitmap2 = Bitmap.createBitmap(bitmap, 0, (bitmap.getHeight() / 2) - (bitmap.getWidth() / 2), bitmap.getWidth(), bitmap.getWidth());
            }
            bitmap.recycle();
            return bitmap2;
        } catch (Exception unused) {
            return null;
        }
    }

    public long getFileDurationMs() {
        return this.fileDurationMs;
    }

    public Media setFileDurationMs(long j) {
        this.fileDurationMs = j;
        return this;
    }

    public long getEndTrim() {
        return this.endTrim;
    }

    public Media setEndTrim(long j) {
        this.endTrim = j;
        return this;
    }


    public  class LoadFramesThumb extends AsyncTask<Context, Void, Void> {
        Bitmap decoded;

        public Void doInBackground(Context... contextArr) {
            Canvas canvas;
            if (Media.this.createBitmapInBG) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                int i = 0;
                mediaMetadataRetriever.setDataSource(contextArr[0], Media.this.getFilePath());
                Bitmap iconBitmap = Media.this.getIconBitmap(mediaMetadataRetriever.getFrameAtTime());
                float width = ((float) iconBitmap.getWidth()) / ((float) iconBitmap.getHeight());
                int i2 = (int) (200.0f * width);
                long j = (long) (width * 1500.0f);
                Bitmap createBitmap = Bitmap.createBitmap(200, 200, Bitmap.Config.RGB_565);
                Canvas canvas2 = new Canvas(createBitmap);
                Paint paint = new Paint();
                paint.setColor(-16777216);
                paint.setStyle(Paint.Style.FILL);
                ArrayList arrayList = new ArrayList();
                canvas2.drawRect(new Rect(0, 0, 200, 200), paint);
                long j2 = 0;
                int i3 = 0;
                while (j2 <= Media.this.getFileDurationMs()) {
                    try {
                        if (Media.this.createBitmapInBG) {
                            System.gc();
                            try {
                                Bitmap iconBitmap2 = Media.this.getIconBitmap(mediaMetadataRetriever.getFrameAtTime(j2 * 1000));
                                paint.setColor(-1);
                                Rect rect = new Rect(i, i, iconBitmap2.getWidth(), iconBitmap2.getHeight());
                                try {
                                    Rect rect2 = new Rect(i, i, i2, 200);
                                    canvas = canvas2;
                                    try {
                                        canvas.drawBitmap(iconBitmap2, rect, rect2, paint);
                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 30, byteArrayOutputStream);
                                        Bitmap decodeStream = BitmapFactory.decodeStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                                        this.decoded = decodeStream;
                                        arrayList.add(decodeStream);
                                        Media.this.setImageList(arrayList);
                                        Media.this.setIconIndex(i3);
                                        i3++;
                                        System.gc();
                                        this.decoded = null;
                                    } catch (Exception unused) {
                                    }
                                } catch (Exception unused2) {
                                    canvas = canvas2;
                                }
                            } catch (Exception unused3) {
                                canvas = canvas2;
                                j2 += j;
                                canvas2 = canvas;
                                i = 0;
                            }
                        } else {
                            canvas = canvas2;
                            System.gc();
                        }
                    } catch (Exception unused4) {
                        canvas = canvas2;
                    }
                    j2 += j;
                    canvas2 = canvas;
                    i = 0;
                }
                return null;
            }
            System.gc();
            this.decoded = null;
            return null;
        }

        public void onPostExecute(Void r1) {
            super.onPostExecute( r1);
        }
    }

    public void setImageList(List<Bitmap> list) {
        this.imageList = list;
    }

    public List<Bitmap> getImageList() {
        return this.imageList;
    }

    public Media setIconIndex(int i) {
        this.iconIndex = i;
        return this;
    }


    public class Loadframes extends AsyncTask<Context, Void, Void> {

        @Override 
        protected void onPreExecute() {
            super.onPreExecute();
            Media.frames.clear();
        }

        public Void doInBackground(Context... contextArr) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(contextArr[0], Media.this.getFilePath());
            Bitmap iconBitmap = Media.this.getIconBitmap(mediaMetadataRetriever.getFrameAtTime());
            float width = ((float) iconBitmap.getWidth()) / ((float) iconBitmap.getHeight());
            iconBitmap.recycle();
            Media.this.setIcon(Bitmap.createBitmap((int) (((float) Media.this.getFileDurationMs()) / (((float) ((long) (width * 1000.0f))) / ((float) ((int) (200.0f * width))))), 200, Bitmap.Config.ARGB_8888));
            return null;
        }
    }

    public void destroyTimelineDraw() {
        this.createBitmapInBG = false;
        this.loadFramesThumb.cancel(true);
    }
}
