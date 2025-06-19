package com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.sticker;

import android.content.Context;
import android.opengl.GLES20;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FilterRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.cache.IBitmapCache;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.sticker.model.Component;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.sticker.model.ScreenAnchor;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.sticker.model.Sticker;

import java.util.ArrayList;
import java.util.List;



public class StickerRender extends FilterRender {

    protected Context mContext;


    protected Sticker mSticker;


    protected ScreenAnchor mScreenAnchor;


    protected List<ComponentRender> mComponentRenders = new ArrayList<>();

    public StickerRender(Context context) {
        mContext = context;
    }

    public Sticker getSticker() {
        return mSticker;
    }


    public void setSticker(Sticker sticker) {
        mSticker = sticker;

        mComponentRenders.clear();
        for (Component component : mSticker.components) {
            ComponentRender componentRender = new ComponentRender(mContext, component);
            componentRender.setBitmapCache(mBitmapCache);
            mComponentRenders.add(componentRender);
        }
    }


    public void setScreenAnchor(ScreenAnchor screenAnchor) {
        mScreenAnchor = screenAnchor;
    }

    @Override
    public void destroy() {
        super.destroy();

        for (ComponentRender componentRender : mComponentRenders) {
            componentRender.destroy();
        }
    }

    @Override
    public void setBitmapCache(IBitmapCache bitmapCache) {
        super.setBitmapCache(bitmapCache);

        for (ComponentRender componentRender : mComponentRenders) {
            componentRender.setBitmapCache(bitmapCache);
        }
    }

    @Override
    protected void onRenderSizeChanged() {
        super.onRenderSizeChanged();
        if (mScreenAnchor != null) {
            mScreenAnchor.width = mWidth;
            mScreenAnchor.height = mHeight;
        }
    }

    @Override
    protected void onDraw() {
        super.onDraw();


        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE_MINUS_SRC_ALPHA);

        for (ComponentRender componentRender : mComponentRenders) {
            componentRender.setScreenAnchor(mScreenAnchor);
            componentRender.updateRenderVertices(getWidth(), getHeight());
            componentRender.onDraw(mTextureHandle, mPositionHandle, mTextureCoordHandle, mTextureVertices[2]);
        }

        GLES20.glDisable(GLES20.GL_BLEND);
    }
}
