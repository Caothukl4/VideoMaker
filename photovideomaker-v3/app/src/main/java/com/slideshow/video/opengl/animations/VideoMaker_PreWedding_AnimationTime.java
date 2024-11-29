package com.slideshow.video.opengl.animations;

import android.os.SystemClock;

public class VideoMaker_PreWedding_AnimationTime {
    private static final String TAG = "AnimationTime";

    private static volatile long sTime;

    public static void update() {

        sTime = SystemClock.uptimeMillis();
    }

    public static long get() {
        return sTime;
    }

    public static long startTime() {
        sTime = SystemClock.uptimeMillis();
        return sTime;
    }
}
