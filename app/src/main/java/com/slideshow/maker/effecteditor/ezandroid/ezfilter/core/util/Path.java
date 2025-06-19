package com.slideshow.maker.effecteditor.ezandroid.ezfilter.core.util;

import java.util.Locale;


public enum Path {

    FILE("file://"), 
    ASSETS("file:///android_asset/"), 
    DRAWABLE("drawable://"), 
    UNKNOWN("");

    private String mScheme;

    private Path(String scheme) {
        this.mScheme = scheme;
    }

    public static Path ofUri(String uri) {
        if (uri != null) {
            Path[] var1 = values();
            for (Path s : var1) {
                if (s.belongsTo(uri)) {
                    return s;
                }
            }
        }

        return UNKNOWN;
    }

    public boolean belongsTo(String uri) {
        return uri.toLowerCase(Locale.US).startsWith(this.mScheme);
    }

    public String wrap(String path) {
        return this.mScheme + path;
    }

    public String crop(String uri) {
        if (!this.belongsTo(uri)) {
            throw new IllegalArgumentException(String.format("URI [%1$s] doesn't have expected path [%2$s]", new Object[]{uri, this.mScheme}));
        } else {
            return uri.substring(this.mScheme.length());
        }
    }
}
