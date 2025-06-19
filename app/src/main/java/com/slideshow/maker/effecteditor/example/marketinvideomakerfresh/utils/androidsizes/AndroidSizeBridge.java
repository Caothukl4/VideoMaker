package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.androidsizes;

import android.util.Size;


public class AndroidSizeBridge {
    private final ISize size;

    public AndroidSizeBridge(ISize iSize) {
        this.size = iSize;
    }

    public Size toAndroidSize() {
        return new Size(this.size.width(), this.size.height());
    }
}
