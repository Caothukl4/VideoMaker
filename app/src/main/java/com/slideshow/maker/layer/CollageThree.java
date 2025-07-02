package com.slideshow.maker.layer;

import android.graphics.PointF;


import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.List;

public class CollageThree extends Collage {
    public static int shapeCount = 3;

    public CollageThree(int i, int j) {
        int i2 = i;
        int i3 = j;
        this.collageLayoutList = new ArrayList();
        ArrayList obj00 = new ArrayList();
// 1) Top bar: full width, cao 1/3 tổng chiều cao, từ y=0 → y=thirdH
        obj00.add(new PointF[]{
                new PointF(0f, 0f),      // top‑left
                new PointF(0f, i3 * 0.3333333f),  // bottom‑left
                new PointF(i2, i3 * 0.3333333f),  // bottom‑right
                new PointF(i2, 0f)       // top‑right
        });

// 2) Bottom‑left: rộng 1/3 tổng chiều rộng, cao 2/3 chiều cao, từ y=thirdH → y=i3
        obj00.add(new PointF[]{
                new PointF(0f, i3 * 0.3333333f), // top‑left
                new PointF(0f, i3),     // bottom‑left
                new PointF(i2 * 0.3333333f, i3),     // bottom‑right
                new PointF(i2 * 0.3333333f, i3 * 0.3333333f)  // top‑right
        });

// 3) Bottom‑right: rộng 2/3 tổng chiều rộng, cao 2/3 chiều cao
        obj00.add(new PointF[]{
                new PointF(i2 * 0.3333333f, i3 * 0.3333333f), // top‑left
                new PointF(i2 * 0.3333333f, i3),     // bottom‑left
                new PointF(i2, i3),     // bottom‑right
                new PointF(i2, i3 * 0.3333333f)  // top‑right
        });
// Cuối cùng đóng gói và thêm vào danh sách layouts
        this.collageLayoutList.add(new CollageLayout(obj00));



        ArrayList obj01 = new ArrayList<>();

// 1. Left (chiếm 1/2 chiều rộng, full chiều cao)
        obj01.add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF(((float) i2) * 0.5f, 0f)
        });

// 2. Top-right (nửa trên bên phải, w=1/2, h=1/2)
        obj01.add(new PointF[]{
                new PointF(((float) i2) * 0.5f, 0f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f),
                new PointF((float) i2,          ((float) i3) * 0.5f),
                new PointF((float) i2,          0f)
        });

// 3. Bottom-right (nửa dưới bên phải)
        obj01.add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF((float) i2,          (float) i3),
                new PointF((float) i2,          ((float) i3) * 0.5f)
        });

        this.collageLayoutList.add(new CollageLayout(obj01));



        ArrayList obj02 = new ArrayList<>();

// 1. Left block (w = 1/2, h = 1)
        obj02.add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF(((float) i2) * 0.5f, 0f)
        });

// 2. Top-right (w = 1/2, h = 1/3)
        obj02.add(new PointF[]{
                new PointF(((float) i2) * 0.5f, 0f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f),
                new PointF((float) i2,          ((float) i3) * 0.3333333f),
                new PointF((float) i2,          0f)
        });

// 3. Bottom-right (w = 1/2, h = 2/3 → bắt đầu từ y = 1/3 đến hết)
        obj02.add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF((float) i2,          (float) i3),
                new PointF((float) i2,          ((float) i3) * 0.3333333f)
        });

        this.collageLayoutList.add(new CollageLayout(obj02));

        ArrayList obj03 = new ArrayList<>();

// 1. obj003 (top-left): w = 1/3, h = 1/3
        obj03.add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.3333333f, 0f)
        });

// 2. Top-right: w = 2/3, h = 1/3
        obj03.add(new PointF[]{
                new PointF(((float) i2) * 0.3333333f, 0f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f),
                new PointF((float) i2,                ((float) i3) * 0.3333333f),
                new PointF((float) i2,                0f)
        });

// 3. Bottom: full width, h = 2/3 → từ y = 1/3 đến y = 1.0
        obj03.add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(0f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, ((float) i3) * 0.3333333f)
        });

        this.collageLayoutList.add(new CollageLayout(obj03));

        ArrayList obj004 = new ArrayList<>();

// 1. obj004 (Top full width, height 1/3)
        obj004.add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF((float) i2, ((float) i3) * 0.3333333f),
                new PointF((float) i2, 0f)
        });

// 2. Bottom-Right: w = 2/3, h = 2/3 → nằm bên phải từ y=1/3 đến 1
        obj004.add(new PointF[]{
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.3333333f, (float) i3),
                new PointF((float) i2,                (float) i3),
                new PointF((float) i2,                ((float) i3) * 0.3333333f)
        });

// 3. Bottom-Left: w = 1/3, h = 2/3 → phần còn lại bên trái
        obj004.add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.3333333f, (float) i3),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)
        });

        this.collageLayoutList.add(new CollageLayout(obj004));















        ArrayList arrayList = new ArrayList();
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f)});
        this.collageLayoutList.add(new CollageLayout(arrayList));
        Object obj = new ArrayList();
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.2f, ((float) i3) * 0.2f), new PointF(((float) i2) * 0.2f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.2f)});
        Object obj2 = new CollageLayout((List) obj);
        ((CollageLayout) obj2).maskPairList.add(new MaskPair(2, R.drawable.mask_circle));
        ((CollageLayout) obj2).setClearIndex(2);
        this.collageLayoutList.add(obj2);
        Object obj3 = new ArrayList();
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.58f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.58f, ((float) i3) * 0.0f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.58f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.58f, ((float) i3) * 0.5f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.42f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.42f, ((float) i3) * 0.75f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f)});
        Object obj4 = new CollageLayout((List) obj3);
        ((CollageLayout) obj4).maskPairList.add(new MaskPair(0, R.drawable.mask_hexagon));
        ((CollageLayout) obj4).maskPairList.add(new MaskPair(1, R.drawable.mask_hexagon));
        ((CollageLayout) obj4).maskPairList.add(new MaskPair(2, R.drawable.mask_hexagon));
        this.collageLayoutList.add(obj4);
        Object obj5 = new ArrayList();
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.25f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.75f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.25f)});
        Object obj6 = new CollageLayout((List) obj5);
        ((CollageLayout) obj6).setClearIndex(2);
        this.collageLayoutList.add(obj6);
        Object obj7 = new ArrayList();
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f)});
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f)});
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.2f, ((float) i3) * 0.2f), new PointF(((float) i2) * 0.2f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.2f)});
        Object obj8 = new CollageLayout((List) obj7);
        ((CollageLayout) obj8).maskPairList.add(new MaskPair(2, R.drawable.mask_heart));
        ((CollageLayout) obj8).setClearIndex(2);
        this.collageLayoutList.add(obj8);
        Object obj9 = new ArrayList();
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f)});
        this.collageLayoutList.add(new CollageLayout((List) obj9));
        Object obj10 = new ArrayList();
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f)});
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.2f, ((float) i3) * 0.2f), new PointF(((float) i2) * 0.2f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.2f)});
        Object obj11 = new CollageLayout((List) obj10);
        ((CollageLayout) obj11).maskPairList.add(new MaskPair(2, R.drawable.mask_hexagon));
        ((CollageLayout) obj11).setClearIndex(2);
        this.collageLayoutList.add(obj11);
        Object obj12 = new ArrayList();
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f)});
        this.collageLayoutList.add(new CollageLayout((List) obj12));
        Object obj13 = new ArrayList();
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f)});
        ((List) obj13).add(new PointF[]{new PointF(((float) i2) * 0.2f, ((float) i3) * 0.2f), new PointF(((float) i2) * 0.2f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.8f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.2f)});
        Object obj14 = new CollageLayout((List) obj13);
        ((CollageLayout) obj14).maskPairList.add(new MaskPair(2, R.drawable.mask_circle));
        ((CollageLayout) obj14).setClearIndex(2);
        this.collageLayoutList.add(obj14);
        Object obj15 = new ArrayList();
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj15).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj15));
        Object obj16 = new ArrayList();
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f)});
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f)});
        ((List) obj16).add(new PointF[]{new PointF(((float) i2) * 0.2f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.2f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.25f)});
        Object obj17 = new CollageLayout((List) obj16);
        ((CollageLayout) obj17).setClearIndex(2);
        this.collageLayoutList.add(obj17);
        Object obj18 = new ArrayList();
        ((List) obj18).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f)});
        ((List) obj18).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f)});
        ((List) obj18).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f)});
        this.collageLayoutList.add(new CollageLayout((List) obj18));
        Object obj19 = new ArrayList();
        ((List) obj19).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj19).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f)});
        ((List) obj19).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f)});
        this.collageLayoutList.add(new CollageLayout((List) obj19));
        Object obj20 = new ArrayList();
        ((List) obj20).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f)});
        ((List) obj20).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f)});
        ((List) obj20).add(new PointF[]{new PointF(((float) i2) * 0.2f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.2f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.8f, ((float) i3) * 0.25f)});
        Object obj21 = new CollageLayout((List) obj20);
        ((CollageLayout) obj21).setClearIndex(2);
        this.collageLayoutList.add(obj21);
        Object obj22 = new ArrayList();
        ((List) obj22).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj22).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f)});
        ((List) obj22).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f)});
        this.collageLayoutList.add(new CollageLayout((List) obj22));
        Object obj23 = new ArrayList();
        ((List) obj23).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj23).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f)});
        ((List) obj23).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f)});
        this.collageLayoutList.add(new CollageLayout((List) obj23));
        Object obj24 = new ArrayList();
        ((List) obj24).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj24).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f)});
        ((List) obj24).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj24));
        Object obj25 = new ArrayList();
        ((List) obj25).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj25).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj25).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj25));
        Object obj26 = new ArrayList();
        ((List) obj26).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f)});
        ((List) obj26).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f)});
        ((List) obj26).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f)});
        this.collageLayoutList.add(new CollageLayout((List) obj26));
        Object obj27 = new ArrayList();
        ((List) obj27).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj27).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.75f)});
        ((List) obj27).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj27));
        Object obj28 = new ArrayList();
        ((List) obj28).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj28).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        ((List) obj28).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj28));
        Object obj29 = new ArrayList();
        ((List) obj29).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj29).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)});
        ((List) obj29).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj29));
    }
}
