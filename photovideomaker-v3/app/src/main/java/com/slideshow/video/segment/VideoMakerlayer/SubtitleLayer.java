package com.slideshow.video.segment.VideoMakerlayer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;

import java.util.ArrayList;
import java.util.List;

import com.slideshow.video.opengl.BitmapTexture;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.BitmapInfo;
import com.slideshow.video.util.AppResources;
import com.slideshow.video.util.PhotoUtil;


public class SubtitleLayer extends MovieLayer {

    private static final int MAX_LEN = 15;
    private static final int MARGIN_BOTTOM_DP = 20;
    private static final float STROKE_WIDTH_DP = 1.5f;


    private String prewedding_mText;
    private int prewedding_mMarginBottom;
    private final List<BitmapInfo> mBitmapInfos = new ArrayList<BitmapInfo>();

    private final RectF prewedding_mDstRect = new RectF();

    private float prewedding_mDisappearRate;

    public SubtitleLayer() {
    }

    @Override
    public void prewedding_drawFrame(GLESCanvas canvas, float progress) {
        if (mBitmapInfos == null || mBitmapInfos.size() == 0) {
            return;
        }
        float rate = 1f / mBitmapInfos.size();
        int index = (int) (progress / rate);
        index = index >= mBitmapInfos.size() ? (mBitmapInfos.size() - 1) : index;
        float subProgress = progress % rate / rate;
        BitmapInfo bitmapInfo = mBitmapInfos.get(index);

        float cx = prewedding_mViewprotRect.centerX();
        float w = bitmapInfo.prewedding_srcShowRect.width();
        float b = prewedding_mViewprotRect.bottom - prewedding_mMarginBottom;
        prewedding_mDstRect.set(cx - w / 2f, b - bitmapInfo.prewedding_srcShowRect.height(), cx + w / 2f, b);

        if (subProgress < prewedding_mDisappearRate) { //渐现
            subProgress = (prewedding_mDisappearRate -subProgress)/ prewedding_mDisappearRate;
            canvas.drawMixed(bitmapInfo.prewedding_bitmapTexture, 0, subProgress, bitmapInfo.prewedding_srcShowRect, prewedding_mDstRect);
        } else { //消失
            subProgress = (subProgress - prewedding_mDisappearRate) / (1 - prewedding_mDisappearRate);
            canvas.drawMixed(bitmapInfo.prewedding_bitmapTexture, 0, subProgress, bitmapInfo.prewedding_srcShowRect, prewedding_mDstRect);
        }
    }

    public void setDisappearRate(float rate) {
        prewedding_mDisappearRate = rate;
    }

    @Override
    public int prewedding_getRequiredPhotoNum() {
        return 0;
    }

    @Override
    public void prepare() {

    }

    private Bitmap genBitmapFromStr(String str, TextPaint textPaint, float density) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }

        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        int h = (int) (Math.abs(fontMetrics.ascent) + Math.abs(fontMetrics.descent));
        int w = (int) textPaint.measureText(str);
        Bitmap bitmap = PhotoUtil.createBitmapOrNull(w, h, Bitmap.Config.ARGB_4444);
        if (bitmap == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmap);

        textPaint.setColor(0xFF343434);
        textPaint.setStrokeWidth(density * STROKE_WIDTH_DP + 0.5f);
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setFakeBoldText(true);
        canvas.drawText(str, 0, Math.abs(fontMetrics.ascent), textPaint);

        textPaint.setColor(0xFFFFFFFF);
        textPaint.setStrokeWidth(0);
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setFakeBoldText(false);
        canvas.drawText(str, 0, Math.abs(fontMetrics.ascent), textPaint);

        return bitmap;
    }

    @Override
    public void prewedding_setViewprot(int l, int t, int r, int b) {
        super.prewedding_setViewprot(l, t, r, b);
    }

    @Override
    public void release() {
        if (mBitmapInfos != null) {
            for (BitmapInfo bitmapInfo : mBitmapInfos) {
                bitmapInfo.prewedding_bitmapTexture.recycle();
            }
            mBitmapInfos.clear();
        }
    }

    public void prewedding_setSubtitle(String subtitle) {
        prewedding_mText = subtitle;
        prewedding_genSubtitles();
    }

    private void prewedding_genSubtitles() {
        if (TextUtils.isEmpty(prewedding_mText)) {
            return;
        }

        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        float density = AppResources.getInstance().prewedding_getAppRes().getDisplayMetrics().density;
        int textSizeSp = 18;
        int textSize = (int) (density * textSizeSp + 0.5f);
        textPaint.setTextSize(textSize);

        List<String> strList = new ArrayList<String>();
        StringBuilder str = new StringBuilder(prewedding_mText);
        while (str.length() > 0) {
            if (str.length() > MAX_LEN) {
                strList.add(str.substring(0, MAX_LEN));
                str.delete(0, MAX_LEN);
            } else {
                strList.add(str.toString());
                str.delete(0, str.length());
            }
        }

        for (String subtitle : strList) {
            Bitmap bitmap = genBitmapFromStr(subtitle, textPaint, density);
            if (bitmap != null) {
                BitmapInfo bitmapInfo = new BitmapInfo();
                bitmapInfo.prewedding_bitmapTexture = new BitmapTexture(bitmap);
                bitmapInfo.prewedding_bitmapTexture.setOpaque(false);
                bitmapInfo.prewedding_srcRect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                bitmapInfo.prewedding_srcShowRect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                mBitmapInfos.add(bitmapInfo);
            }
        }

        prewedding_mMarginBottom = (int) (density * MARGIN_BOTTOM_DP + 0.5f);
    }
}
