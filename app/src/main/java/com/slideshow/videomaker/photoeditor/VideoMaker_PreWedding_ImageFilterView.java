package com.slideshow.videomaker.photoeditor;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.effect.Effect;
import android.media.effect.EffectContext;
import android.media.effect.EffectFactory;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.GLUtils;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;

import java.util.Map;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

class VideoMaker_PreWedding_ImageFilterView extends GLSurfaceView implements GLSurfaceView.Renderer {
    private static final String TAG = "ImageFilterView";
    private boolean prewedding_isSaveImage = false;
    private VideoMaker_PreWedding_PhotoFilter prewedding_mCurrentEffect;
    private VideoMaker_PreWedding_CustomEffect prewedding_mCustomEffect;
    private Effect prewedding_mEffect;
    private EffectContext prewedding_mEffectContext;
    private int prewedding_mImageHeight;
    private int prewedding_mImageWidth;
    private boolean prewedding_mInitialized = false;

    public VideoMaker_PreWedding_OnSaveBitmap prewedding_mOnSaveBitmap;
    private Bitmap prewedding_mSourceBitmap;
    private final VideoMaker_PreWedding_TextureRenderer prewedding_mTexRenderer = new VideoMaker_PreWedding_TextureRenderer();
    private final int[] prewedding_mTextures = new int[2];

    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
    }

    public VideoMaker_PreWedding_ImageFilterView(Context context) {
        super(context);
        init();
    }

    public VideoMaker_PreWedding_ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    private void init() {
        setEGLContextClientVersion(2);
        setRenderer(this);
        setRenderMode(0);
        setFilterEffect(VideoMaker_PreWedding_PhotoFilter.NONE);
    }


    public void setSourceBitmap(Bitmap bitmap) {
        this.prewedding_mSourceBitmap = bitmap;
        this.prewedding_mInitialized = false;
    }

    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        VideoMaker_PreWedding_TextureRenderer textureRenderer = this.prewedding_mTexRenderer;
        if (textureRenderer != null) {
            textureRenderer.prewedding_updateViewSize(i, i2);
        }
    }

    public void onDrawFrame(GL10 gl10) {
        if (!this.prewedding_mInitialized) {
            this.prewedding_mEffectContext = EffectContext.createWithCurrentGlContext();
            this.prewedding_mTexRenderer.prewedding_init();
            loadTextures();
            this.prewedding_mInitialized = true;
        }
        if (!(this.prewedding_mCurrentEffect == VideoMaker_PreWedding_PhotoFilter.NONE && this.prewedding_mCustomEffect == null)) {
            initEffect();
            applyEffect();
        }
        renderResult();
        if (this.prewedding_isSaveImage) {
            final Bitmap createBitmapFromGLSurface = VideoMaker_PreWedding_BitmapUtil.createBitmapFromGLSurface(this, gl10);
            Log.e(TAG, "onDrawFrame: " + createBitmapFromGLSurface);
            this.prewedding_isSaveImage = false;
            if (this.prewedding_mOnSaveBitmap != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    public void run() {
                        VideoMaker_PreWedding_ImageFilterView.this.prewedding_mOnSaveBitmap.onBitmapReady(createBitmapFromGLSurface);
                    }
                });
            }
        }
    }


    public void setFilterEffect(VideoMaker_PreWedding_PhotoFilter photoFilter) {
        this.prewedding_mCurrentEffect = photoFilter;
        this.prewedding_mCustomEffect = null;
        requestRender();
    }


    public void setFilterEffect(VideoMaker_PreWedding_CustomEffect customEffect) {
        this.prewedding_mCustomEffect = customEffect;
        requestRender();
    }


    public void saveBitmap(VideoMaker_PreWedding_OnSaveBitmap onSaveBitmap) {
        this.prewedding_mOnSaveBitmap = onSaveBitmap;
        this.prewedding_isSaveImage = true;
        requestRender();
    }

    private void loadTextures() {
        GLES20.glGenTextures(2, this.prewedding_mTextures, 0);
        Bitmap bitmap = this.prewedding_mSourceBitmap;
        if (bitmap != null) {
            this.prewedding_mImageWidth = bitmap.getWidth();
            int height = this.prewedding_mSourceBitmap.getHeight();
            this.prewedding_mImageHeight = height;
            this.prewedding_mTexRenderer.prewedding_updateTextureSize(this.prewedding_mImageWidth, height);
            GLES20.glBindTexture(3553, this.prewedding_mTextures[0]);
            GLUtils.texImage2D(3553, 0, this.prewedding_mSourceBitmap, 0);
            VideoMaker_PreWedding_GLToolbox.initTexParams();
        }
    }

    private void initEffect() {
        EffectFactory factory = this.prewedding_mEffectContext.getFactory();
        Effect effect = this.prewedding_mEffect;
        if (effect != null) {
            effect.release();
        }
        VideoMaker_PreWedding_CustomEffect customEffect = this.prewedding_mCustomEffect;
        if (customEffect != null) {
            this.prewedding_mEffect = factory.createEffect(customEffect.getEffectName());
            for (Map.Entry next : this.prewedding_mCustomEffect.getParameters().entrySet()) {
                this.prewedding_mEffect.setParameter((String) next.getKey(), next.getValue());
            }
            return;
        }
        switch (prewedding_mCurrentEffect) {
            case AUTO_FIX:
                Effect createEffect = factory.createEffect("android.media.effect.effects.AutoFixEffect");
                this.prewedding_mEffect = createEffect;
                createEffect.setParameter("scale", Float.valueOf(0.5f));
                return;
            case BLACK_WHITE:
                Effect createEffect2 = factory.createEffect("android.media.effect.effects.BlackWhiteEffect");
                this.prewedding_mEffect = createEffect2;
                createEffect2.setParameter("black", Float.valueOf(0.1f));
                this.prewedding_mEffect.setParameter("white", Float.valueOf(0.7f));
                return;
            case BRIGHTNESS:
                Effect createEffect3 = factory.createEffect("android.media.effect.effects.BrightnessEffect");
                this.prewedding_mEffect = createEffect3;
                createEffect3.setParameter("brightness", Float.valueOf(2.0f));
                return;
            case CONTRAST:
                Effect createEffect4 = factory.createEffect("android.media.effect.effects.ContrastEffect");
                this.prewedding_mEffect = createEffect4;
                createEffect4.setParameter("contrast", Float.valueOf(1.4f));
                return;
            case CROSS_PROCESS:
                this.prewedding_mEffect = factory.createEffect("android.media.effect.effects.CrossProcessEffect");
                return;
            case DOCUMENTARY:
                this.prewedding_mEffect = factory.createEffect("android.media.effect.effects.DocumentaryEffect");
                return;
            case DUE_TONE:
                Effect createEffect5 = factory.createEffect("android.media.effect.effects.DuotoneEffect");
                this.prewedding_mEffect = createEffect5;
                createEffect5.setParameter("first_color", -256);
                this.prewedding_mEffect.setParameter("second_color", -12303292);
                return;
            case FILL_LIGHT:
                Effect createEffect6 = factory.createEffect("android.media.effect.effects.FillLightEffect");
                this.prewedding_mEffect = createEffect6;
                createEffect6.setParameter("strength", Float.valueOf(0.8f));
                return;
            case FISH_EYE:
                Effect createEffect7 = factory.createEffect("android.media.effect.effects.FisheyeEffect");
                this.prewedding_mEffect = createEffect7;
                createEffect7.setParameter("scale", Float.valueOf(0.5f));
                return;
            case FLIP_HORIZONTAL:
                Effect createEffect8 = factory.createEffect("android.media.effect.effects.FlipEffect");
                this.prewedding_mEffect = createEffect8;
                createEffect8.setParameter("horizontal", true);
                return;
            case FLIP_VERTICAL:
                Effect createEffect9 = factory.createEffect("android.media.effect.effects.FlipEffect");
                this.prewedding_mEffect = createEffect9;
                createEffect9.setParameter("vertical", true);
                return;
            case GRAIN:
                Effect createEffect10 = factory.createEffect("android.media.effect.effects.GrainEffect");
                this.prewedding_mEffect = createEffect10;
                createEffect10.setParameter("strength", Float.valueOf(1.0f));
                return;
            case GRAY_SCALE:
                this.prewedding_mEffect = factory.createEffect("android.media.effect.effects.GrayscaleEffect");
                return;
            case LOMISH:
                this.prewedding_mEffect = factory.createEffect("android.media.effect.effects.LomoishEffect");
                return;
            case NEGATIVE:
                this.prewedding_mEffect = factory.createEffect("android.media.effect.effects.NegativeEffect");
                return;
            case POSTERIZE:
                this.prewedding_mEffect = factory.createEffect("android.media.effect.effects.PosterizeEffect");
                return;
            case ROTATE:
                Effect createEffect11 = factory.createEffect("android.media.effect.effects.RotateEffect");
                this.prewedding_mEffect = createEffect11;
                createEffect11.setParameter("angle", 180);
                return;
            case SATURATE:
                Effect createEffect12 = factory.createEffect("android.media.effect.effects.SaturateEffect");
                this.prewedding_mEffect = createEffect12;
                createEffect12.setParameter("scale", Float.valueOf(0.5f));
                return;
            case SEPIA:
                this.prewedding_mEffect = factory.createEffect("android.media.effect.effects.SepiaEffect");
                return;
            case SHARPEN:
                this.prewedding_mEffect = factory.createEffect("android.media.effect.effects.SharpenEffect");
                return;
            case TEMPERATURE:
                Effect createEffect13 = factory.createEffect("android.media.effect.effects.ColorTemperatureEffect");
                this.prewedding_mEffect = createEffect13;
                createEffect13.setParameter("scale", Float.valueOf(0.9f));
                return;
            case TINT:
                Effect createEffect14 = factory.createEffect("android.media.effect.effects.TintEffect");
                this.prewedding_mEffect = createEffect14;
                createEffect14.setParameter("tint", -65281);
                return;
            case VIGNETTE:
                Effect createEffect15 = factory.createEffect("android.media.effect.effects.VignetteEffect");
                this.prewedding_mEffect = createEffect15;
                createEffect15.setParameter("scale", Float.valueOf(0.5f));
                return;
            default:
        }
    }



    private void applyEffect() {
        Effect effect = this.prewedding_mEffect;
        int[] iArr = this.prewedding_mTextures;
        effect.apply(iArr[0], this.prewedding_mImageWidth, this.prewedding_mImageHeight, iArr[1]);
    }

    private void renderResult() {
        if (this.prewedding_mCurrentEffect == VideoMaker_PreWedding_PhotoFilter.NONE && this.prewedding_mCustomEffect == null) {
            this.prewedding_mTexRenderer.prewedding_renderTexture(this.prewedding_mTextures[0]);
        } else {
            this.prewedding_mTexRenderer.prewedding_renderTexture(this.prewedding_mTextures[1]);
        }
    }
}
