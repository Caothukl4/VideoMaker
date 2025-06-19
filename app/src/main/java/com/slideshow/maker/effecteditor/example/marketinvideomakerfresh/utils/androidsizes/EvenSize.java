package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.androidsizes;


public class EvenSize implements ISize {
    private final ISize origin;

    public EvenSize(ISize iSize) {
        this.origin = iSize;
    }

    @Override 
    public int width() {
        int width = this.origin.width();
        return width % 2 != 0 ? width - 1 : width;
    }

    @Override 
    public int height() {
        int height = this.origin.height();
        return height % 2 != 0 ? height - 1 : height;
    }

    public boolean equals(Object obj) {
        return SizeEqualsAndHashCode.equals(this, obj);
    }

    public int hashCode() {
        return SizeEqualsAndHashCode.hashCode(this);
    }
}
