package com.slideshow.maker.remotev2;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ichime.photo.editor.collage.maker.remote_v2.LayoutTemplateTypeAdapter;
import com.library.ads.code.admanager.NativeAdManager;
import com.triple.photo.video.maker.R;

import java.util.List;

public class Config_ad {
    @SerializedName("nameConfig")
    private String nameConfig;

    @SerializedName("isOn")
    private boolean isOn;

    @SerializedName("type")
    private String type;

    @SerializedName("ctaColor")
    private String ctaColor;
    @SerializedName("layoutTemplate")
    @JsonAdapter(LayoutTemplateTypeAdapter.class) // Ánh xạ custom TypeAdapter
    private NativeAdManager.NativeAdType layoutTemplate;

    @SerializedName("backGroundColor")
    private String backGroundColor;

    @SerializedName("textContentColor")
    private String textContentColor;

    @SerializedName("textCTAColor")
    private String textCTAColor;

    @SerializedName("des")
    private String des;

    // Getters và Setters
    public String getNameConfig() {
        return nameConfig;
    }

    public void setNameConfig(String nameConfig) {
        this.nameConfig = nameConfig;
    }

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean on) {
        isOn = on;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCtaColor() {
        return ctaColor;
    }

    public void setCtaColor(String ctaColor) {
        this.ctaColor = ctaColor;
    }




    public NativeAdManager.NativeAdType getLayoutTemplate() {
        return layoutTemplate;
    }

    public void setLayoutTemplate(NativeAdManager.NativeAdType layoutTemplate) {
        this.layoutTemplate = layoutTemplate;
    }

    public String getBackGroundColor() {
        return backGroundColor;
    }

    public void setBackGroundColor(String backGroundColor) {
        this.backGroundColor = backGroundColor;
    }

    public String getTextContentColor() {
        return textContentColor;
    }

    public void setTextContentColor(String textContentColor) {
        this.textContentColor = textContentColor;
    }

    public String getTextCTAColor() {
        return textCTAColor;
    }

    public void setTextCTAColor(String textCTAColor) {
        this.textCTAColor = textCTAColor;
    }

    public String getDes() {
        return des;
    }
    private List<KeyAd> keyAds;

    public List<KeyAd> getKeyAds() {
        return keyAds;
    }

    public void setKeyAds(List<KeyAd> keyAds) {
        this.keyAds = keyAds;
    }
    public void setDes(String des) {
        this.des = des;
    }
    public Config_ad(String nameConfig, boolean isOn, String type, String ctaColor,
                     NativeAdManager.NativeAdType layoutTemplate, String backGroundColor,
                     String textContentColor, String textCTAColor, String des, List<KeyAd> keyAds) {
        this.nameConfig = nameConfig;
        this.isOn = isOn;
        this.type = type;
        this.ctaColor = ctaColor;
        this.layoutTemplate = layoutTemplate;
        this.backGroundColor = backGroundColor;
        this.textContentColor = textContentColor;
        this.textCTAColor = textCTAColor;
        this.des = des;
        this.keyAds = keyAds;
    }
    public static final NativeAdManager.NativeAdProperties nativeAdPropertiesDefault =
            new NativeAdManager.NativeAdProperties(
                    String.valueOf(R.color.colorPrimary),
                    String.valueOf(R.color.backgroundEditActivitySecondary),
                    String.valueOf(R.color.colorBlack),
                    String.valueOf(R.color.colorBlack)
            );
}
