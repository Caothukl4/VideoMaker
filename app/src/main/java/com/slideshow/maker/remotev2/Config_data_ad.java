package com.slideshow.maker.remotev2;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Config_data_ad {

    @SerializedName("listTempleNative")
    private List<String> listTempleNative;

    @SerializedName("des")
    private String des;

    @SerializedName("listConfig")
    private List<Config_ad> listConfig;


    public List<String> getListTempleNative() {
        return listTempleNative;
    }

    public void setListTempleNative(List<String> listTempleNative) {
        this.listTempleNative = listTempleNative;
    }

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public List<Config_ad> getListConfig() {
        return listConfig;
    }

    public void setListConfig(List<Config_ad> listConfig) {
        this.listConfig = listConfig;
    }
}
