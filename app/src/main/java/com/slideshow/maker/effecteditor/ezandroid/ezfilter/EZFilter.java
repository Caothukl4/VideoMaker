package com.slideshow.maker.effecteditor.ezandroid.ezfilter;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.hardware.camera2.CameraDevice;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.camera.Camera2Builder;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.camera.CameraBuilder;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FilterRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.GLRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.RenderPipeline;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.cache.IBitmapCache;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.cache.LruBitmapCache;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.environment.IFitView;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.extra.IAdjustable;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.image.BitmapBuilder;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.record.RecordableRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.multi.MultiBuilder;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.multi.MultiInput;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.split.SplitBuilder;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.split.SplitInput;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.video.VideoBuilder;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.view.ViewBuilder;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.view.glview.IGLView;

import java.util.ArrayList;
import java.util.List;



public class EZFilter {

    private EZFilter() {
    }


    private static IBitmapCache sBitmapCache = new LruBitmapCache((int) (Runtime.getRuntime().maxMemory() / 4));


    public static void setBitmapCache(IBitmapCache bitmapCache) {
        sBitmapCache = bitmapCache;
    }


    public static IBitmapCache getBitmapCache() {
        return sBitmapCache;
    }


    public static BitmapBuilder input(Bitmap bitmap) {
        return new BitmapBuilder(bitmap);
    }


    public static VideoBuilder input(Uri uri) {
        return new VideoBuilder(uri);
    }


    public static CameraBuilder input(Camera camera, Camera.Size size) {
        return new CameraBuilder(camera, size);
    }


    public static Camera2Builder input(CameraDevice camera2, Size size) {
        return new Camera2Builder(camera2, size);
    }


    public static ViewBuilder input(IGLView view) {
        return new ViewBuilder(view);
    }


    public static MultiBuilder input(List<Builder> builders, MultiInput multiInput) {
        return new MultiBuilder(builders, multiInput);
    }


    public static SplitBuilder input(Builder builder, SplitInput splitInput) {
        return new SplitBuilder(builder, splitInput);
    }


    public abstract static class Builder {

        protected List<FilterRender> mFilterRenders = new ArrayList<>();

        protected boolean mEnableRecordVideo;
        protected boolean mEnableRecordAudio;

        protected String mOutputPath;

        protected Handler mMainHandler = new Handler(Looper.getMainLooper());

        protected Builder() {
        }


        public abstract FBORender getStartPointRender(IFitView view);


        public abstract float getAspectRatio(IFitView view);


        protected Builder addFilter(FilterRender filterRender) {
            if (filterRender != null && !mFilterRenders.contains(filterRender)) {
                filterRender.setBitmapCache(sBitmapCache);
                mFilterRenders.add(filterRender);
            }
            return this;
        }


        protected <T extends FilterRender & IAdjustable> Builder addFilter(T filterRender, float progress) {
            if (filterRender != null && !mFilterRenders.contains(filterRender)) {
                filterRender.setBitmapCache(sBitmapCache);

                filterRender.adjust(progress);
                mFilterRenders.add(filterRender);
            }
            return this;
        }


        protected Builder enableRecord(String outputPath, boolean recordVideo, boolean recordAudio) {
            mOutputPath = outputPath;

            mEnableRecordVideo = recordVideo;
            mEnableRecordAudio = recordAudio;
            return this;
        }


        public RenderPipeline into(IFitView view, boolean clean) {
            RenderPipeline pipeline = view.getRenderPipeline();
            if (pipeline != null && clean) {
                pipeline.clean();
            }

            view.initRenderPipeline(getStartPointRender(view));

            pipeline = view.getRenderPipeline();

            float aspectRatio = getAspectRatio(view);
            boolean change = view.setAspectRatio(aspectRatio, 0, 0);
            view.requestRender();

            if (pipeline != null) {
                pipeline.clearEndPointRenders();


                pipeline.addEndPointRender(new GLRender());


                if (mEnableRecordVideo || mEnableRecordAudio) {
                    pipeline.addEndPointRender(new RecordableRender(mOutputPath,
                            mEnableRecordVideo, mEnableRecordAudio));
                }

                for (FilterRender filterRender : mFilterRenders) {
                    pipeline.addFilterRender(filterRender);
                }
                pipeline.startRender();
            }

            if (change) {

                mMainHandler.post(view::requestLayout);
            }
            return pipeline;
        }


        public RenderPipeline into(IFitView view) {
            return into(view, true);
        }
    }
}
