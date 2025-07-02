package com.slideshow.maker.layer;

import android.graphics.PointF;

import java.util.ArrayList;
import java.util.List;

public class CollageFour extends Collage {
    public static int shapeCount = 4;

    public CollageFour(int i, int j) {
        int i2 = i;
        int i3 = j;


        this.collageLayoutList = new ArrayList();


        Object obj00 = new ArrayList<>();

// 1. Top (w=1, h=1/3)
        ((List) obj00).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF((float) i2, ((float) i3) * 0.3333333f),
                new PointF((float) i2, 0f)
        });

// 2. Bot-Left (w=1/2, h=2/3)
        ((List) obj00).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)
        });

// 3. Cen-Right (w=1/2, h=1/3)
        ((List) obj00).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.3333333f)
        });

// 4. Bot-Right (w=1/2, h=1/3)
        ((List) obj00).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, ((float) i3) * 0.6666667f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj00));



        Object obj01 = new ArrayList<>();

// 1. Top-Right (w=1/2, h=1/3)
        ((List) obj01).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, 0f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f),
                new PointF((float) i2, ((float) i3) * 0.3333333f),
                new PointF((float) i2, 0f)
        });

// 2. Left (w=1/2, h=1)
        ((List) obj01).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF(((float) i2) * 0.5f, 0f)
        });

// 3. Cen-Right (w=1/2, h=1/3)
        ((List) obj01).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.3333333f)
        });

// 4. Bot-Right (w=1/2, h=1/3)
        ((List) obj01).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, ((float) i3) * 0.6666667f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj01));





        Object obj02 = new ArrayList<>();

// 1. Top-Left (w=1/2, h=1/2)
        ((List) obj02).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, ((float) i3) * 0.5f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f),
                new PointF(((float) i2) * 0.5f, 0f)
        });

// 2. Top-Right (w=1/2, h=1/2)
        ((List) obj02).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, 0f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f),
                new PointF((float) i2, ((float) i3) * 0.5f),
                new PointF((float) i2, 0f)
        });

// 3. Bot-Left (w=1/2, h=1/2)
        ((List) obj02).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.5f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f)
        });

// 4. Bot-Right (w=1/2, h=1/2)
        ((List) obj02).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, ((float) i3) * 0.5f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj02));





        Object obj03 = new ArrayList<>();

// 1. Top-Left (w=1/2, h=1/3)
        ((List) obj03).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.5f, 0f)
        });

// 2. Top-Right (w=1/2, h=2/3)
        ((List) obj03).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, 0f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.6666667f),
                new PointF((float) i2, 0f)
        });

// 3. Bot-Left (w=1/2, h=2/3)
        ((List) obj03).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)
        });

// 4. Bot-Right (w=1/2, h=1/3)
        ((List) obj03).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, ((float) i3) * 0.6666667f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj03));






        Object obj04 = new ArrayList<>();

// 1. Top-Left (w = 1/2, h = 1/3)
        ((List) obj04).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, i3 * 1f / 3f),
                new PointF(i2 * 1f / 2f, i3 * 1f / 3f),
                new PointF(i2 * 1f / 2f, 0f)
        });

// 2. Right (w = 1/2, h = 1)
        ((List) obj04).add(new PointF[]{
                new PointF(i2 * 1f / 2f, 0f),
                new PointF(i2 * 1f / 2f, i3 * 1f),
                new PointF(i2 * 1f, i3 * 1f),
                new PointF(i2 * 1f, 0f)
        });

// 3. Cen-Left (w = 1/2, h = 1/3)
        ((List) obj04).add(new PointF[]{
                new PointF(0f, i3 * 1f / 3f),
                new PointF(0f, i3 * 2f / 3f),
                new PointF(i2 * 1f / 2f, i3 * 2f / 3f),
                new PointF(i2 * 1f / 2f, i3 * 1f / 3f)
        });

// 4. Bot-Left (w = 1/2, h = 1/3)
        ((List) obj04).add(new PointF[]{
                new PointF(0f, i3 * 2f / 3f),
                new PointF(0f, i3 * 1f),
                new PointF(i2 * 1f / 2f, i3 * 1f),
                new PointF(i2 * 1f / 2f, i3 * 2f / 3f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj04));


        Object obj05 = new ArrayList<>();

// 1. Top-left (w = 1/3, h = 1/3)
        ((List) obj05).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, i3 * 1f / 3f),
                new PointF(i2 * 1f / 3f, i3 * 1f / 3f),
                new PointF(i2 * 1f / 3f, 0f)
        });

// 2. Top-right (w = 2/3, h = 1/3)
        ((List) obj05).add(new PointF[]{
                new PointF(i2 * 1f / 3f, 0f),
                new PointF(i2 * 1f / 3f, i3 * 1f / 3f),
                new PointF(i2 * 1f, i3 * 1f / 3f),
                new PointF(i2 * 1f, 0f)
        });

// 3. Bot-left (w = 1/3, h = 2/3)
        ((List) obj05).add(new PointF[]{
                new PointF(0f, i3 * 1f / 3f),
                new PointF(0f, i3 * 1f),
                new PointF(i2 * 1f / 3f, i3 * 1f),
                new PointF(i2 * 1f / 3f, i3 * 1f / 3f)
        });

// 4. Bot-right (w = 2/3, h = 2/3)
        ((List) obj05).add(new PointF[]{
                new PointF(i2 * 1f / 3f, i3 * 1f / 3f),
                new PointF(i2 * 1f / 3f, i3 * 1f),
                new PointF(i2 * 1f, i3 * 1f),
                new PointF(i2 * 1f, i3 * 1f / 3f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj05));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout(arrayList));
        Object obj = new ArrayList();
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.25f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.25f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.25f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.25f, ((float) i3) * 0.0f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.75f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.75f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.75f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.75f, ((float) i3) * 0.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj));
        Object obj2 = new ArrayList();
        ((List) obj2).add(new PointF[]{new PointF(0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.66667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f)});
        this.collageLayoutList.add(new CollageLayout((List) obj2));
        Object obj3 = new ArrayList();
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5111083f, ((float) i3) * 0.5333334f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.5111083f, ((float) i3) * 0.5333334f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.4888892f, ((float) i3) * 0.4666667f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.4888892f, ((float) i3) * 0.4666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj3));
        Object obj4 = new ArrayList();
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5555558f, ((float) i3) * 0.6666667f)});
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.4444417f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5555558f, ((float) i3) * 0.6666667f)});
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.4444417f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj4));
        Object obj5 = new ArrayList();
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.625f), new PointF(((float) i2) * 0.375f, ((float) i3) * 0.625f), new PointF(((float) i2) * 0.375f, ((float) i3) * 1.0f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.625f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.625f, ((float) i3) * 0.375f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.375f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.625f), new PointF(((float) i2) * 0.375f, ((float) i3) * 0.625f), new PointF(((float) i2) * 0.625f, ((float) i3) * 0.375f), new PointF(((float) i2) * 0.625f, ((float) i3) * 0.0f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.375f), new PointF(((float) i2) * 0.625f, ((float) i3) * 0.375f), new PointF(((float) i2) * 0.375f, ((float) i3) * 0.625f), new PointF(((float) i2) * 0.375f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj5));
        Object obj6 = new ArrayList();
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.375f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.375f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.375f, ((float) i3) * 0.375f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.625f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.625f, ((float) i3) * 0.625f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.625f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.375f), new PointF(((float) i2) * 0.375f, ((float) i3) * 0.375f), new PointF(((float) i2) * 0.625f, ((float) i3) * 0.625f), new PointF(((float) i2) * 0.625f, ((float) i3) * 1.0f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.625f), new PointF(((float) i2) * 0.625f, ((float) i3) * 0.625f), new PointF(((float) i2) * 0.375f, ((float) i3) * 0.375f), new PointF(((float) i2) * 0.375f, ((float) i3) * 0.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj6));
        Object obj7 = new ArrayList();
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj7));
        Object obj8 = new ArrayList();
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5416667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5416667f, ((float) i3) * 0.4583333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.4583333f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.5416667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.4583333f), new PointF(((float) i2) * 0.5416667f, ((float) i3) * 0.4583333f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.4583333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.4583333f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.4583333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.4583333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj8));
        Object obj9 = new ArrayList();
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5833333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5833333f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5833333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5833333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5833333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5833333f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5833333f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5833333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj9));
        Object obj10 = new ArrayList();
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f)});
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f)});
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj10));
        Object obj11 = new ArrayList();
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.3333333f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.5833333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj11));
        Object obj12 = new ArrayList();
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj12));
        Object obj13 = new ArrayList();
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f)});
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj13));
        Object obj14 = new ArrayList();
        ((List) obj14).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj14).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj14).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        ((List) obj14).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj14));
        Object obj15 = new ArrayList();
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f)});
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f)});
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj15));
        Object obj16 = new ArrayList();
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj16));
        Object obj17 = new ArrayList();
        ((List) obj17).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj17).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f)});
        ((List) obj17).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.75f)});
        ((List) obj17).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.25f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.75f)});
        this.collageLayoutList.add(new CollageLayout((List) obj17));
    }
}
