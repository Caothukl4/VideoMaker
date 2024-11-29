package com.slideshow.video.segment.VideoMakerlayer;

import android.graphics.Rect;

import java.util.List;

import com.slideshow.video.opengl.GLESCanvas;
import com.slideshow.video.segment.BitmapInfo;
import com.slideshow.video.util.PhotoUtil;
import com.slideshow.video.util.ScaleType;


public class TestMuiltBitmapLayer extends MovieLayer {

    private final Rect prewedding_mTempRect = new Rect();

    @Override
    public void prewedding_drawFrame(GLESCanvas canvas, float progress) {
        AvailableRect[] dstAvailableRect = prewedding_mParentLayer == null ? null : prewedding_mParentLayer.getChildLayerRects(progress);

        if (prewedding_mBitmapInfos == null || dstAvailableRect == null || dstAvailableRect.length == 0) {
            return;
        }

        for (int i = 0; i < dstAvailableRect.length; i++) {
            AvailableRect availableRect = dstAvailableRect[i];
            BitmapInfo bitmapInfo = i < prewedding_mBitmapInfos.size() ? prewedding_mBitmapInfos.get(i) : null;
            if (bitmapInfo == null || bitmapInfo.prewedding_bitmapTexture == null || availableRect == null || availableRect.prewedding_rectF == null) {
                continue;
            }

            if (bitmapInfo.prewedding_scaleType == ScaleType.CENTER_CROP) {
                PhotoUtil.getCroppedRect(
                        prewedding_mTempRect,
                        bitmapInfo.prewedding_srcRect.width(),
                        bitmapInfo.prewedding_srcRect.height(),
                        dstAvailableRect[i].prewedding_rectF.width(),
                        dstAvailableRect[i].prewedding_rectF.height());
                bitmapInfo.prewedding_srcShowRect.set(prewedding_mTempRect);
            }

            canvas.save();
            float cx, cy;
            if (availableRect.prewedding_rotationPivot == null) {
                cx = availableRect.prewedding_rectF.centerX();
                cy = availableRect.prewedding_rectF.centerY();
            } else {
                cx = availableRect.prewedding_rotationPivot.x;
                cy = availableRect.prewedding_rotationPivot.y;
            }
            canvas.translate(cx, cy);
            canvas.rotate(-availableRect.prewedding_rotation, 0f, 0f, -1f);
            canvas.translate(-cx, -cy);
            canvas.drawTexture(bitmapInfo.prewedding_bitmapTexture, bitmapInfo.prewedding_srcShowRect, availableRect.prewedding_rectF);
            canvas.restore();
        }
    }

    @Override
    public void prewedding_allocPhotos(List<BitmapInfo> bitmapInfos) {
        super.prewedding_allocPhotos(bitmapInfos);
    }

    @Override
    public AvailableRect[] getChildLayerRects(float progress) {
        return null;
    }

    @Override
    public int prewedding_getRequiredPhotoNum() {
        return 4;
    }

    @Override
    public void prepare() {

    }

    @Override
    public void release() {

    }
}
