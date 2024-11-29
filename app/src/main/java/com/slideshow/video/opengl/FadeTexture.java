package com.slideshow.video.opengl;

import com.slideshow.video.opengl.animations.VideoMaker_PreWedding_AnimationTime;
import com.slideshow.video.util.Utils;

public abstract class FadeTexture implements Texture {
    public static final int prewedding_DURATION = 180;
    protected final BasicTexture prewedding_mTexture;
    private final long prewedding_mStartTime;
    private final int prewedding_mWidth;
    private final int prewedding_mHeight;
    private final boolean prewedding_mIsOpaque;
    private boolean prewedding_mIsAnimating;

    public FadeTexture(BasicTexture texture) {
        prewedding_mTexture = texture;
        prewedding_mWidth = prewedding_mTexture.getWidth();
        prewedding_mHeight = prewedding_mTexture.getHeight();
        prewedding_mIsOpaque = prewedding_mTexture.isOpaque();
        prewedding_mStartTime = now();
        prewedding_mIsAnimating = true;
    }

    @Override
    public void draw(GLESCanvas canvas, int x, int y) {
        draw(canvas, x, y, prewedding_mWidth, prewedding_mHeight);
    }

    @Override
    public boolean isOpaque() {
        return prewedding_mIsOpaque;
    }

    @Override
    public int getWidth() {
        return prewedding_mWidth;
    }

    @Override
    public int getHeight() {
        return prewedding_mHeight;
    }

    public boolean isAnimating() {
        if (prewedding_mIsAnimating) {
            if (now() - prewedding_mStartTime >= prewedding_DURATION) {
                prewedding_mIsAnimating = false;
            }
        }
        return prewedding_mIsAnimating;
    }

    protected float prewedding_getRatio() {
        float r = (float) (now() - prewedding_mStartTime) / prewedding_DURATION;
        return Utils.clamp(1.0f - r, 0.0f, 1.0f);
    }

    private long now() {
        return VideoMaker_PreWedding_AnimationTime.get();
    }
}
