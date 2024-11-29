package com.slideshow.video.util;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;


public class AppResources {

    private Resources prewedding_mResources;

    private AppResources() {

    }

    public void prewedding_init(Resources resources)
    {
        prewedding_mResources = resources;
    }

    public Resources prewedding_getAppRes() {
        if (prewedding_mResources == null) {
            throw new RuntimeException("ApplicationResource never inited.");
        }
        return prewedding_mResources;
    }

    public float prewedding_getAppDensity() {
        if (prewedding_mResources == null) {
            throw new RuntimeException("ApplicationResource never inited.");
        }
        return prewedding_mResources.getDisplayMetrics().density;
    }

    public static AppResources getInstance() {
        return Holder.INSTANCE;
    }

    private static final class Holder {
        private static final AppResources INSTANCE = new AppResources();
    }

    public static String loadShaderFromAssets(String assetsName){
        AssetManager am = AppResources.getInstance().prewedding_getAppRes().getAssets();
        StringBuffer stringBuffer = new StringBuffer();
        InputStream inputStream = null;
        try {
            inputStream = am.open(assetsName);
            BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
            String str = null;
            while ((str = br.readLine()) != null) {
                stringBuffer.append(str);
            }
        }catch (IOException e){
            e.printStackTrace();
        }finally {
            if(inputStream!=null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return stringBuffer.toString();
    }

    public static Bitmap loadBitmapFromAssets(String assetsName){
        AssetManager am = AppResources.getInstance().prewedding_getAppRes().getAssets();
        InputStream inputStream = null;
        try {
            inputStream = am.open(assetsName);
            return BitmapFactory.decodeStream(inputStream);
        }catch (IOException e){
            e.printStackTrace();
        }finally {
            if(inputStream!=null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }
}
