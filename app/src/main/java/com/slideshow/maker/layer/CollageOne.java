package com.slideshow.maker.layer;

import android.graphics.PointF;
import android.util.Log;


import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.List;

public class CollageOne extends Collage {
    public static int shapeCount = 1;

    public CollageOne(int i, int j) {
        Log.d("CollageDebug", "CollageOne khởi tạo: width=" + i + ", height=" + j);
        this.collageLayoutList = new ArrayList();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        this.collageLayoutList.add(new CollageLayout(arrayList));
        Object obj = new ArrayList();
        ((List) obj).add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        Object obj2 = new CollageLayout((List) obj);
        ((CollageLayout) obj2).maskPairList.add(new MaskPair(0, R.drawable.mask_butterfly));
        this.collageLayoutList.add(obj2);
        Object obj3 = new ArrayList();
        ((List) obj3).add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        Object obj4 = new CollageLayout((List) obj3);
        ((CollageLayout) obj4).maskPairList.add(new MaskPair(0, R.drawable.mask_cloud));
        this.collageLayoutList.add(obj4);
        Object obj5 = new ArrayList();
        ((List) obj5).add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        Object obj6 = new CollageLayout((List) obj5);
        ((CollageLayout) obj6).maskPairList.add(new MaskPair(0, R.drawable.mask_clover));
        this.collageLayoutList.add(obj6);
        Object obj7 = new ArrayList();
        ((List) obj7).add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        Object obj8 = new CollageLayout((List) obj7);
        ((CollageLayout) obj8).maskPairList.add(new MaskPair(0, R.drawable.mask_leaf));
        this.collageLayoutList.add(obj8);
        Object obj9 = new ArrayList();
        ((List) obj9).add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        Object obj10 = new CollageLayout((List) obj9);
        ((CollageLayout) obj10).maskPairList.add(new MaskPair(0, R.drawable.mask_left_foot));
        this.collageLayoutList.add(obj10);
        Object obj11 = new ArrayList();
        ((List) obj11).add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        Object obj12 = new CollageLayout((List) obj11);
        ((CollageLayout) obj12).maskPairList.add(new MaskPair(0, R.drawable.mask_diamond));
        this.collageLayoutList.add(obj12);
        Object obj13 = new ArrayList();
        ((List) obj13).add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        Object obj14 = new CollageLayout((List) obj13);
        ((CollageLayout) obj14).maskPairList.add(new MaskPair(0, R.drawable.mask_hexagon));
        this.collageLayoutList.add(obj14);
        Object obj15 = new ArrayList();
        ((List) obj15).add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        Object obj16 = new CollageLayout((List) obj15);
        ((CollageLayout) obj16).maskPairList.add(new MaskPair(0, R.drawable.mask_heart));
        this.collageLayoutList.add(obj16);
        Object obj17 = new ArrayList();
        ((List) obj17).add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        Object obj18 = new CollageLayout((List) obj17);
        ((CollageLayout) obj18).maskPairList.add(new MaskPair(0, R.drawable.mask_paw));
        this.collageLayoutList.add(obj18);
        Object obj19 = new ArrayList();
        ((List) obj19).add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        Object obj20 = new CollageLayout((List) obj19);
        ((CollageLayout) obj20).maskPairList.add(new MaskPair(0, R.drawable.mask_circle));
        this.collageLayoutList.add(obj20);
        Object obj21 = new ArrayList();
        ((List) obj21).add(new PointF[]{new PointF(((float) i) * 0.0f, ((float) j) * 0.0f), new PointF(((float) i) * 0.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 1.0f), new PointF(((float) i) * 1.0f, ((float) j) * 0.0f)});
        Object obj22 = new CollageLayout((List) obj21);
        ((CollageLayout) obj22).maskPairList.add(new MaskPair(0, R.drawable.mask_twitter));
        this.collageLayoutList.add(obj22);
    }
}
