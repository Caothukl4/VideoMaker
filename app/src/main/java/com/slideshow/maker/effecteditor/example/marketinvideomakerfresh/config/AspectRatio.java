//package com.demo.quickvideoeditor.effecteditor.example.marketinvideomakerfresh.config;
//import android.util.Size;
//public class AspectRatio {
//    static class RatioChoicesModel {
//        static final int[] ratioChoices;
//
//        static {
//            int[] iArr = new int[RatioChoice.values().length];
//            ratioChoices = iArr;
//            iArr[RatioChoice.r_1_1.ordinal()] = 1;
//            iArr[RatioChoice.r_16_9.ordinal()] = 2;
//            iArr[RatioChoice.r_9_16.ordinal()] = 3;
//            iArr[RatioChoice.r_4_3.ordinal()] = 4;
//            iArr[RatioChoice.r_3_4.ordinal()] = 5;
//            try {
//                iArr[RatioChoice.r_4_5.ordinal()] = 6;
//            } catch (NoSuchFieldError unused) {
//            }
//        }
//    }
//
//
//    public enum RatioChoice {
//        r_ori(0),
//        r_1_1(1),
//        r_16_9(2),
//        r_9_16(3),
//        r_4_3(4),
//        r_3_4(5),
//        r_4_5(6);
//
//        private final int type;
//
//        RatioChoice(int i) {
//            this.type = i;
//        }
//
//        public int getType() {
//            return this.type;
//        }
//    }
//
//    public static Size getResolution(RatioChoice ratioChoice) {
//        int figmaSize = 720;
//        switch (RatioChoicesModel.ratioChoices[ratioChoice.ordinal()]) {
//            case 1:
//                return new Size(figmaSize, figmaSize); // 1x1
//            case 2:
//                return new Size(((figmaSize / 9) * 16), figmaSize); // 16x9
//            case 3:
//                return new Size(((figmaSize / 16) * 9), figmaSize); // 9x16
//            case 4:
//                return new Size(((figmaSize / 3) * 4), figmaSize); // 4x3
//            case 5:
//                return new Size(((figmaSize / 4) * 3), figmaSize); // 3x4
//            case 6:
//                return new Size(((figmaSize / 5) * 4), figmaSize); // 4x5
//            default:
//                return new Size(1, 1); // origin ???
//        }
//    }
//}
package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config;

import android.util.Log;
import android.util.Size;

public class AspectRatio {

    public enum RatioChoice {
        r_ori, r_1_1, r_16_9, r_9_16, r_4_3, r_3_4, r_4_5
    }

    public static Size getResolution(RatioChoice ratioChoice) {
        int figmaSize = 720;

        if (ratioChoice == null) {
            Log.e("AspectRatio", "RatioChoice is null, returning default Size(1,1)");
            return new Size(1, 1); // Tránh lỗi NullPointerException
        }
        Size size;
        switch (ratioChoice) {
            case r_1_1:
                size = new Size(figmaSize, figmaSize); // 1x1
                break;
            case r_16_9:
                size = new Size((int) (figmaSize * (16.0 / 9)), figmaSize); // 16x9
                break;
            case r_9_16:
                size = new Size((int) (figmaSize * (9.0 / 16)), figmaSize); // 9x16
                break;
            case r_4_3:
                size = new Size((int) (figmaSize * (4.0 / 3)), figmaSize); // 4x3
                break;
            case r_3_4:
                size = new Size((int) (figmaSize * (3.0 / 4)), figmaSize); // 3x4
                break;
            case r_4_5:
                size = new Size((int) (figmaSize * (4.0 / 5)), figmaSize); // 4x5
                break;
            default:
                size = new Size(1, 1);
        }
        Log.d("AspectRatio", "RatioChoice: " + ratioChoice + " -> Size: " + size.getWidth() + "x" + size.getHeight());
        return size;
    }
}

