package com.slideshow.videomaker.photoeditor;

import android.text.TextUtils;

import java.util.HashMap;
import java.util.Map;

public class VideoMaker_PreWedding_CustomEffect {
    private final String prewedding_mEffectName;
    private final Map<String, Object> prewedding_parametersMap;

    private VideoMaker_PreWedding_CustomEffect(Builder builder) {
        this.prewedding_mEffectName = builder.mEffectName;
        this.prewedding_parametersMap = builder.parametersMap;
    }

    public String getEffectName() {
        return this.prewedding_mEffectName;
    }

    public Map<String, Object> getParameters() {
        return this.prewedding_parametersMap;
    }

    public static class Builder {

        public String mEffectName;

        public Map<String, Object> parametersMap = new HashMap();

        public Builder(String str) throws RuntimeException {
            if (!TextUtils.isEmpty(str)) {
                this.mEffectName = str;
                return;
            }
            throw new RuntimeException("Effect name cannot be empty.Please provide effect name from EffectFactory");
        }

        public Builder setParameter(String str, Object obj) {
            this.parametersMap.put(str, obj);
            return this;
        }

        public VideoMaker_PreWedding_CustomEffect build() {
            return new VideoMaker_PreWedding_CustomEffect(this);
        }
    }
}
