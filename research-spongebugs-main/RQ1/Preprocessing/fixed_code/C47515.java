package com.sorald;

public class C47515 {

    private static int mSurfaceWidth;
private static int mSurfaceHeight;
private static float mStepX;
private static float mStepY;

    public C47515() {
        mStepX = 2.0f / (float) mSurfaceWidth;
        mStepY = 2.0f / (float) mSurfaceHeight;
    }

    public static void setSurfaceWH(int width, int height) {
        mSurfaceWidth = width;
        mSurfaceHeight = height;
        mStepX = 2.0f / (float) mSurfaceWidth;
        mStepY = 2.0f / (float) mSurfaceHeight;
    }

    public static int getSurfaceWidth() {
        return mSurfaceWidth;
    }

    public static int getSurfaceHeight() {
        return mSurfaceHeight;
    }

    public static float getStepX() {
        return mStepX;
    }

    public static float getStepY() {
        return mStepY;
    }
}