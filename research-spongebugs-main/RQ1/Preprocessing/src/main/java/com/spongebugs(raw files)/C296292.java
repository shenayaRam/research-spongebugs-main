package com.sorald;
class MyArray {
    private final int[] mArray;
    private int mSize = 0;

    public MyArray(final int maxSize) {
        mArray = new int[maxSize];
    }

    public void add(final int element) {
        if (mSize < mArray.length) {
            mArray[mSize++] = element;
        } else {
            throw new IndexOutOfBoundsException("No more room");
        }
    }

    public int get(final int index) {
        return mArray[index];
    }

    public int size() {
        return mSize;
    }
}

