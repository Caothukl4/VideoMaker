package com.slideshow.video.music;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;

import java.io.FileDescriptor;
import java.io.IOException;

public class MusicPlayer implements IMusicPlayer {
    private static final int FADE_DURATION = 1800;
    private FadeOutRunnable prewedding_mFadeOutRunnable;

    public MediaPlayer prewedding_mMediaPlayer = new MediaPlayer();
    private MediaPlayer.OnErrorListener mOnErrorListener;

    public OnMusicOKListener prewedding_onMusicOKListener;

    public interface OnMusicOKListener {
        void onMusicOK();
    }

    public void start() {
        FadeOutRunnable fadeOutRunnable = this.prewedding_mFadeOutRunnable;
        if (fadeOutRunnable != null) {
            fadeOutRunnable.cancel();
            this.prewedding_mFadeOutRunnable = null;
        }
        if (!isPlaying()) {
            prewedding_safeSetVolume(1.0f);
            try {
                this.prewedding_mMediaPlayer.setLooping(true);
                this.prewedding_mMediaPlayer.start();
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
        }
    }

    public void stop() {
        if (isPlaying()) {
            this.prewedding_mMediaPlayer.stop();
            try {
                this.prewedding_mMediaPlayer.prepare();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.prewedding_mMediaPlayer.seekTo(0);
        }
    }


    public void prewedding_safeSetVolume(float f) {
        try {
            this.prewedding_mMediaPlayer.setVolume(f, f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void fadeStop(Handler handler) {
        FadeOutRunnable fadeOutRunnable = new FadeOutRunnable(handler, FADE_DURATION);
        this.prewedding_mFadeOutRunnable = fadeOutRunnable;
        handler.postDelayed(fadeOutRunnable, 1000);
    }

    public void pause() {
        if (isPlaying()) {
            this.prewedding_mMediaPlayer.pause();
        }
    }

    public void release() {
        this.prewedding_mMediaPlayer.release();
    }

    public void setDataSource(String str) {
        try {
            this.prewedding_mMediaPlayer.reset();
            this.prewedding_mMediaPlayer.setDataSource(str);
            this.prewedding_mMediaPlayer.prepare();
        } catch (IOException e) {
            e.printStackTrace();
            MediaPlayer.OnErrorListener onErrorListener = this.mOnErrorListener;
            if (onErrorListener != null) {
                onErrorListener.onError(this.prewedding_mMediaPlayer, -1004, 0);
            }
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
           MediaPlayer.OnErrorListener onErrorListener2 = this.mOnErrorListener;
            if (onErrorListener2 != null) {
                onErrorListener2.onError(this.prewedding_mMediaPlayer, -1004, 0);
            }
        }
    }

    public void setDataSource(FileDescriptor fileDescriptor) {
        try {
            this.prewedding_mMediaPlayer.reset();
            this.prewedding_mMediaPlayer.setDataSource(fileDescriptor);
            this.prewedding_mMediaPlayer.prepare();
        } catch (IOException e) {
            e.printStackTrace();
            MediaPlayer.OnErrorListener onErrorListener = this.mOnErrorListener;
            if (onErrorListener != null) {
                onErrorListener.onError(this.prewedding_mMediaPlayer, -1004, 0);
            }
        }
    }

    public void setDataSource(AssetFileDescriptor assetFileDescriptor) {
        try {
            this.prewedding_mMediaPlayer.reset();
            this.prewedding_mMediaPlayer.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
            assetFileDescriptor.close();
            this.prewedding_mMediaPlayer.prepare();
        } catch (IOException e) {
            e.printStackTrace();
            MediaPlayer.OnErrorListener onErrorListener = this.mOnErrorListener;
            if (onErrorListener != null) {
                onErrorListener.onError(this.prewedding_mMediaPlayer, -1004, 0);
            }
        }
    }



    public void setDataSource(Context context, Uri uri, OnMusicOKListener onMusicOKListener2) {
        this.prewedding_onMusicOKListener = onMusicOKListener2;
        new SetDataSourceTask(context, uri).execute();
    }

    class SetDataSourceTask extends AsyncTask<Void, Void, Void> {
        Context ctx;
        Uri uri;

        public SetDataSourceTask(Context context, Uri uri2) {
            this.ctx = context;
            this.uri = uri2;
        }


        public void onPreExecute() {
            super.onPreExecute();
            MusicPlayer.this.prewedding_mMediaPlayer.reset();
        }


        public Void doInBackground(Void... voidArr) {
            try {
                MusicPlayer.this.prewedding_mMediaPlayer.setDataSource(this.ctx, this.uri);
                return null;
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            } catch (IllegalStateException e2) {
                e2.printStackTrace();
                return null;
            }
        }


        public void onPostExecute(Void voidR) {
            super.onPostExecute(voidR);
            MusicPlayer.this.prewedding_mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                public void onPrepared(MediaPlayer mediaPlayer) {
                    if (MusicPlayer.this.prewedding_onMusicOKListener != null) {
                        MusicPlayer.this.prewedding_onMusicOKListener.onMusicOK();
                    }
                }
            });
            try {
                MusicPlayer.this.prewedding_mMediaPlayer.prepareAsync();
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
        }
    }

    public void setErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        this.prewedding_mMediaPlayer.setOnErrorListener(onErrorListener);
    }

    public void setLooping(boolean z) {
        this.prewedding_mMediaPlayer.setLooping(z);
    }

    public boolean isPlaying() {
        try {
            return this.prewedding_mMediaPlayer.isPlaying();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public void seekTo(int i) {
        this.prewedding_mMediaPlayer.seekTo(i);
    }

    class FadeOutRunnable implements Runnable {
        private boolean mCancel;
        private final int mDuration;
        private final Handler mHandler;
        private long mStartTime;

        public FadeOutRunnable(Handler handler, int i) {
            this.mDuration = i;
            this.mHandler = handler;
        }

        public void run() {
            if (!this.mCancel) {
                long currentTimeMillis = System.currentTimeMillis();
                if (this.mStartTime == 0) {
                    this.mStartTime = currentTimeMillis;
                }
                long j = this.mStartTime;
                int i = this.mDuration;
                if (currentTimeMillis - j > ((long) i)) {
                    synchronized (this) {
                        if (MusicPlayer.this.isPlaying()) {
                            MusicPlayer.this.prewedding_mMediaPlayer.stop();
                            try {
                                MusicPlayer.this.prewedding_mMediaPlayer.prepare();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    return;
                }
                MusicPlayer.this.prewedding_safeSetVolume(1.0f - (((float) (currentTimeMillis - j)) / ((float) i)));
                this.mHandler.postDelayed(this, 50);
            }
        }

        public void cancel() {
            this.mCancel = true;
            this.mHandler.removeCallbacks(this);
            synchronized (this) {
                if (MusicPlayer.this.isPlaying()) {
                    MusicPlayer.this.prewedding_mMediaPlayer.stop();
                    try {
                        MusicPlayer.this.prewedding_mMediaPlayer.prepare();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
