package com.slideshow.video.segment.VideoMakerlayer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

import java.util.ArrayList;
import java.util.List;

import com.slideshow.video.filter.MovieFilter;
import com.slideshow.video.opengl.BitmapTexture;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.BitmapInfo;
import com.slideshow.video.util.AppResources;

public class MovieTextLayer extends MovieLayer {
    private final String prewedding_mText = "啦啦啦，啦啦啦\n我是卖报的小行家。";
    private final TextPaint prewedding_mTextPaint;
    private List<BitmapInfo> prewedding_mTextBmList;
    private BitmapTexture prewedding_mCoverTexture;
    private final float prewedding_mRateY = 0.7f;
    private final RectF prewedding_mDstRect = new RectF();
    private final MovieFilter prewedding_mMovieFilter;

    public MovieTextLayer() {
        prewedding_mTextPaint = new TextPaint();
        prewedding_mTextPaint.setAntiAlias(true);
        int textSizeSp = 20;
        float textSize = AppResources.getInstance().prewedding_getAppRes().getDisplayMetrics().density * textSizeSp + 0.5f;
        prewedding_mTextPaint.setTextSize(textSize);
        prewedding_mTextPaint.setColor(Color.RED);
        prewedding_mMovieFilter = new MovieFilter();
    }

    @Override
    public void prewedding_drawFrame(GLESCanvas canvas, float progress) {
        if (prewedding_mTextBmList == null || prewedding_mTextBmList.size() == 0) {
            return;
        }
        int y = 300;
        for (int i = 0; i < 1; i++) {
            BitmapInfo bitmapInfo = prewedding_mTextBmList.get(i);
            BitmapTexture bitmapTexture = bitmapInfo.prewedding_bitmapTexture;
            int w = bitmapInfo.prewedding_srcRect.width();
            int h = bitmapInfo.prewedding_srcRect.height();
            float cx = prewedding_mViewprotRect.centerX();
            float b = prewedding_mViewprotRect.height() * prewedding_mRateY;
            prewedding_mDstRect.set(cx - w / 2f, b - h, cx + w / 2f, b - h * progress);
            bitmapInfo.prewedding_srcShowRect.set(
                    bitmapInfo.prewedding_srcShowRect.left,
                    bitmapInfo.prewedding_srcRect.top + h * progress,
                    bitmapInfo.prewedding_srcShowRect.right,
                    bitmapInfo.prewedding_srcRect.bottom);

            prewedding_mMovieFilter.setRange(0,0);
            if(!bitmapTexture.isLoaded()){
                bitmapTexture.updateContent(canvas);
            }
            prewedding_mMovieFilter.drawFrame(progress,bitmapTexture.getId(),bitmapInfo.prewedding_srcRect,bitmapInfo.prewedding_srcShowRect, prewedding_mDstRect);
            y += 200;
        }
    }

    @Override
    public int prewedding_getRequiredPhotoNum() {
        return 0;
    }

    @Override
    public void prepare() {
        int width = (int) (prewedding_mViewprotRect.width() * 0.75f);
        StaticLayout staticLayout = new StaticLayout(prewedding_mText, prewedding_mTextPaint, width, Layout.Alignment.ALIGN_CENTER, 1, 0, true);
        prewedding_mTextBmList = new ArrayList<BitmapInfo>(staticLayout.getLineCount());
        for (int i = 0; i < staticLayout.getLineCount(); i++) {
            int s = staticLayout.getLineStart(i);
            int e = staticLayout.getLineEnd(i);
            Bitmap bitmap = prewedding_strToBitmap(prewedding_mText.substring(s, e), prewedding_mTextPaint);
            BitmapTexture bitmapTexture = new BitmapTexture(bitmap);
            bitmapTexture.setOpaque(false);
            BitmapInfo bitmapInfo = new BitmapInfo();
            bitmapInfo.prewedding_srcRect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
            bitmapInfo.prewedding_srcShowRect.set(bitmapInfo.prewedding_srcRect);
            bitmapInfo.prewedding_bitmapTexture = bitmapTexture;
            prewedding_mTextBmList.add(bitmapInfo);
        }
        prewedding_mMovieFilter.init();
    }

    public static Bitmap prewedding_strToBitmap(String str, TextPaint textPaint) {
        str = str == null ? "" : str;
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        int h = (int) (Math.abs(fontMetrics.ascent) + Math.abs(fontMetrics.descent));
        int w = (int) Math.ceil(textPaint.measureText(str));
        Bitmap bitmap = null;

        try {
            bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e) {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(Color.TRANSPARENT);
        canvas.drawText(str, 0, Math.abs(fontMetrics.ascent), textPaint);
        return bitmap;
    }

    @Override
    public void release() {

    }
}
