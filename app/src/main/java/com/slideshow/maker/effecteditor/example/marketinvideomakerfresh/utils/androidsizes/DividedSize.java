package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.androidsizes;


public class DividedSize implements ISize {
    private final int divider;
    private final ISize origin;

    public DividedSize(ISize iSize, int i) {
        this.origin = iSize;
        this.divider = i;
    }

    @Override
    public int width() {
        return this.origin.width() / this.divider;
    }

    @Override
    public int height() {
        return this.origin.height() / this.divider;
    }

    public boolean equals(Object obj) {
        return SizeEqualsAndHashCode.equals(this, obj);
    }

    public int hashCode() {
        return SizeEqualsAndHashCode.hashCode(this);
    }
}
