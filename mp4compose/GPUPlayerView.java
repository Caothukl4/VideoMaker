package com.demo.quickvideoeditor.effecteditor.example.marketinvideomakerfresh.views.playerview;

import android.app.Activity;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Size;

import androidx.annotation.IntDef;

import com.daasuu.mp4compose.filter.GlFilter;
import com.daasuu.mp4compose.filter.GlFilterGroup;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.video.VideoListener;
import com.demo.quickvideoeditor.effecteditor.example.marketinvideomakerfresh.utils.PlayerScaleType;

public class GPUPlayerView extends GLSurfaceView implements VideoListener {
    private static final String TAG = "GPUPlayerView";
    private Size outSize;
    private SimpleExoPlayer player;
    private PlayerScaleType playerScaleType;
    private final GPUPlayerRenderer renderer;
    private Size srcSize;
    private float videoAspect;

    @Override
    public void onRenderedFirstFrame() {
    }

    @Override
    public  void onSurfaceSizeChanged(int i, int i2) {

    }

    public GPUPlayerView(Context context) {
        this(context, null);
    }

    public GPUPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.videoAspect = 1.0f;
        this.playerScaleType = PlayerScaleType.RESIZE_FIT_WIDTH;
        setEGLContextFactory(new GlContextFactory());
        setEGLConfigChooser(new GlConfigChooser(false));
        GPUPlayerRenderer gPUPlayerRenderer = new GPUPlayerRenderer(this);
        this.renderer = gPUPlayerRenderer;
        setRenderer(gPUPlayerRenderer);
    }

    public void setSize(Size size, Size size2) {
        this.srcSize = size;
        this.outSize = size2;
    }

    public GPUPlayerView setSimpleExoPlayer(SimpleExoPlayer simpleExoPlayer) {
        SimpleExoPlayer simpleExoPlayer2 = this.player;
        if (simpleExoPlayer2 != null) {
            this.player.stop();
            this.player.release();
            this.player = null;
        }
        this.player = simpleExoPlayer;
        simpleExoPlayer.addVideoListener(this);
        this.renderer.setSimpleExoPlayer(simpleExoPlayer);
        return this;
    }

    public void setGlFilter(GlFilter glFilter) {
        this.renderer.setGlFilter(glFilter);
    }

    public void setPlayerScaleType(PlayerScaleType playerScaleType) {
        this.playerScaleType = playerScaleType;
        requestLayout();
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = MeasureSpec.getSize(widthMeasureSpec);
        int height = MeasureSpec.getSize(heightMeasureSpec);

        if (videoAspect > 0) {
            if (playerScaleType == PlayerScaleType.RESIZE_FIT_WIDTH) {
                height = (int) (width / videoAspect);
            } else if (playerScaleType == PlayerScaleType.RESIZE_FIT_HEIGHT) {
                width = (int) (height * videoAspect);
            }
        }

        Log.d(TAG, "Measured Width: " + width + ", Height: " + height);
        setMeasuredDimension(width, height);
    }


    @Override
    public void onPause() {
        super.onPause();
        this.renderer.release();
    }

    @Override
    public void onVideoSizeChanged(int width, int height, int unappliedRotationDegrees, float pixelWidthHeightRatio) {
        Log.d(TAG, "Video Size Changed: " + width + "x" + height + ", Rotation: " + unappliedRotationDegrees);
        this.videoAspect = (width / (float) height) * pixelWidthHeightRatio;
        requestLayout();
    }

}
