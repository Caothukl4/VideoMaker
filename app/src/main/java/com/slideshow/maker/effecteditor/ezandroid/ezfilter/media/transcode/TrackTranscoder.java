package com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.transcode;

import java.io.IOException;


public interface TrackTranscoder {

    void setup() throws IOException;

    boolean stepPipeline();

    boolean isFinished();

    void release();
}
