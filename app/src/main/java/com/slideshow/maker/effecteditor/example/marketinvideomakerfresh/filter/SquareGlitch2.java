package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter;


public class SquareGlitch2 extends BaseRandomGenerator {
    public static float[] generate() {
        int i;
        float f;
        float[] fArr = new float[120];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = 100;
            if (i2 >= 100) {
                break;
            }
            double d = 0.5d;
            if (Math.random() > 0.5d) {
                float f2 = 100.0f;
                float f3 = ((float) i2) / 100.0f;
                double d2 = 0.3d;
                float randomBetween2 = (float) randomBetween2(0.1d, 0.3d);
                float f4 = f3 + randomBetween2;
                int i5 = i2 + ((int) (randomBetween2 * 90.0f));
                int i6 = 0;
                while (true) {
                    if (i6 >= i4) {
                        i = i5;
                        break;
                    }
                    if (Math.random() > d) {
                        float f5 = (float) i6;
                        float f6 = f5 / f2;
                        i = i5;
                        float randomBetween22 = (float) randomBetween2(d2, d);
                        int i7 = i3 + 1;
                        fArr[i3] = f6;
                        int i8 = i7 + 1;
                        fArr[i7] = f6 + randomBetween22;
                        int i9 = i8 + 1;
                        fArr[i8] = f3;
                        int i10 = i9 + 1;
                        fArr[i9] = f4;
                        f = f3;
                        float randomBetween23 = (float) randomBetween2(0.0d, 3.0d);
                        int i11 = i10 + 1;
                        fArr[i10] = (float) randomBetween2(0.05d, 0.2d);
                        i3 = i11 + 1;
                        fArr[i11] = randomBetween23;
                        i6 = (int) (f5 + (randomBetween22 * 90.0f));
                    } else {
                        i = i5;
                        f = f3;
                    }
                    if (i3 >= 120) {
                        break;
                    }
                    i6 += 10;
                    i5 = i;
                    f3 = f;
                    i4 = 100;
                    f2 = 100.0f;
                    d = 0.5d;
                    d2 = 0.3d;
                }
                i2 = i;
            }
            if (i3 >= 120) {
                break;
            }
            i2 += 10;
        }
        return fArr;
    }

    public static float[] generate2() {
        int i;
        float f;
        float[] fArr = new float[120];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = 100;
            if (i2 >= 100) {
                break;
            }
            if (Math.random() > 0.5d) {
                float f2 = ((float) i2) / 100.0f;
                float randomBetween2 = (float) randomBetween2(0.5d, 1.0d);
                float f3 = f2 + randomBetween2;
                int i5 = i2 + ((int) (randomBetween2 * 90.0f));
                int i6 = 0;
                while (true) {
                    if (i6 >= i4) {
                        i = i5;
                        break;
                    }
                    if (Math.random() > 0.5d) {
                        float f4 = (float) i6;
                        float f5 = f4 / 100.0f;
                        i = i5;
                        float randomBetween22 = (float) randomBetween2(0.5d, 1.0d);
                        int i7 = i3 + 1;
                        fArr[i3] = f5;
                        int i8 = i7 + 1;
                        fArr[i7] = f5 + randomBetween22;
                        int i9 = i8 + 1;
                        fArr[i8] = f2;
                        int i10 = i9 + 1;
                        fArr[i9] = f3;
                        f = f2;
                        int i11 = i10 + 1;
                        fArr[i10] = (float) randomBetween2(0.5d, 1.0d);
                        i3 = i11 + 1;
                        fArr[i11] = (float) randomBetween2(0.0d, 3.0d);
                        i6 = (int) (f4 + (randomBetween22 * 90.0f));
                    } else {
                        i = i5;
                        f = f2;
                    }
                    if (i3 >= 120) {
                        break;
                    }
                    i6++;
                    i5 = i;
                    f2 = f;
                    i4 = 100;
                }
                i2 = i;
            }
            if (i3 >= 120) {
                break;
            }
            i2++;
        }
        return fArr;
    }
}
