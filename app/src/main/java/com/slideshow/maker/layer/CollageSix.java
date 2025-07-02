package com.slideshow.maker.layer;

import android.graphics.PointF;

import java.util.ArrayList;
import java.util.List;

public class CollageSix extends Collage {
    public static int shapeCount = 6;

    public CollageSix(int i, int j) {
        int i2 = i;
        int i3 = j;
        this.collageLayoutList = new ArrayList();


        Object obj00 = new ArrayList();

// 1. Top-Left: w = 1/3, h = 1/3
        ((List) obj00).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.3333333f, 0f)
        });

// 2. Top-Right: w = 2/3, h = 1/3
        ((List) obj00).add(new PointF[]{
                new PointF(((float) i2) * 0.3333333f, 0f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f),
                new PointF((float) i2, ((float) i3) * 0.3333333f),
                new PointF((float) i2, 0f)
        });

// 3. Center-Left: w = 1/2, h = 1/3
        ((List) obj00).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(0f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)
        });

// 4. Center-Right: w = 1/2, h = 1/3
        ((List) obj00).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.3333333f)
        });

// 5. Bottom-Left: w = 2/3, h = 1/3
        ((List) obj00).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.6666667f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.6666667f, (float) i3),
                new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f)
        });

// 6. Bottom-Right: w = 1/3, h = 1/3
        ((List) obj00).add(new PointF[]{
                new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.6666667f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, ((float) i3) * 0.6666667f)
        });

// Add to collage layout list
        this.collageLayoutList.add(new CollageLayout((List) obj00));





        Object obj001 = new ArrayList<>();

// 1. Top-Left: w = 1/3, h = 1/3
        ((List) obj001).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.3333333f, 0f)
        });

// 2. Top-Right: w = 2/3, h = 1/3
        ((List) obj001).add(new PointF[]{
                new PointF(((float) i2) * 0.3333333f, 0f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f),
                new PointF((float) i2, ((float) i3) * 0.3333333f),
                new PointF((float) i2, 0f)
        });

// 3. Center-Left: w = 1/2, h = 1/3
        ((List) obj001).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(0f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)
        });

// 4. Center-Right: w = 1/2, h = 1/3
        ((List) obj001).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.3333333f)
        });

// 5. Bottom-Left: w = 1/3, h = 1/3
        ((List) obj001).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.6666667f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.3333333f, (float) i3),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)
        });

// 6. Bottom-Right: w = 2/3, h = 1/3
        ((List) obj001).add(new PointF[]{
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.3333333f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, ((float) i3) * 0.6666667f)
        });

// Add layout to list
        this.collageLayoutList.add(new CollageLayout((List) obj001));




        Object obj002 = new ArrayList<>();

// 1. Top-Left: w = 1/3, h = 1/3
        ((List) obj002).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.3333333f, 0f)
        });

// 2. Top-Right: w = 2/3, h = 1/3
        ((List) obj002).add(new PointF[]{
                new PointF(((float) i2) * 0.3333333f, 0f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f),
                new PointF((float) i2, ((float) i3) * 0.3333333f),
                new PointF((float) i2, 0f)
        });

// 3. Center-Left: w = 1/3, h = 1/3
        ((List) obj002).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(0f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)
        });

// 4. Center-Right: w = 2/3, h = 1/3
        ((List) obj002).add(new PointF[]{
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.3333333f)
        });

// 5. Bottom-Left: w = 1/3, h = 1/3
        ((List) obj002).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.6666667f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.3333333f, (float) i3),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)
        });

// 6. Bottom-Right: w = 2/3, h = 1/3
        ((List) obj002).add(new PointF[]{
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.3333333f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, ((float) i3) * 0.6666667f)
        });

// Add layout to list
        this.collageLayoutList.add(new CollageLayout((List) obj002));






        Object obj003 = new ArrayList<>();

// 1. Top-Left (1/2 width, 1/3 height)
        ((List) obj003).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.5f, 0f)
        });

// 2. Top-Right
        ((List) obj003).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, 0f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f),
                new PointF((float) i2, ((float) i3) * 0.3333333f),
                new PointF((float) i2, 0f)
        });

// 3. Center-Left
        ((List) obj003).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(0f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)
        });

// 4. Center-Right
        ((List) obj003).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.3333333f)
        });

// 5. Bottom-Left
        ((List) obj003).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.6666667f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)
        });

// 6. Bottom-Right
        ((List) obj003).add(new PointF[]{
                new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.5f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, ((float) i3) * 0.6666667f)
        });

// Add layout to list
        this.collageLayoutList.add(new CollageLayout((List) obj003));



        Object obj004 = new ArrayList<>();

// 1. Top-Left (w=2/3, h=1/3)
        ((List) obj004).add(new PointF[]{
                new PointF(0f, 0f),
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.6666667f, 0f)
        });

// 2. Top-Right (w=1/3, h=1/3)
        ((List) obj004).add(new PointF[]{
                new PointF(((float) i2) * 0.6666667f, 0f),
                new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f),
                new PointF((float) i2, ((float) i3) * 0.3333333f),
                new PointF((float) i2, 0f)
        });

// 3. Center-Left (w=1/3, h=1/3)
        ((List) obj004).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.3333333f),
                new PointF(0f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)
        });

// 4. Center-Right (w=2/3, h=1/3)
        ((List) obj004).add(new PointF[]{
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f),
                new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.6666667f),
                new PointF((float) i2, ((float) i3) * 0.3333333f)
        });

// 5. Bottom-Left (w=2/3, h=1/3)
        ((List) obj004).add(new PointF[]{
                new PointF(0f, ((float) i3) * 0.6666667f),
                new PointF(0f, (float) i3),
                new PointF(((float) i2) * 0.6666667f, (float) i3),
                new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f)
        });

// 6. Bottom-Right (w=1/3, h=1/3)
        ((List) obj004).add(new PointF[]{
                new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f),
                new PointF(((float) i2) * 0.6666667f, (float) i3),
                new PointF((float) i2, (float) i3),
                new PointF((float) i2, ((float) i3) * 0.6666667f)
        });

// Add to layout list
        this.collageLayoutList.add(new CollageLayout((List) obj004));























        ArrayList arrayList = new ArrayList();
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        arrayList.add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout(arrayList));
        Object obj = new ArrayList();
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)});
        ((List) obj).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj));
        Object obj2 = new ArrayList();
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)});
        ((List) obj2).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj2));
        Object obj3 = new ArrayList();
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)});
        ((List) obj3).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj3));
        Object obj4 = new ArrayList();
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f)});
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)});
        ((List) obj4).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj4));
        Object obj5 = new ArrayList();
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f)});
        ((List) obj5).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f)});
        this.collageLayoutList.add(new CollageLayout((List) obj5));
        Object obj6 = new ArrayList();
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.25f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.25f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.25f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.25f, ((float) i3) * 0.0f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.75f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.75f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f)});
        ((List) obj6).add(new PointF[]{new PointF(((float) i2) * 0.75f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.75f, ((float) i3) * 0.6666667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj6));
        Object obj7 = new ArrayList();
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f)});
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f)});
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f)});
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.4166667f)});
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.4166667f)});
        ((List) obj7).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.4166667f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.4166667f)});
        this.collageLayoutList.add(new CollageLayout((List) obj7));
        Object obj8 = new ArrayList();
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.5f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f)});
        ((List) obj8).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f)});
        this.collageLayoutList.add(new CollageLayout((List) obj8));
        Object obj9 = new ArrayList();
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.3333333f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 1.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f)});
        ((List) obj9).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.3333333f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj9));
        Object obj10 = new ArrayList();
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.25f)});
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.25f)});
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f)});
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f)});
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.75f)});
        ((List) obj10).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj10));
        Object obj11 = new ArrayList();
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.25f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.75f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.25f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f)});
        ((List) obj11).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 0.75f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.5f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.75f)});
        this.collageLayoutList.add(new CollageLayout((List) obj11));
        Object obj12 = new ArrayList();
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.0f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.25f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.25f), new PointF(((float) i2) * 0.3333333f, ((float) i3) * 0.25f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.0f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 0.6666667f, ((float) i3) * 0.25f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.25f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f)});
        ((List) obj12).add(new PointF[]{new PointF(((float) i2) * 0.5f, ((float) i3) * 1.0f), new PointF(((float) i2) * 0.5f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 0.6666667f), new PointF(((float) i2) * 1.0f, ((float) i3) * 1.0f)});
        this.collageLayoutList.add(new CollageLayout((List) obj12));
    }
}
