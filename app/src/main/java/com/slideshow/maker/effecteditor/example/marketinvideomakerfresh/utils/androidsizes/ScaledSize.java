package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.androidsizes;


public class ScaledSize implements ISize {
    private final ISize origin;
    private final int scaleInPercent;

    public ScaledSize(ISize iSize, int i) {
        this.origin = iSize;
        this.scaleInPercent = i;
    }

    @Override
    public int width() {
        return (this.origin.width() / 100) * this.scaleInPercent;
    }

    @Override
    public int height() {
        return (this.origin.height() / 100) * this.scaleInPercent;
    }
}
