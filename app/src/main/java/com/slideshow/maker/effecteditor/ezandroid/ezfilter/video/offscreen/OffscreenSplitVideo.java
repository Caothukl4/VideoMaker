package com.slideshow.maker.effecteditor.ezandroid.ezfilter.video.offscreen;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.media.AudioFormat;
import android.media.MediaCodecInfo;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.os.Build;
import android.util.Log;

import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.GLRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.RenderPipeline;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.transcode.AudioTrackTranscoder;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.transcode.IVideoRender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.transcode.QueuedMuxer;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.transcode.VideoFBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.transcode.VideoTrackTranscoder;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.util.MediaUtil;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.split.SplitInput;

import java.io.IOException;
import java.util.List;


@TargetApi(Build.VERSION_CODES.JELLY_BEAN_MR2)
public class OffscreenSplitVideo {

    private RenderPipeline mPipeline;

    private MediaExtractor mExtractor;
    private MediaUtil.Track mTrack;
    private String mVideoPath;
    private VideoFBORender mOffscreenRender;

    private IVideoRenderListener mVideoRenderListener;

    private int mWidth;
    private int mHeight;

    public interface IVideoRenderListener {


        void onFrameDraw(long time);
    }

    private SplitInput mSplitInput;

    public OffscreenSplitVideo(String videoPath, SplitInput splitInput) {
        mVideoPath = videoPath;
        mSplitInput = splitInput;

        initRenderSize();
        initPipeline();
    }

    private void initRenderSize() {
        mExtractor = new MediaExtractor();
        try {
            mExtractor.setDataSource(mVideoPath);

            mTrack = MediaUtil.getFirstTrack(mExtractor);
            if (null == mTrack || null == mTrack.videoTrackFormat) {
                return;
            }
            int w = mTrack.videoTrackFormat.getInteger(MediaFormat.KEY_WIDTH);
            int h = mTrack.videoTrackFormat.getInteger(MediaFormat.KEY_HEIGHT);


            int degrees = 0;
            if (mTrack.videoTrackFormat.containsKey(MediaUtil.KEY_ROTATION)) {
                degrees = mTrack.videoTrackFormat.getInteger(MediaUtil.KEY_ROTATION);
            } else {
                MediaMetadataRetriever retriever = new MediaMetadataRetriever();
                try {
                    retriever.setDataSource(mVideoPath);
                    String rotation = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION);
                    degrees = Integer.parseInt(rotation);
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                } catch (RuntimeException e) {
                    e.printStackTrace();
                } finally {
                      try {
            retriever.release();
        } catch (IOException e) {
            Log.e("TAG", "getVideoResolution: " + e);
        }
                }
            }
            if (degrees == 90 || degrees == 270) {

                w = w ^ h;
                h = w ^ h;
                w = w ^ h;
            }

            mWidth = w;
            mHeight = h;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initPipeline() {
        mOffscreenRender = new VideoFBORender();
        mOffscreenRender.setRenderSize(mWidth, mHeight);
        mSplitInput.setRootRender(mOffscreenRender);
        mPipeline = new RenderPipeline();
        mPipeline.onSurfaceCreated(null, null);
        mPipeline.setStartPointRender(mSplitInput);
        mPipeline.addEndPointRender(new GLRender());
    }

    public void setVideoRenderListener(IVideoRenderListener videoRenderListener) {
        mVideoRenderListener = videoRenderListener;
    }

    public void addFilterRender(FBORender filterRender) {
        mPipeline.addFilterRender(filterRender);
    }

    public void removeFilterRender(FBORender filterRender) {
        mPipeline.removeFilterRender(filterRender);
    }

    public List<FBORender> getFilterRenders() {
        return mPipeline.getFilterRenders();
    }

    public int getWidth() {
        return mWidth;
    }

    public int getHeight() {
        return mHeight;
    }

    private int getInteger(String name, int defaultValue) {
        try {
            return mTrack.audioTrackFormat.getInteger(name);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private VideoTrackTranscoder initVideoTrack(MediaFormat videoFormat, QueuedMuxer queuedMuxer) {
        return new VideoTrackTranscoder(mExtractor, mTrack.videoTrackIndex,
                videoFormat, queuedMuxer, new IVideoRender() {
            @Override
            public void drawFrame(long time) {
                if (mVideoRenderListener != null) {
                    mVideoRenderListener.onFrameDraw(time);
                }
                mSplitInput.onDrawFrame();

            }

            @Override
            public SurfaceTexture getSurfaceTexture() {
                return mOffscreenRender.getSurfaceTexture();
            }
        });
    }

    private AudioTrackTranscoder initAudioTrack(MediaFormat audioFormat, QueuedMuxer queuedMuxer) {
        return new AudioTrackTranscoder(mExtractor, mTrack.audioTrackIndex,
                audioFormat, queuedMuxer);
    }

    public void save(String output) throws IOException {
        save(output, mWidth, mHeight);
    }

    public void save(String output, int width, int height) throws IOException {
        if (null == mTrack || null == mTrack.videoTrackFormat) {
            return;
        }
        mPipeline.onSurfaceChanged(null, width, height);
        mPipeline.startRender();


        MediaFormat videoFormat = MediaUtil.createVideoFormat(width, height,
                MediaUtil.getMetadata(mVideoPath).bitrate, MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface);


        MediaMuxer muxer = new MediaMuxer(output, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4);
        QueuedMuxer queuedMuxer = new QueuedMuxer(muxer);

        if (null != mTrack.audioTrackFormat) {
            int sampleRate = getInteger(MediaFormat.KEY_SAMPLE_RATE, 44100);
            int channelMask = getInteger(MediaFormat.KEY_CHANNEL_MASK, AudioFormat.CHANNEL_IN_STEREO);
            int channelCount = getInteger(MediaFormat.KEY_CHANNEL_COUNT, 2);


            MediaFormat audioFormat = MediaUtil.createAudioFormat(sampleRate, channelMask, channelCount);


            queuedMuxer.setTrackCount(QueuedMuxer.TRACK_VIDEO & QueuedMuxer.TRACK_AUDIO);
            VideoTrackTranscoder videoTrack = initVideoTrack(videoFormat, queuedMuxer);
            AudioTrackTranscoder audioTrack = initAudioTrack(audioFormat, queuedMuxer);

            videoTrack.setup();
            audioTrack.setup();

            while (!videoTrack.isFinished() || !audioTrack.isFinished()) {
                boolean stepped = videoTrack.stepPipeline() || audioTrack.stepPipeline();
                if (!stepped) {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {

                    }
                }
            }

            mPipeline.onSurfaceDestroyed();
            videoTrack.release();
            audioTrack.release();
        } else {

            queuedMuxer.setTrackCount(QueuedMuxer.TRACK_VIDEO);
            VideoTrackTranscoder videoTrack = initVideoTrack(videoFormat, queuedMuxer);

            videoTrack.setup();

            while (!videoTrack.isFinished()) {
                boolean stepped = videoTrack.stepPipeline();
                if (!stepped) {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {

                    }
                }
            }

            mPipeline.onSurfaceDestroyed();
            videoTrack.release();
        }

        muxer.stop();
        muxer.release();

        mExtractor.release();
    }
}
