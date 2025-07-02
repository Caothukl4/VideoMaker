package com.slideshow.maker.layer;

import android.graphics.PointF;


import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.List;

public class CollageFive extends Collage {
    public static int shapeCount = 5;

    public CollageFive(int i, int j) {
        int i2 = i;
        int i3 = j;
        this.collageLayoutList = new ArrayList();



        Object obj00 = new ArrayList<>();

// 1. Top-Left (w = 1/2, h = 1/2)
        ((List) obj00).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, i3 * 0.5f),
                new PointF(i2 * 0.5f, i3 * 0.5f),
                new PointF(i2 * 0.5f, 0f)
        });

// 2. Top-Right (w = 1/2, h = 1/3)
        ((List) obj00).add(new PointF[]{
                new PointF(i2 * 0.5f, 0f),
                new PointF(i2 * 0.5f, i3 * 1f / 3f),
                new PointF(i2 * 1f, i3 * 1f / 3f),
                new PointF(i2 * 1f, 0f)
        });

// 3. Cen-Right (w = 1/2, h = 1/3)
        ((List) obj00).add(new PointF[]{
                new PointF(i2 * 0.5f, i3 * 1f / 3f),
                new PointF(i2 * 0.5f, i3 * 2f / 3f),
                new PointF(i2 * 1f, i3 * 2f / 3f),
                new PointF(i2 * 1f, i3 * 1f / 3f)
        });

// 4. Bot-Right (w = 1/2, h = 1/3)
        ((List) obj00).add(new PointF[]{
                new PointF(i2 * 0.5f, i3 * 2f / 3f),
                new PointF(i2 * 0.5f, i3 * 1f),
                new PointF(i2 * 1f, i3 * 1f),
                new PointF(i2 * 1f, i3 * 2f / 3f)
        });

// 5. Bot-Left (w = 1/2, h = 1/2)
        ((List) obj00).add(new PointF[]{
                new PointF(0f, i3 * 0.5f),
                new PointF(0f, i3 * 1f),
                new PointF(i2 * 0.5f, i3 * 1f),
                new PointF(i2 * 0.5f, i3 * 0.5f)
        });

        this.collageLayoutList.add(new CollageLayout((List) obj00));



        ArrayList arrayList = new ArrayList();
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.7083333f), new PointF(((float) i2) * 0.7083333f, ((float) i3) * 0.7083333f), new PointF(((float) i2) * 0.7083333f, ((float) i3) * 1.0f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.2916667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.2916667f, ((float) i3) * 0.7083333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.7083333f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.2916667f), new PointF(((float) i2) * 0.2916667f, ((float) i3) * 0.2916667f), new PointF(((float) i2) * 0.2916667f, ((float) i3) * 0.0f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.7083333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.2916667f), new PointF(((float) i2) * 0.7083333f, ((float) i3) * 0.2916667f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.2916667f, ((float) i3) * 0.7083333f), new PointF(((float) i2) * 0.2916667f, ((float) i3) * 0.2916667f), new PointF(((float) i2) * 0.7083333f, ((float) i3) * 0.2916667f), new PointF(((float) i2) * 0.7083333f, ((float) i3) * 0.7083333f)});
        this.collageLayoutList.add(new CollageLayout(arrayList));
        Object obj = new ArrayList();
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.2f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3888917f, ((float) i3) * 0.3888917f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.2f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.6111109f, ((float) i3) * 0.3888917f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.2f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.2f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3888917f, ((float) i3) * 0.6110833f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.6111084f, ((float) i3) * 0.6111084f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.3888917f, ((float) i3) * 0.6110833f), new PointF(((float) i2) * 0.2f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3888917f, ((float) i3) * 0.3888917f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.2f), new PointF(((float) i2) * 0.6111109f, ((float) i3) * 0.3888917f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.6111084f, ((float) i3) * 0.6111084f)});
        this.collageLayoutList.add(new CollageLayout((List) obj));
        Object obj2 = new ArrayList();
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj2));
        Object obj3 = new ArrayList();
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.25f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.25f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.75f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.75f, ((float) i3) * 0.25f)});
        Object obj4 = new CollageLayout((List) obj3);
        ((CollageLayout) obj4).setClearIndex(4);
        this.collageLayoutList.add(obj4);
        Object obj5 = new ArrayList();
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f)});
        this.collageLayoutList.add(new CollageLayout((List) obj5));
        Object obj6 = new ArrayList();
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.2f, ((float) i3) * 0.2f), new PointF(((float) i2) * 0.2f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.2f)});
        Object obj7 = new CollageLayout((List) obj6);
        ((CollageLayout) obj7).maskPairList.add(new MaskPair(4, R.drawable.mask_heart));
        ((CollageLayout) obj7).setClearIndex(4);
        this.collageLayoutList.add(obj7);
        Object obj8 = new ArrayList();
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.25f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.75f, ((float) i3) * 0.5f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.25f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.25f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.25f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.75f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.75f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.25f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.25f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.75f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.75f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.75f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.75f)});
        this.collageLayoutList.add(new CollageLayout((List) obj8));
        Object obj9 = new ArrayList();
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.25f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.25f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.75f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.75f, ((float) i3) * 0.25f)});
        Object obj10 = new CollageLayout((List) obj9);
        ((CollageLayout) obj10).maskPairList.add(new MaskPair(4, R.drawable.mask_circle));
        ((CollageLayout) obj10).setClearIndex(4);
        this.collageLayoutList.add(obj10);
        Object obj11 = new ArrayList();
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj11));
        Object obj12 = new ArrayList();
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj12));
        Object obj13 = new ArrayList();
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f)});
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f)});
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj13));
        Object obj14 = new ArrayList();
        ((List) obj14).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj14).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f)});
        ((List) obj14).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        ((List) obj14).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        ((List) obj14).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj14));
        Object obj15 = new ArrayList();
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.5833333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.6666667f)});
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f)});
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f)});
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj15));
        Object obj16 = new ArrayList();
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f)});
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f)});
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj16));
        Object obj17 = new ArrayList();
        ((List) obj17).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f)});
        ((List) obj17).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f)});
        ((List) obj17).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.4166667f)});
        ((List) obj17).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.4166667f)});
        ((List) obj17).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj17));
        Object obj18 = new ArrayList();
        ((List) obj18).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 1.0f)});
        ((List) obj18).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.25f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f)});
        ((List) obj18).add(new PointF[]{new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f)});
        ((List) obj18).add(new PointF[]{new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.75f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f)});
        ((List) obj18).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj18));
        Object obj19 = new ArrayList();
        ((List) obj19).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f)});
        ((List) obj19).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)});
        ((List) obj19).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)});
        ((List) obj19).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj19).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj19));
        Object obj20 = new ArrayList();
        ((List) obj20).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj20).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj20).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj20).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)});
        ((List) obj20).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj20));
        Object obj21 = new ArrayList();
        ((List) obj21).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj21).add(new PointF[]{new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.3333333f)});
        ((List) obj21).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj21).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.3333333f)});
        ((List) obj21).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj21));
        Object obj22 = new ArrayList();
        ((List) obj22).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.3333333f)});
        ((List) obj22).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5833333f, ((float) i3) * 0.3333333f)});
        ((List) obj22).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 1.0f)});
        ((List) obj22).add(new PointF[]{new PointF(((float) i2) * 0.4166667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.4166667f, ((float) i3) * 1.0f)});
        ((List) obj22).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj22));
        Object obj23 = new ArrayList();
        ((List) obj23).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f)});
        ((List) obj23).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f)});
        ((List) obj23).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj23).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)});
        ((List) obj23).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj23));
    }
}
