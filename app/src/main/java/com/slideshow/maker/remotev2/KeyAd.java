package com.slideshow.maker.remotev2;

// Inner Class for KeyAd
public class KeyAd {

    private String key;
    private String des;
    private boolean isOn;

    public KeyAd(String key, String des, boolean isOn) {
        this.key = key;
        this.isOn = isOn;
        this.des = des;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }
    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean isOn) {
        this.isOn = isOn;
    }
}