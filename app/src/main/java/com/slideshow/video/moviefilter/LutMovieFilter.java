package com.slideshow.video.moviefilter;

import android.graphics.Bitmap;

import com.slideshow.video.util.AppResources;


public class LutMovieFilter extends TwoTextureMovieFilter {

    public LutMovieFilter(Bitmap lutBitmap){
        super(AppResources.loadShaderFromAssets("shader/two_vertex.glsl"), AppResources.loadShaderFromAssets("shader/lut.glsl"));
        prewedding_setBitmap(lutBitmap);
    }

    public LutMovieFilter(LutType type){
        super(AppResources.loadShaderFromAssets("shader/two_vertex.glsl"), AppResources.loadShaderFromAssets("shader/lut.glsl"));
        prewedding_setBitmap(typeToBitmap(type));
    }



    public enum LutType{
           A,B,C,D,E

    }
    public static Bitmap typeToBitmap(LutType type){
        switch (type){
            case A:
                return AppResources.loadBitmapFromAssets("lut/lut_1.jpg");
            case B:
                return AppResources.loadBitmapFromAssets("lut/lut_2.jpg");
            case C:
                return AppResources.loadBitmapFromAssets("lut/lut_3.jpg");
            case D:
                return AppResources.loadBitmapFromAssets("lut/lut_4.jpg");
            case E:
                return AppResources.loadBitmapFromAssets("lut/lut_5.jpg");
        }
        return null;
    }

}
