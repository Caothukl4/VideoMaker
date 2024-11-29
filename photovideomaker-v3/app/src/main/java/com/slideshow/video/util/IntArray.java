package com.slideshow.video.util;

public class IntArray {
    private static final int INIT_CAPACITY = 8;

    private int[] prewedding_mData = new int[INIT_CAPACITY];
    private int prewedding_mSize = 0;

    public void add(int value) {
        if (prewedding_mData.length == prewedding_mSize) {
            int[] temp = new int[prewedding_mSize + prewedding_mSize];
            System.arraycopy(prewedding_mData, 0, temp, 0, prewedding_mSize);
            prewedding_mData = temp;
        }
        prewedding_mData[prewedding_mSize++] = value;
    }

    public int prewedding_removeLast() {
        prewedding_mSize--;
        return prewedding_mData[prewedding_mSize];
    }

    public int prewedding_size() {
        return prewedding_mSize;
    }


    public int[] toArray(int[] result) {
        if (result == null || result.length < prewedding_mSize) {
            result = new int[prewedding_mSize];
        }
        System.arraycopy(prewedding_mData, 0, result, 0, prewedding_mSize);
        return result;
    }

    public int[] prewedding_getInternalArray() {
        return prewedding_mData;
    }

    public void prewedding_clear() {
        prewedding_mSize = 0;
        if (prewedding_mData.length != INIT_CAPACITY) {
            prewedding_mData = new int[INIT_CAPACITY];
        }
    }
}
