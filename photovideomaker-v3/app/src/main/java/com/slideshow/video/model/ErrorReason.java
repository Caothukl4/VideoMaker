package com.slideshow.video.model;



public class ErrorReason {

    private final Throwable prewedding_mThrowable;
    private final String prewedding_mExtra;

    public ErrorReason(Throwable cause, String extra) {
        prewedding_mThrowable = cause;
        prewedding_mExtra = extra;
    }

    public Throwable getThrowable() {
        return prewedding_mThrowable;
    }

    public String getExtra() {
        return prewedding_mExtra;
    }
}
