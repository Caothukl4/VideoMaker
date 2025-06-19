package com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.record;


public interface ISupportRecord {


    default void setRecordOutputPath(String outputPath) {
    }


    default void enableRecordAudio(boolean enable) {
    }


    default void enableRecordVideo(boolean enable) {
    }


    default void setRecordSize(int width, int height) {
    }


    boolean isRecording();


    boolean startRecording();


    void stopRecording();
}
