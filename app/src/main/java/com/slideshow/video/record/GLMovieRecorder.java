package com.slideshow.video.record;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;

import com.slideshow.video.PhotoMovie;
import com.slideshow.video.render.GLSurfaceMovieRenderer;
import com.slideshow.video.segment.MovieSegment;
import com.slideshow.video.util._MLog;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;


@TargetApi(Build.VERSION_CODES.JELLY_BEAN_MR2)
public class GLMovieRecorder {
    private static final String TAG = "GLMovieRecorder";

    private final Context prewedding_mContext;
    private GLSurfaceMovieRenderer prewedding_mGLSurfaceMovieRenderer;
    private boolean prewedding_mInited;
    private final HandlerThread prewedding_mRecordThread = new HandlerThread("GLMovieRecorder");
    private String prewedding_mAudioPath;
    private CyclicBarrier prewedding_mCyclicBarrier;
    private Exception prewedding_mAudioRecordException;

    public GLMovieRecorder(Context context) {
        prewedding_mContext = context.getApplicationContext();
        prewedding_mRecordThread.start();
    }

    public void setDataSource(GLSurfaceMovieRenderer glSurfaceMovieRenderer) {
        prewedding_mGLSurfaceMovieRenderer = glSurfaceMovieRenderer;
    }

    public void setMusic(String audioPath) {
        prewedding_mAudioPath = audioPath;
    }

    public void configOutput(int width, int height, int bitRate, int frameRate, int iFrameInterval, String outputPath) {
        prewedding_mWidth = width;
        prewedding_mHeight = height;
        prewedding_mBitRate = 10000000;
        prewedding_mFrameRate = frameRate;
        prewedding_mIFrameInterval = iFrameInterval;
        prewedding_mInited = true;
        prewedding_mOutputPath = outputPath;
    }

    public void prewedding_startRecord(final OnRecordListener listener) {
        if (!prewedding_mInited) {
            return;
        }
        if (prewedding_mGLSurfaceMovieRenderer == null) {
            return;
        }
        final Handler handler = new Handler(prewedding_mRecordThread.getLooper());
        PhotoMovie photoMovie = prewedding_mGLSurfaceMovieRenderer.getPhotoMovie();
        final MovieSegment firstSegment = (MovieSegment) photoMovie.prewedding_getMovieSegments().get(0);
        firstSegment.setOnSegmentPrepareListener(new MovieSegment.OnSegmentPrepareListener() {
            @Override
            public void onSegmentPrepared(boolean success) {
                firstSegment.setOnSegmentPrepareListener(null);
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        boolean success = false;
                        try {
                            prewedding_startRecordImpl(listener);
                            success = true;
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        if (listener != null) {
                             boolean finalSuccess = success;
                            new Handler(Looper.getMainLooper()).post(new Runnable() {
                                @Override
                                public void run() {
                                    listener.onRecordFinish(finalSuccess);
                                }
                            });
                        }
                    }
                });
            }
        });
        firstSegment.prepare();
    }

    private boolean isDestroy;

    public void prewedding_startRecordImpl(final OnRecordListener listener) throws IOException {
        prewedding_prepareEncoder();
        prewedding_mInputSurface.prewedding_makeCurrent();

        prewedding_mGLSurfaceMovieRenderer.prewedding_setRenderToRecorder(true);
        if (prewedding_mGLSurfaceMovieRenderer.getMovieFilter() != null) {
            prewedding_mGLSurfaceMovieRenderer.getMovieFilter().release();
        }
        prewedding_mGLSurfaceMovieRenderer.prewedding_prepare();
        prewedding_mGLSurfaceMovieRenderer.prewedding_setViewport(prewedding_mWidth, prewedding_mHeight);

        PhotoMovie photoMovie = prewedding_mGLSurfaceMovieRenderer.getPhotoMovie();

        AudioRecordThread audioRecordThread = null;
        if (!TextUtils.isEmpty(prewedding_mAudioPath)) {
            prewedding_mCyclicBarrier = new CyclicBarrier(2);
            audioRecordThread = new AudioRecordThread(prewedding_mContext, prewedding_mAudioPath, prewedding_mMuxer, prewedding_mCyclicBarrier, photoMovie.prewedding_getDuration());
            audioRecordThread.start();
        } else {
            prewedding_mCyclicBarrier = new CyclicBarrier(1);
        }
        int duration;
        int elapsedTime = 0;
        int frameCount = 0;
        int frameTime = (int) (1000f / prewedding_mFrameRate);
        int totalDuration = photoMovie.prewedding_getDuration();
        try {
            while (true) {
                if (isDestroy) {
                    assert audioRecordThread != null;
                    audioRecordThread.onDestroy(isDestroy);
                    break;
                }
                long s = System.currentTimeMillis();

                drainEncoder(false);
                long s1 = System.currentTimeMillis();
                if (prewedding_mGLSurfaceMovieRenderer == null) break;
                prewedding_mGLSurfaceMovieRenderer.drawFrame(elapsedTime);
                long e1 = System.currentTimeMillis();

                if (prewedding_mInputSurface == null) break;
                prewedding_mInputSurface.prewedding_setPresentationTime(computePresentationTimeNsec(frameCount));//这句注释了照样跑，？
                prewedding_mInputSurface.prewedding_swapBuffers();
                long e = System.currentTimeMillis();

                _MLog.i(TAG, "com.prewedding.video.record frame " + frameCount);
                _MLog.i(TAG, "com.prewedding.video.record 耗时 " + (e - s) + "ms" + " 绘制耗时:" + (e1 - s1) + "ms");
                frameCount++;
                elapsedTime += frameTime;

                duration = photoMovie.prewedding_getDuration();
                if (listener != null) {
                    listener.onRecordProgress(elapsedTime, totalDuration);
                }
                if (elapsedTime > duration) {
                    break;
                }
            }
            drainEncoder(true);
        } catch (Exception e) {
            e.printStackTrace();
            _MLog.e(TAG, "Encode Error", e);
        } finally {
            if (prewedding_mGLSurfaceMovieRenderer != null) {
                prewedding_mGLSurfaceMovieRenderer.prewedding_releaseInGLThread();
                releaseEncoder();
                prewedding_mGLSurfaceMovieRenderer.prewedding_setRenderToRecorder(false);
                if (audioRecordThread != null) {
                    try {
                        audioRecordThread.join();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                prewedding_mAudioRecordException = audioRecordThread == null ? null : audioRecordThread.getException();
            }
        }
    }

    public Exception getAudioRecordException() {
        return prewedding_mAudioRecordException;
    }

    private static final boolean VERBOSE = true;


    private static final String MIME_TYPE = "video/avc";


    private int prewedding_mWidth = -1;
    private int prewedding_mHeight = -1;

    private int prewedding_mBitRate = -1;

    private int prewedding_mFrameRate = 30;
    private int prewedding_mIFrameInterval = 10;


    private MediaCodec prewedding_mEncoder;
    private CodecInputSurface prewedding_mInputSurface;
    private MediaMuxer prewedding_mMuxer;
    private int prewedding_mTrackIndex;
    private boolean prewedding_mMuxerStarted;
    private MediaCodec.BufferInfo prewedding_mBufferInfo;

    private String prewedding_mOutputPath;

    private int getEven(int n) {
        return n % 2 == 0 ? n : n + 1;
    }


    private void prewedding_prepareEncoder() throws IOException {
        prewedding_mBufferInfo = new MediaCodec.BufferInfo();
        prewedding_mEncoder = MediaCodec.createEncoderByType(MIME_TYPE);
        _MLog.i(TAG, "encoder name:" + prewedding_mEncoder.getName());

        if (prewedding_mEncoder.getName().equals("OMX.MTK.VIDEO.ENCODER.AVC")) {
            if (prewedding_mWidth > prewedding_mHeight && prewedding_mWidth > 1920) {
                prewedding_mHeight = (int) (prewedding_mHeight / (prewedding_mWidth / 1920f));
                prewedding_mWidth = 1920;
                _MLog.e(TAG, "The encoder limited max size,set size to " + prewedding_mWidth + " X " + prewedding_mHeight);
            } else if (prewedding_mHeight > prewedding_mWidth && prewedding_mHeight > 1920) {
                prewedding_mWidth = (int) (prewedding_mWidth / (prewedding_mHeight / 1920f));
                prewedding_mHeight = 1920;
                _MLog.e(TAG, "The encoder limited max size,set size to " + prewedding_mWidth + " X " + prewedding_mHeight);
            }
        }
        MediaFormat format = MediaFormat.createVideoFormat(MIME_TYPE, getEven(prewedding_mWidth), getEven(prewedding_mHeight));

        format.setInteger(MediaFormat.KEY_COLOR_FORMAT, MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface);
        format.setInteger(MediaFormat.KEY_BIT_RATE, prewedding_mBitRate);
        format.setInteger(MediaFormat.KEY_FRAME_RATE, prewedding_mFrameRate);
//        format.setInteger(MediaFormat.KEY_QUALITY, 100);
        format.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, prewedding_mIFrameInterval);
        if (VERBOSE) {
            Log.d(TAG, "format: " + format);
        }


        prewedding_mEncoder.configure(format, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
        prewedding_mInputSurface = new CodecInputSurface(prewedding_mEncoder.createInputSurface());
        prewedding_mEncoder.start();


        String outputPath = prewedding_mOutputPath;
        Log.d(TAG, "output file is " + outputPath);


        try {
            prewedding_mMuxer = new MediaMuxer(outputPath, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4);
        } catch (IOException ioe) {
            throw new RuntimeException("MediaMuxer creation failed", ioe);
        }

        prewedding_mTrackIndex = -1;
        prewedding_mMuxerStarted = false;
    }


    public void releaseEncoder() {
        if (VERBOSE) {
            Log.d(TAG, "releasing encoder objects");
        }

        isDestroy = true;

        if (prewedding_mEncoder != null) {
            try {
                prewedding_mEncoder.stop();
            } catch (IllegalStateException e) {
                Log.w(TAG, "MediaCodec stop failed: " + e.getMessage());
            } catch (Exception e) {
                Log.w(TAG, "Unexpected error while stopping encoder: " + e.getMessage());
            }

            try {
                prewedding_mEncoder.release();
            } catch (Exception e) {
                Log.w(TAG, "MediaCodec release failed: " + e.getMessage());
            }

            prewedding_mEncoder = null;
        }

        if (prewedding_mInputSurface != null) {
            try {
                prewedding_mInputSurface.prewedding_release();
            } catch (Exception e) {
                Log.w(TAG, "InputSurface release failed: " + e.getMessage());
            }
            prewedding_mInputSurface = null;
        }

        if (prewedding_mMuxer != null) {
            try {
                prewedding_mCyclicBarrier.await();
            } catch (InterruptedException | BrokenBarrierException e) {
                Log.w(TAG, "CyclicBarrier await failed: " + e.getMessage());
            }

            try {
                prewedding_mMuxer.stop();
            } catch (IllegalStateException e) {
                Log.w(TAG, "Muxer stop failed: " + e.getMessage());
            }

            try {
                prewedding_mMuxer.release();
            } catch (Exception e) {
                Log.w(TAG, "Muxer release failed: " + e.getMessage());
            }

            prewedding_mMuxer = null;
        }
    }


    private void drainEncoder(boolean endOfStream) {
        if (Build.VERSION.SDK_INT < 21) {
            drainEncoderImpl(endOfStream);
        } else {
            drainEncoderApi21(endOfStream);
        }
    }


    private void drainEncoderImpl(boolean endOfStream) {
        final int TIMEOUT_USEC = 10000;
        if (VERBOSE) {
            Log.d(TAG, "drainEncoder(" + endOfStream + ")");
        }

        if (endOfStream) {
            if (VERBOSE) {
                Log.d(TAG, "sending EOS to encoder");
            }
            prewedding_mEncoder.signalEndOfInputStream();
        }

        ByteBuffer[] encoderOutputBuffers = prewedding_mEncoder.getOutputBuffers();
        while (true) {
            if (isDestroy) {
                break;
            }
            int encoderStatus = prewedding_mEncoder.dequeueOutputBuffer(prewedding_mBufferInfo, TIMEOUT_USEC);
            if (encoderStatus == MediaCodec.INFO_TRY_AGAIN_LATER) {

                if (!endOfStream) {
                    break;
                } else {
                    if (VERBOSE) {
                        Log.d(TAG, "no output available, spinning to await EOS");
                    }
                }
            } else if (encoderStatus == MediaCodec.INFO_OUTPUT_BUFFERS_CHANGED) {

                encoderOutputBuffers = prewedding_mEncoder.getOutputBuffers();
            } else if (encoderStatus == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {

                if (prewedding_mMuxerStarted) {
                    throw new RuntimeException("format changed twice");
                }
                MediaFormat newFormat = prewedding_mEncoder.getOutputFormat();
                Log.d(TAG, "encoder output format changed: " + newFormat);


                prewedding_mTrackIndex = prewedding_mMuxer.addTrack(newFormat);
                try {
                    prewedding_mCyclicBarrier.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (BrokenBarrierException e) {
                    e.printStackTrace();
                }
                prewedding_mMuxer.start();
                try {
                    prewedding_mCyclicBarrier.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (BrokenBarrierException e) {
                    e.printStackTrace();
                }
                prewedding_mMuxerStarted = true;
            } else if (encoderStatus < 0) {
                Log.w(TAG, "unexpected result from encoder.dequeueOutputBuffer: " + encoderStatus);

            } else {
                ByteBuffer encodedData = encoderOutputBuffers[encoderStatus];
                if (encodedData == null) {
                    throw new RuntimeException("encoderOutputBuffer " + encoderStatus + " was null");
                }

                if ((prewedding_mBufferInfo.flags & MediaCodec.BUFFER_FLAG_CODEC_CONFIG) != 0) {
                    if (VERBOSE) {
                        Log.d(TAG, "ignoring BUFFER_FLAG_CODEC_CONFIG");
                    }
                    prewedding_mBufferInfo.size = 0;
                }

                if (prewedding_mBufferInfo.size != 0) {
                    if (!prewedding_mMuxerStarted) {
                        throw new RuntimeException("muxer hasn't started");
                    }

                    encodedData.position(prewedding_mBufferInfo.offset);
                    encodedData.limit(prewedding_mBufferInfo.offset + prewedding_mBufferInfo.size);

                    prewedding_mMuxer.writeSampleData(prewedding_mTrackIndex, encodedData, prewedding_mBufferInfo);
                    if (VERBOSE) {
                        Log.d(TAG, "sent " + prewedding_mBufferInfo.size + " bytes to muxer");
                    }
                }

                prewedding_mEncoder.releaseOutputBuffer(encoderStatus, false);

                if ((prewedding_mBufferInfo.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) {
                    if (!endOfStream) {
                        Log.w(TAG, "reached end of stream unexpectedly");
                    } else {
                        if (VERBOSE) {
                            Log.d(TAG, "end of stream reached");
                        }
                    }
                    break;
                }
            }
        }
    }


    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    private void drainEncoderApi21(boolean endOfStream) {
        final int TIMEOUT_USEC = 10000;
        if (VERBOSE) {
            Log.d(TAG, "drainEncoder(" + endOfStream + ")");
        }

        if (endOfStream) {
            if (VERBOSE) {
                Log.d(TAG, "sending EOS to encoder");
            }
            if (prewedding_mEncoder != null) {
                prewedding_mEncoder.signalEndOfInputStream();
            }
        }


        while (true) {
            if (isDestroy || prewedding_mEncoder == null) {
                break;
            }
            int encoderIndex = prewedding_mEncoder.dequeueOutputBuffer(prewedding_mBufferInfo, TIMEOUT_USEC);
            if (encoderIndex == MediaCodec.INFO_TRY_AGAIN_LATER) {

                if (!endOfStream) {
                    break;
                } else {
                    if (VERBOSE) {
                        Log.d(TAG, "no output available, spinning to await EOS");
                    }
                }
            } else if (encoderIndex == MediaCodec.INFO_OUTPUT_BUFFERS_CHANGED) {
            } else if (encoderIndex == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                if (prewedding_mMuxerStarted) {
                    throw new RuntimeException("format changed twice");
                }
                MediaFormat newFormat = prewedding_mEncoder.getOutputFormat();
                Log.d(TAG, "encoder output format changed: " + newFormat);

                prewedding_mTrackIndex = prewedding_mMuxer.addTrack(newFormat);
                try {
                    prewedding_mCyclicBarrier.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (BrokenBarrierException e) {
                    e.printStackTrace();
                }
                prewedding_mMuxer.start();
                try {
                    prewedding_mCyclicBarrier.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (BrokenBarrierException e) {
                    e.printStackTrace();
                }
                prewedding_mMuxerStarted = true;
            } else if (encoderIndex < 0) {
                Log.w(TAG, "unexpected result from encoder.dequeueOutputBuffer: " + encoderIndex);

            } else {
                ByteBuffer outputBuffer = prewedding_mEncoder.getOutputBuffer(encoderIndex);
                if (outputBuffer == null) {
                    throw new RuntimeException("encoderOutputBuffer " + encoderIndex + " was null");
                }

                if ((prewedding_mBufferInfo.flags & MediaCodec.BUFFER_FLAG_CODEC_CONFIG) != 0) {

                    if (VERBOSE) {
                        Log.d(TAG, "ignoring BUFFER_FLAG_CODEC_CONFIG");
                    }
                    prewedding_mBufferInfo.size = 0;
                }

                if (prewedding_mBufferInfo.size != 0) {
                    if (!prewedding_mMuxerStarted) {
                        throw new RuntimeException("muxer hasn't started");
                    }

                    outputBuffer.position(prewedding_mBufferInfo.offset);
                    outputBuffer.limit(prewedding_mBufferInfo.offset + prewedding_mBufferInfo.size);

                    prewedding_mMuxer.writeSampleData(prewedding_mTrackIndex, outputBuffer, prewedding_mBufferInfo);
                    if (VERBOSE) {
                        Log.d(TAG, "sent " + prewedding_mBufferInfo.size + " bytes to muxer");
                    }
                }

                prewedding_mEncoder.releaseOutputBuffer(encoderIndex, false);

                if ((prewedding_mBufferInfo.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) {
                    if (!endOfStream) {
                        Log.w(TAG, "reached end of stream unexpectedly");
                    } else {
                        if (VERBOSE) {
                            Log.d(TAG, "end of stream reached");
                        }
                    }
                    break;
                }
            }
        }
    }


    private long computePresentationTimeNsec(int frameIndex) {
        final long ONE_BILLION = 1000000000;
        return frameIndex * ONE_BILLION / prewedding_mFrameRate;
    }


    private static class CodecInputSurface {
        private static final int EGL_RECORDABLE_ANDROID = 0x3142;

        private EGLDisplay mEGLDisplay = EGL14.EGL_NO_DISPLAY;
        private EGLContext mEGLContext = EGL14.EGL_NO_CONTEXT;
        private EGLSurface mEGLSurface = EGL14.EGL_NO_SURFACE;

        private Surface mSurface;

        public CodecInputSurface(Surface surface) {
            if (surface == null) {
                throw new NullPointerException();
            }
            mSurface = surface;

            eglSetup();
        }


        private void eglSetup() {
            mEGLDisplay = EGL14.eglGetDisplay(EGL14.EGL_DEFAULT_DISPLAY);
            if (mEGLDisplay == EGL14.EGL_NO_DISPLAY) {
                throw new RuntimeException("unable to get EGL14 display");
            }
            int[] version = new int[2];
            if (!EGL14.eglInitialize(mEGLDisplay, version, 0, version, 1)) {
                throw new RuntimeException("unable to initialize EGL14");
            }


            int[] attribList = {EGL14.EGL_RED_SIZE, 8, EGL14.EGL_GREEN_SIZE, 8, EGL14.EGL_BLUE_SIZE, 8, EGL14.EGL_ALPHA_SIZE, 8, EGL14.EGL_RENDERABLE_TYPE, EGL14.EGL_OPENGL_ES2_BIT, EGL_RECORDABLE_ANDROID, 1, EGL14.EGL_NONE};
            android.opengl.EGLConfig[] configs = new android.opengl.EGLConfig[1];
            int[] numConfigs = new int[1];
            EGL14.eglChooseConfig(mEGLDisplay, attribList, 0, configs, 0, configs.length, numConfigs, 0);
            checkEglError("eglCreateContext RGB888+recordable ES2");


            int[] attrib_list = {EGL14.EGL_CONTEXT_CLIENT_VERSION, 2, EGL14.EGL_NONE};
            mEGLContext = EGL14.eglCreateContext(mEGLDisplay, configs[0], EGL14.EGL_NO_CONTEXT, attrib_list, 0);
            checkEglError("eglCreateContext");

            int[] surfaceAttribs = {EGL14.EGL_NONE};
            mEGLSurface = EGL14.eglCreateWindowSurface(mEGLDisplay, configs[0], mSurface, surfaceAttribs, 0);
            checkEglError("eglCreateWindowSurface");
        }

        public void prewedding_release() {
            if (mEGLDisplay != EGL14.EGL_NO_DISPLAY) {
                EGL14.eglMakeCurrent(mEGLDisplay, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
                EGL14.eglDestroySurface(mEGLDisplay, mEGLSurface);
                EGL14.eglDestroyContext(mEGLDisplay, mEGLContext);
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(mEGLDisplay);
            }

            mSurface.release();

            mEGLDisplay = EGL14.EGL_NO_DISPLAY;
            mEGLContext = EGL14.EGL_NO_CONTEXT;
            mEGLSurface = EGL14.EGL_NO_SURFACE;

            mSurface = null;
        }


        public void prewedding_makeCurrent() {
            EGL14.eglMakeCurrent(mEGLDisplay, mEGLSurface, mEGLSurface, mEGLContext);
            checkEglError("eglMakeCurrent");
        }

        public boolean prewedding_swapBuffers() {
            boolean result = EGL14.eglSwapBuffers(mEGLDisplay, mEGLSurface);
            checkEglError("eglSwapBuffers");
            return result;
        }


        public void prewedding_setPresentationTime(long nsecs) {
            EGLExt.eglPresentationTimeANDROID(mEGLDisplay, mEGLSurface, nsecs);
            checkEglError("eglPresentationTimeANDROID");
        }


        private void checkEglError(String msg) {
            int error;
            if ((error = EGL14.eglGetError()) != EGL14.EGL_SUCCESS) {
                throw new RuntimeException(msg + ": EGL error: 0x" + Integer.toHexString(error));
            }
        }
    }

    public interface OnRecordListener {
        void onRecordFinish(boolean success);

        void onRecordProgress(int recordedDuration, int totalDuration);
    }
}
