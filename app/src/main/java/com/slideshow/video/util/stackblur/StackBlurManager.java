package com.slideshow.video.util.stackblur;

import android.graphics.Bitmap;
import android.graphics.Matrix;

import java.io.FileOutputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class StackBlurManager {
    static final int EXECUTOR_THREADS = Runtime.getRuntime().availableProcessors();
    static final ExecutorService EXECUTOR = Executors.newFixedThreadPool(EXECUTOR_THREADS);


    private final Bitmap prewedding_image;

    private Bitmap prewedding__result;


    private final BlurProcess prewedding__blurProcess;


    public StackBlurManager(Bitmap image) {
        prewedding_image = image;
        prewedding__blurProcess = new javaBlurProcess();
    }

    public StackBlurManager(Bitmap image, float preScale) {
        Bitmap compressedBitmap = null;
        try {
            Matrix matrix = new Matrix();
            matrix.setScale(preScale,preScale);
            compressedBitmap = Bitmap.createBitmap(image, 0, 0, image.getWidth(), image.getHeight(), matrix, true);
        } catch (OutOfMemoryError e) {
            compressedBitmap = image;
        }
        prewedding_image = compressedBitmap;
        prewedding__blurProcess = new javaBlurProcess();
    }


    public Bitmap process(int radius) {
        prewedding__result = prewedding__blurProcess.blur(prewedding_image, radius);
        return prewedding__result;
    }


    public Bitmap returnBlurredImage() {
        return prewedding__result;
    }


    public void saveIntoFile(String path) {
        try {
            FileOutputStream out = new FileOutputStream(path);
            prewedding__result.compress(Bitmap.CompressFormat.PNG, 90, out);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Bitmap getImage() {
        return this.prewedding_image;
    }

}
