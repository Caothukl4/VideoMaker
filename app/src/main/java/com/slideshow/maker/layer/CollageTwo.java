package com.slideshow.maker.layer;

import android.graphics.PointF;


import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.List;

public class CollageTwo extends Collage {
    public static int shapeCount = 2;

    public CollageTwo(int i, int j) {
        int i2 = i;
        int i3 = j;




        this.collageLayoutList = new ArrayList();

        Object obj00 = new ArrayList<>();

// 1. Left (w = 1/3, h = 1)
        ((List) obj00).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, (float) i3),
                new PointF(i2 * 1f / 3f, (float) i3),
                new PointF(i2 * 1f / 3f, 0f)
        });

// 2. Right (w = 2/3, h = 1)
        ((List) obj00).add(new PointF[]{
                new PointF(i2 * 1f / 3f, 0f),
                new PointF(i2 * 1f / 3f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, 0f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj00));

        Object obj01 = new ArrayList<>();

// 1. Left (w = 2/3, h = 1)
        ((List) obj01).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, (float) i3),
                new PointF(i2 * 2f / 3f, (float) i3),
                new PointF(i2 * 2f / 3f, 0f)
        });

// 2. Right (w = 1/3, h = 1)
        ((List) obj01).add(new PointF[]{
                new PointF(i2 * 2f / 3f, 0f),
                new PointF(i2 * 2f / 3f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, 0f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj01));



        Object obj02 = new ArrayList<>();

// 1. Left (w = 1/2, h = 1)
        ((List) obj02).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, (float) i3),
                new PointF(i2 * 1f / 2f, (float) i3),
                new PointF(i2 * 1f / 2f, 0f)
        });

// 2. Right (w = 1/2, h = 1)
        ((List) obj02).add(new PointF[]{
                new PointF(i2 * 1f / 2f, 0f),
                new PointF(i2 * 1f / 2f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, 0f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj02));



        Object obj03 = new ArrayList<>();

// 1. Top (w = 1, h = 1/2)
        ((List) obj03).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, i3 * 1f / 2f),
                new PointF((float) i2, i3 * 1f / 2f),
                new PointF((float) i2, 0f)
        });

// 2. Bottom (w = 1, h = 1/2)
        ((List) obj03).add(new PointF[]{
                new PointF(0f, i3 * 1f / 2f),
                new PointF(0f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, i3 * 1f / 2f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj03));


        Object obj04 = new ArrayList<>();

// 1. Top (w = 1, h = 1/3)
        ((List) obj04).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, i3 * 1f / 3f),
                new PointF((float) i2, i3 * 1f / 3f),
                new PointF((float) i2, 0f)
        });

// 2. Bottom (w = 1, h = 2/3)
        ((List) obj04).add(new PointF[]{
                new PointF(0f, i3 * 1f / 3f),
                new PointF(0f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, i3 * 1f / 3f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj04));







        ArrayList arrayList = new ArrayList();
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout(arrayList));










        Object obj = new ArrayList();
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f)});
        this.collageLayoutList.add(new CollageLayout((List) obj));
        Object obj2 = new ArrayList();
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.4f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.4f, ((float) i3) * 1.0f)});
        Object obj3 = new CollageLayout((List) obj2);
        ((CollageLayout) obj3).maskPairList.add(new MaskPair(0, R.drawable.mask_heart));
        ((CollageLayout) obj3).maskPairList.add(new MaskPair(1, R.drawable.mask_heart));
        ((CollageLayout) obj3).setClearIndex(1);
        this.collageLayoutList.add(obj3);
        Object obj4 = new ArrayList();
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 0.13f, ((float) i3) * 0.13f), new PointF(((float) i2) * 0.13f, ((float) i3) * 0.87f), new PointF(((float) i2) * 0.87f, ((float) i3) * 0.87f), new PointF(((float) i2) * 0.87f, ((float) i3) * 0.13f)});
        Object obj5 = new CollageLayout((List) obj4);
        ((CollageLayout) obj5).maskPairList.add(new MaskPair(1, R.drawable.mask_heart));
        ((CollageLayout) obj5).setClearIndex(1);
        this.collageLayoutList.add(obj5);
        Object obj6 = new ArrayList();
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj6));
        Object obj7 = new ArrayList();
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.13f, ((float) i3) * 0.13f), new PointF(((float) i2) * 0.13f, ((float) i3) * 0.87f), new PointF(((float) i2) * 0.87f, ((float) i3) * 0.87f), new PointF(((float) i2) * 0.87f, ((float) i3) * 0.13f)});
        Object obj8 = new CollageLayout((List) obj7);
        ((CollageLayout) obj8).maskPairList.add(new MaskPair(1, R.drawable.mask_cloud));
        ((CollageLayout) obj8).setClearIndex(1);
        this.collageLayoutList.add(obj8);
        Object obj9 = new ArrayList();
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5833f), new PointF(((float) i2) * 0.1667f, ((float) i3) * 0.41667f), new PointF(((float) i2) * 0.333f, ((float) i3) * 0.5833f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.41667f), new PointF(((float) i2) * 0.6667f, ((float) i3) * 0.5833f), new PointF(((float) i2) * 0.8333f, ((float) i3) * 0.41667f), new PointF((float) (i2 * 1), ((float) i3) * 0.5833f), new PointF((float) (i2 * 1), (float) (i3 * 1))});
        ((List) obj9).add(new PointF[]{new PointF((float) (i2 * 0), ((float) i3) * 0.5833f), new PointF((float) (i2 * 0), (float) (i3 * 0)), new PointF((float) (i2 * 1), (float) (i3 * 0)), new PointF((float) (i2 * 1), ((float) i3) * 0.5833f), new PointF(((float) i2) * 0.8333f, ((float) i3) * 0.41667f), new PointF(((float) i2) * 0.6667f, ((float) i3) * 0.5833f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.41667f), new PointF(((float) i2) * 0.333f, ((float) i3) * 0.5833f), new PointF(((float) i2) * 0.1667f, ((float) i3) * 0.41667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj9));
        Object obj10 = new ArrayList();
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.13f, ((float) i3) * 0.13f), new PointF(((float) i2) * 0.13f, ((float) i3) * 0.87f), new PointF(((float) i2) * 0.87f, ((float) i3) * 0.87f), new PointF(((float) i2) * 0.87f, ((float) i3) * 0.13f)});
        Object obj11 = new CollageLayout((List) obj10);
        ((CollageLayout) obj11).maskPairList.add(new MaskPair(1, R.drawable.mask_hexagon));
        ((CollageLayout) obj11).setClearIndex(1);
        this.collageLayoutList.add(obj11);
        Object obj12 = new ArrayList();
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj12));
        Object obj13 = new ArrayList();
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj13));
        Object obj14 = new ArrayList();
        ((List) obj14).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj14).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj14));
        Object obj15 = new ArrayList();
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.6f, ((float) i3) * 0.6f), new PointF(((float) i2) * 0.6f, ((float) i3) * 0.9333333f), new PointF(((float) i2) * 0.9333333f, ((float) i3) * 0.9333333f), new PointF(((float) i2) * 0.9333333f, ((float) i3) * 0.6f)});
        Object obj16 = new CollageLayout((List) obj15);
        ((CollageLayout) obj16).setClearIndex(1);
        this.collageLayoutList.add(obj16);
        Object obj17 = new ArrayList();
        ((List) obj17).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        ((List) obj17).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj17));
        Object obj18 = new ArrayList();
        ((List) obj18).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        ((List) obj18).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj18));
        Object obj19 = new ArrayList();
        ((List) obj19).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        ((List) obj19).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj19));
        Object obj20 = new ArrayList();
        ((List) obj20).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        ((List) obj20).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj20));
    }
}
