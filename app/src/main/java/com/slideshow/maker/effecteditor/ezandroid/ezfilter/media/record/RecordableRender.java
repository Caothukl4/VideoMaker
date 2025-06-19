package com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.record;


import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.FBORender;
import com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.GLRender;

public class RecordableRender extends FBORender implements ISupportRecord {

    private MediaVideoEncoder mVideoEncoder;
    private MediaMuxerWrapper mMuxerWrapper;

    private boolean mRecordVideo;
    private boolean mRecordAudio;

    private String mOutputPath;

    private IRecordListener mRecordListener;

    private IAudioExtraEncoder mAudioExtraEncoder;

    private int mRecordWidth;
    private int mRecordHeight;

    private final MediaEncoder.MediaEncoderListener mMediaEncoderListener =
            new MediaEncoder.MediaEncoderListener() {
                @Override
                public void onPrepared(final MediaEncoder encoder) {
                    if (encoder instanceof MediaVideoEncoder) {
                        setVideoEncoder((MediaVideoEncoder) encoder);
                    }
                }

                @Override
                public void onStopped(final MediaEncoder encoder) {
                    if (encoder instanceof MediaVideoEncoder) {
                        setVideoEncoder(null);
                    }
                }

                @Override
                public void onInterrupted(MediaEncoder encoder) {
                    stopRecording();
                }
            };

    public RecordableRender(String outputPath, boolean recordVideo, boolean recordAudio) {
        mOutputPath = outputPath;

        mRecordVideo = recordVideo;
        mRecordAudio = recordAudio;
    }

    @Override
    public void onTextureAcceptable(int texture, GLRender source) {
        super.onTextureAcceptable(texture, source);
        try {
            if (mVideoEncoder != null) {
                int oldTexture = mVideoEncoder.getInputTextureId();
                if (texture != oldTexture) {
                    mVideoEncoder.setInputTextureId(texture);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void setRecordListener(IRecordListener listener) {
        mRecordListener = listener;
    }


    public void setAudioExtraEncoder(IAudioExtraEncoder encoder) {
        mAudioExtraEncoder = encoder;
    }


    public void setVideoEncoder(final MediaVideoEncoder encoder) {
        mVideoEncoder = encoder;
    }


    @Override
    public void setRecordOutputPath(String outputPath) {
        mOutputPath = outputPath;
    }


    @Override
    public void enableRecordAudio(boolean enable) {
        mRecordAudio = enable;
    }


    @Override
    public void enableRecordVideo(boolean enable) {
        mRecordVideo = enable;
    }


    @Override
    public void setRecordSize(int width, int height) {
        mRecordWidth = width;
        mRecordHeight = height;
    }


    public boolean isRecording() {
        return mMuxerWrapper != null && mMuxerWrapper.isStarted();
    }


    public boolean startRecording() {
        try {
            mMuxerWrapper = new MediaMuxerWrapper(mOutputPath);
            if (mRecordVideo) {
                new MediaVideoEncoder(mMuxerWrapper, mMediaEncoderListener,
                        mRecordWidth <= 0 ? getWidth() : mRecordWidth, mRecordHeight <= 0 ? getHeight() : mRecordHeight);
            }
            if (mRecordAudio) {
                MediaAudioEncoder audioEncoder = new MediaAudioEncoder(mMuxerWrapper, mMediaEncoderListener);
                audioEncoder.setAudioExtraEncoder(mAudioExtraEncoder);
            }
            mMuxerWrapper.setRecordListener(mRecordListener);
            mMuxerWrapper.prepare();
            return mMuxerWrapper.startRecording();
        } catch (final Exception e) {
            e.printStackTrace();
        }
        return false;
    }


    public void stopRecording() {
        if (mMuxerWrapper != null) {
            mMuxerWrapper.stopRecording();

        }
    }

    @Override
    protected void drawFrame() {
        super.drawFrame();
        try {
            if (mVideoEncoder != null) {
                mVideoEncoder.frameAvailableSoon();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
