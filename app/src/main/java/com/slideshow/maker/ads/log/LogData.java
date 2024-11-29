package com.slideshow.maker.ads.log;

import com.google.android.gms.ads.AdValue;

import java.io.Serializable;

public class LogData implements Serializable {

    private AdValue adValue;

    public LogData(AdValue adValue) {
        this.adValue = adValue;
    }
}
