package com.slideshow.maker.viewsvideo.VideoMaker_radioview;

public enum VideoMaker_RatioDatumMode {
    DATUM_AUTO(0),
    DATUM_WIDTH(1),
    DATUM_HEIGHT(2);
    
    final int mode;

    VideoMaker_RatioDatumMode(int i) {
        this.mode = i;
    }

    public static VideoMaker_RatioDatumMode valueOf(int i) {
        VideoMaker_RatioDatumMode ratioDatumMode = DATUM_WIDTH;
        if (i == ratioDatumMode.mode) {
            return ratioDatumMode;
        }
        VideoMaker_RatioDatumMode ratioDatumMode2 = DATUM_HEIGHT;
        if (i == ratioDatumMode2.mode) {
            return ratioDatumMode2;
        }
        return DATUM_AUTO;
    }
}
