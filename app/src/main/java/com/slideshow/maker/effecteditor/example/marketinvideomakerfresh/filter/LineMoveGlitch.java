package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter;


public class LineMoveGlitch extends BaseRandomGenerator {
    public static float[] generate() {
        float[] fArr = new float[120];
        int i = 0;
        int i2 = 0;
        while (i < 30) {
            if (Math.random() > 0.3d) {
                float f = ((float) i) / 100.0f;
                float randomBetween2 = (float) randomBetween2(0.01d, 0.02d);
                float f2 = f + randomBetween2;
                i += (int) (randomBetween2 * 110.0f);
                int i3 = i2 + 1;
                fArr[i2] = 0.0f;
                int i4 = i3 + 1;
                fArr[i3] = 1.0f;
                int i5 = i4 + 1;
                fArr[i4] = f;
                int i6 = i5 + 1;
                fArr[i5] = f2;
                int i7 = i6 + 1;
                fArr[i6] = (float) randomBetween2(0.2d, 0.4d);
                i2 = i7 + 1;
                fArr[i7] = (float) randomBetween2(0.0d, 3.0d);
                if (i2 >= 120) {
                    break;
                }
            }
            if (i2 >= 120) {
                break;
            }
            i++;
        }
        return fArr;
    }
}
