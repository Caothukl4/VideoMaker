package com.slideshow.maker.effecteditor.ezandroid.ezfilter.media.record;

import java.nio.ByteBuffer;


public interface IAudioExtraEncoder {

    void setup(int channel, int sampleRate, int bytesPerSample);

    ByteBuffer encode(ByteBuffer buffer);

    void release();
}
