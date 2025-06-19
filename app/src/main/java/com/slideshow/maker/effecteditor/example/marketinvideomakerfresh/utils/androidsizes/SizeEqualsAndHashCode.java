package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.utils.androidsizes;


class SizeEqualsAndHashCode {
    private SizeEqualsAndHashCode() {
    }


    public static boolean equals(ISize iSize, Object obj) {
        if (iSize == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ISize)) {
            return false;
        }
        ISize iSize2 = (ISize) obj;
        if (iSize.width() == iSize2.width() && iSize.height() == iSize2.height()) {
            return true;
        }
        return false;
    }


    public static int hashCode(ISize iSize) {
        return (iSize.width() * 31) + iSize.height();
    }
}
