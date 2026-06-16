package com.sorald;
public class MyCustomObject implements Comparable<MyCustomObject> {

    private String mNum;

    private String mUsername;

    private String mStartPoliPro;

    private String mFinalPoliPro;

    private int mDiff;

    @Override
    public int compareTo(MyCustomObject another) {
        return mDiff - another.getDiff();
    }

    public String getNum() {
        return mNum;
    }

    public void setNum(String num) {
        mNum = num;
    }

    public String getUsername() {
        return mUsername;
    }

    public void setUsername(String username) {
        mUsername = username;
    }

    public String getStartPoliPro() {
        return mStartPoliPro;
    }

    public void setStartPoliPro(String startPoliPro) {
        mStartPoliPro = startPoliPro;
    }

    public String getFinalPoliPro() {
        return mFinalPoliPro;
    }

    public void setFinalPoliPro(String finalPoliPro) {
        mFinalPoliPro = finalPoliPro;
    }

    public int getDiff() {
        return mDiff;
    }

    public void setDiff(int diff) {
        mDiff = diff;
    }
}

