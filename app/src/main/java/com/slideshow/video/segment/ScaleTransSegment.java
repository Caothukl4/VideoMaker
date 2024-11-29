package com.slideshow.video.segment;

import android.text.TextUtils;

import java.util.List;

import com.slideshow.video.model.PhotoData;
import com.slideshow.video.model.PhotoInfo;
import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.VideoMakerlayer.MovieLayer;
import com.slideshow.video.segment.VideoMakerlayer.ScaleTransLayer;
import com.slideshow.video.segment.VideoMakerlayer.SubtitleLayer;


public class ScaleTransSegment extends AbsLayerSegment {

    private static final int SCALE_DURATION_SHORT = 2000;
    private static final int SCALE_DURATION_LONG = 3000;
    private static final int TRANS_DURATION_LONG = 700;

    private int prewedding_mScaleDuration;

    private String prewedding_mDesStr;

    private ScaleTransLayer prewedding_mScaleLayer;
    private SubtitleLayer prewedding_mSubtitleLayer;
    private float prewedding_mScaleRate;

    public ScaleTransSegment(){
        IS_DURATION_VARIABLE = true;
    }
    @Override
    protected MovieLayer[] initLayers() {
        prewedding_mScaleLayer = new ScaleTransLayer(1f, 1.05f);
        prewedding_mSubtitleLayer = new SubtitleLayer();
        return new MovieLayer[]{prewedding_mScaleLayer, prewedding_mSubtitleLayer};
    }

    @Override
    public void drawFrame(GLESCanvas canvas, float segmentProgress) {
        super.drawFrame(canvas, segmentProgress);
    }

    @Override
    public void onPrepare() {
        super.onPrepare();
        PhotoInfo photoInfo = null;
        if (prewedding_mPhotos != null && prewedding_mPhotos.size() > 0) {
            photoInfo = prewedding_mPhotos.get(0).getPhotoInfo();
        }
        initSubtitle(photoInfo);
    }

    @Override
    public void allocPhotos(List<PhotoData> photos) {
        super.allocPhotos(photos);

    }

    private void initSubtitle(PhotoInfo photoInfo) {
        prewedding_mDesStr = photoInfo == null ? null : photoInfo.description;
        if (TextUtils.isEmpty(prewedding_mDesStr)) {
            prewedding_mScaleDuration = SCALE_DURATION_SHORT;
        } else {
            int count = prewedding_mDesStr.length() / 15;
            count += prewedding_mDesStr.length() % 15 == 0 ? 0 : 1;
            prewedding_mScaleDuration = count * SCALE_DURATION_LONG;
        }
        prewedding_mScaleRate = prewedding_mScaleDuration / (float) (prewedding_mScaleDuration + TRANS_DURATION_LONG);
        prewedding_mScaleLayer.setScaleRate(prewedding_mScaleRate);
        prewedding_mSubtitleLayer.setDisappearRate(SCALE_DURATION_LONG / (float) (SCALE_DURATION_LONG + TRANS_DURATION_LONG));
        prewedding_mSubtitleLayer.prewedding_setSubtitle(prewedding_mDesStr);
    }

    @Override
    public int getDuration() {
        return prewedding_mScaleDuration + TRANS_DURATION_LONG;
    }

    @Override
    public int getRequiredPhotoNum() {
        return 1;
    }

    @Override
    public boolean prewedding_showNextAsBackground() {
        return true;
    }
}
